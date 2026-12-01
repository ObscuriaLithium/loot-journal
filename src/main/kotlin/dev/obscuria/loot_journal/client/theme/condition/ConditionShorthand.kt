package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.datafixers.util.Pair
import com.mojang.serialization.DataResult
import com.mojang.serialization.DynamicOps
import java.util.stream.Stream

internal object ConditionShorthand {

	private val ALIASES = mapOf("xp" to "is_xp", "item_pickup" to "is_item")
	private val GROUPS = setOf("all_of", "any_of", "none_of")

	fun <T> parse(ops: DynamicOps<T>, input: T): DataResult<PickupCondition> {
		val text = ops.getStringValue(input).result().orElse(null)
		if (text != null) return fromType(ops, ALIASES[text] ?: text, null)

		val list = ops.getStream(input).result().orElse(null)
		if (list != null) return group(ops, "any_of", list)

		if (!ops.getMap(input).result().isPresent) return failure("Condition must be a string, a list or an object")

		val terms = mutableListOf<PickupCondition>()
		val entries = ops.getMapValues(input).result().orElse(null)
			?: return failure("Condition must be an object")

		for (entry in entries) {
			val key = ops.getStringValue(entry.first).result().orElse(null)
				?: return failure("Condition keys must be strings")
			val term = term(ops, key, entry.second)
			val problem = term.error()
			if (problem.isPresent) {
				val message = problem.get().message()
				return failure("'$key': $message")
			}
			terms.add(term.result().get())
		}

		return when (terms.size) {
			0 -> DataResult.success(AlwaysCondition)
			1 -> DataResult.success(terms[0])
			else -> DataResult.success(AllOfCondition(terms))
		}
	}

	private fun <T> term(ops: DynamicOps<T>, key: String, value: T): DataResult<PickupCondition> {
		val type = ALIASES[key] ?: key

		if (type in GROUPS) {
			val list = ops.getStream(value).result().orElse(null)
				?: return failure("expected a list of conditions")
			return group(ops, type, list)
		}

		if (ops.getMap(value).result().isPresent) {
			val merged = ops.mergeToMap(value, ops.createString("condition"), ops.createString(type)).result().orElse(value)
			return PickupCondition.CODEC.parse(ops, merged)
		}

		val values = ops.getStream(value).result().orElse(null)
		if (values != null) {
			val alternatives = mutableListOf<PickupCondition>()
			for (value in values) {
				val item = fromType(ops, type, value)
				val problem = item.error()
				if (problem.isPresent) {
					val message = problem.get().message()
					return failure(message)
				}
				alternatives.add(item.result().get())
			}
			return DataResult.success(AnyOfCondition(alternatives))
		}

		val isTrue = value == ops.createBoolean(true)
		val isFalse = value == ops.createBoolean(false)
		if (isTrue || isFalse) {
			val condition = fromType(ops, type, null)
			if (isTrue) return condition
			val problem = condition.error()
			if (problem.isPresent) return condition
			return DataResult.success(NoneOfCondition(listOf(condition.result().get())))
		}

		return fromType(ops, type, value)
	}

	private fun <T> group(ops: DynamicOps<T>, type: String, items: Stream<T>): DataResult<PickupCondition> {
		val terms = mutableListOf<PickupCondition>()
		for (item in items) {
			val parsed = parse(ops, item)
			val problem = parsed.error()
			if (problem.isPresent) {
				val message = problem.get().message()
				return failure(message)
			}
			terms.add(parsed.result().get())
		}
		return when (type) {
			"all_of" -> DataResult.success(AllOfCondition(terms))
			"none_of" -> DataResult.success(NoneOfCondition(terms))
			else -> DataResult.success(AnyOfCondition(terms))
		}
	}

	private fun <T> fromType(ops: DynamicOps<T>, type: String, value: T?): DataResult<PickupCondition> {
		return PickupCondition.CODEC.parse(ops, ops.createMap(buildList {
			add(Pair.of(ops.createString("condition"), ops.createString(type)))
			if (value != null) add(Pair.of(ops.createString("value"), value))
		}.stream()))
	}

	private fun failure(message: String): DataResult<PickupCondition> {
		return DataResult.error { message }
	}
}
