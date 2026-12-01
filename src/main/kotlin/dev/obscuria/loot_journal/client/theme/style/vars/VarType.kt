package dev.obscuria.loot_journal.client.theme.style.vars

import com.mojang.serialization.DataResult
import com.mojang.serialization.DynamicOps
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.color.argbOf

interface VarType<V> {

	val name: String
	val defaultValue: V

	fun <T> read(ops: DynamicOps<T>, input: T): DataResult<V>

	fun cast(value: Any?): V?

	fun codec(): VarCodec<V> = VarCodec(this)

	companion object {

		val INT: VarType<Int> = object : VarType<Int> {

			override val name = "int"
			override val defaultValue = 0

			override fun <T> read(ops: DynamicOps<T>, input: T): DataResult<Int> {
				return ops.getNumberValue(input).map { it.toInt() }
			}

			override fun cast(value: Any?): Int? {
				return (value as? Number)?.toInt()
			}
		}

		val FLOAT: VarType<Float> = object : VarType<Float> {

			override val name = "float"
			override val defaultValue = 0f

			override fun <T> read(ops: DynamicOps<T>, input: T): DataResult<Float> {
				return ops.getNumberValue(input).map { it.toFloat() }
			}

			override fun cast(value: Any?): Float? {
				return (value as? Number)?.toFloat()
			}
		}

		val BOOL: VarType<Boolean> = object : VarType<Boolean> {

			override val name = "bool"
			override val defaultValue = false

			override fun <T> read(ops: DynamicOps<T>, input: T): DataResult<Boolean> {
				return ops.getBooleanValue(input)
			}

			override fun cast(value: Any?): Boolean? {
				return value as? Boolean
			}
		}

		val STRING: VarType<String> = object : VarType<String> {

			override val name = "string"
			override val defaultValue = ""

			override fun <T> read(ops: DynamicOps<T>, input: T): DataResult<String> {
				return ops.getStringValue(input)
			}

			override fun cast(value: Any?): String? {
				return value as? String
			}
		}

		val COLOR_ARGB: VarType<ARGB> = object : VarType<ARGB> {

			override val name = "modulate(argb)"
			override val defaultValue: ARGB = argbOf("#ffffffff")

			override fun <T> read(ops: DynamicOps<T>, input: T): DataResult<ARGB> {
				return ARGB.CODEC.parse(ops, input)
			}

			override fun cast(value: Any?): ARGB? {
				return value as? ARGB
			}
		}
	}
}
