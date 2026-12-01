package dev.obscuria.loot_journal.client.theme.util

import com.mojang.datafixers.util.Pair
import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.DynamicOps

internal fun <A> Codec<A>.withDefaultType(type: String, key: String = "type"): Codec<A> {
	val delegate = this
	return object : Codec<A> {

		override fun <T> encode(input: A, ops: DynamicOps<T>, prefix: T): DataResult<T> {
			return delegate.encode(input, ops, prefix)
		}

		override fun <T> decode(ops: DynamicOps<T>, input: T): DataResult<Pair<A, T>> {
			val map = ops.getMap(input).result().orElse(null)
			if (map == null || map.get(key) != null) return delegate.decode(ops, input)
			val patched = ops.mergeToMap(input, ops.createString(key), ops.createString(type)).result().orElse(input)
			return delegate.decode(ops, patched)
		}
	}
}

internal fun intTuple(size: Int): Codec<List<Int>> {
	return TupleCodec(Codec.INT, size)
}

class TupleCodec<A>(element: Codec<A>, private val size: Int) : Codec<List<A>> {

	private val delegate: Codec<List<A>> = element.listOf()

	override fun <T> decode(ops: DynamicOps<T>, input: T): DataResult<Pair<List<A>, T>> {
		val decoded = delegate.decode(ops, input)
		val failure = decoded.error()
		if (failure.isPresent) {
			val message = failure.get().message()
			return DataResult.error { message }
		}

		val pair = decoded.result().get()
		val values: List<A> = pair.first
		if (values.size != size) return DataResult.error {
			"Expected $size values, got ${values.size}"
		}

		return DataResult.success(Pair.of(values, pair.second))
	}

	override fun <T> encode(input: List<A>, ops: DynamicOps<T>, prefix: T): DataResult<T> {
		return delegate.encode(input, ops, prefix)
	}
}
