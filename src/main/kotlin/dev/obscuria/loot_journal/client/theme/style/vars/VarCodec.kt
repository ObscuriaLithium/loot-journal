package dev.obscuria.loot_journal.client.theme.style.vars

import com.mojang.datafixers.util.Pair
import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.DynamicOps

class VarCodec<A>(
	private val type: VarType<A>
) : Codec<Var<A>> {

	override fun <T> decode(ops: DynamicOps<T>, input: T): DataResult<Pair<Var<A>, T>> {
		val text = ops.getStringValue(input).result().orElse(null)
		if (text != null && text.length > 1 && text.startsWith('$')) {
			return DataResult.success(Pair.of<Var<A>, T>(Var.ThemeVar(type, text.substring(1).trim()), input))
		}
		val literal = type.read(ops, input)
		val failure = literal.error()
		if (failure.isPresent) {
			val message = failure.get().message()
			return DataResult.error<Pair<Var<A>, T>> { message }
		}
		return DataResult.success(Pair.of<Var<A>, T>(Var.DirectVar(literal.result().get()), input))
	}

	override fun <T> encode(input: Var<A>, ops: DynamicOps<T>, prefix: T): DataResult<T> {
		throw UnsupportedOperationException()
	}
}
