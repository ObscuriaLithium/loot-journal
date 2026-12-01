package dev.obscuria.loot_journal.client.theme.style.vars

import com.mojang.serialization.Codec
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.loot_journal.client.registry.ThemeRegistry
import dev.obscuria.loot_journal.client.theme.BakedTheme

interface Var<T> {

	fun get(): T

	fun get(theme: BakedTheme): T = get()

	data class DirectVar<T>(val value: T) : Var<T> {

		override fun get(): T = value
	}

	data class ThemeVar<T>(
		val type: VarType<T>,
		val name: String,
		val fallback: T? = null,
		val silent: Boolean = false
	) : Var<T> {

		override fun get(): T = get(ThemeRegistry.activeTheme)

		override fun get(theme: BakedTheme): T = theme.value(type, name, fallback, silent)
	}

	companion object {

		val INT: Codec<Var<Int>> = VarType.INT.codec()
		val FLOAT: Codec<Var<Float>> = VarType.FLOAT.codec()
		val BOOL: Codec<Var<Boolean>> = VarType.BOOL.codec()
		val STRING: Codec<Var<String>> = VarType.STRING.codec()
		val COLOR: Codec<Var<ARGB>> = VarType.COLOR_ARGB.codec()
	}
}
