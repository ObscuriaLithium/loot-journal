package dev.obscuria.loot_journal.client.theme.variable

import com.mojang.datafixers.util.Pair
import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.DynamicOps
import java.util.stream.Stream

object VariableListCodec : Codec<List<Variable<*>>> {

	override fun <T> decode(ops: DynamicOps<T>, input: T): DataResult<Pair<List<Variable<*>>, T>> {
		val entries = ops.getMapValues(input).result().orElse(null)
			?: return DataResult.error { "Expected an object of variables" }

		val variables = mutableListOf<Variable<*>>()
		for (entry in entries) {

			val name = ops.getStringValue(entry.first).result().orElse(null)
				?: return DataResult.error { "Variable names must be strings" }
			val normalized = normalize(ops, name, entry.second)
				?: return DataResult.error { "Variable '$name': cannot infer type from the value, use the object form with an explicit \"type\"" }

			val decoded = Variable.CODEC.parse(ops, normalized)
			decoded.error().orElse(null)?.let {
				val message = it.message()
				return DataResult.error { "Variable '$name': $message" }
			}

			variables.add(decoded.result().get())
		}

		return DataResult.success(Pair.of<List<Variable<*>>, T>(variables, input))
	}

	override fun <T> encode(input: List<Variable<*>>, ops: DynamicOps<T>, prefix: T): DataResult<T> {
		return DataResult.error<T> { "Variables cannot be encoded" }
	}

	private fun <T> normalize(ops: DynamicOps<T>, name: String, value: T): T? {
		val keyValue = ops.createString(name)
		val fields = ops.getMap(value).result().orElse(null)
		val typeId = inferType(ops, value) ?: return null

		if (fields != null) {
			var result = value
			if (fields.get("key") == null) {
				result = ops
					.mergeToMap(result, ops.createString("key"), keyValue)
					.result().orElse(null) ?: result
			}
			if (fields.get("type") == null) {
				val default = fields.get("default") ?: return null
				val typeId = inferType(ops, default) ?: return null
				result = ops
					.mergeToMap(result, ops.createString("type"), ops.createString(typeId))
					.result().orElse(null) ?: result
			}
			return result
		}

		return ops.createMap(
			Stream.of(
				Pair.of(ops.createString("type"), ops.createString(typeId)),
				Pair.of(ops.createString("key"), keyValue),
				Pair.of(ops.createString("default"), value)
			)
		)
	}

	private fun <T> inferType(ops: DynamicOps<T>, value: T): String? {
		if (value == ops.createBoolean(true) || value == ops.createBoolean(false)) return "loot_journal:boolean"
		val text = ops.getStringValue(value).result().orElse(null)
		if (text != null) return if (text.startsWith("#")) "loot_journal:color" else null
		val number = ops.getNumberValue(value).result().orElse(null)
		if (number != null) {
			val raw = number.toString()
			val isFloating = raw.contains('.') || raw.contains('e') || raw.contains('E')
			return if (isFloating) "loot_journal:double" else "loot_journal:int"
		}
		return null
	}
}
