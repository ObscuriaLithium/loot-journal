package dev.obscuria.loot_journal.client.theme

import com.mojang.datafixers.util.Pair
import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.DynamicOps
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import dev.obscuria.loot_journal.client.theme.variable.Variable
import net.minecraft.resources.ResourceLocation

data class Theme(
	val displayName: String,
	val description: String,
	val layout: ThemeLayout,
	val variables: List<Variable<*>>,
	val base: PickupStyle,
	val rules: List<ThemeRule>
) {

	fun bake(id: ResourceLocation): BakedTheme {
		return BakedTheme(id, this)
	}

	companion object {

		val CODEC: Codec<Theme> = object : Codec<Theme> {

			override fun <T> encode(input: Theme, ops: DynamicOps<T>, prefix: T): DataResult<T> {
				return DataResult.error<T> { "Themes cannot be encoded" }
			}

			override fun <T> decode(ops: DynamicOps<T>, input: T): DataResult<Pair<Theme, T>> {
				val decoded = ThemeDecoder.decode(ops, input)
				val problem = decoded.error()
				return if (problem.isPresent) DataResult.error { problem.get().message() }
				else DataResult.success(Pair.of(decoded.result().get(), input))
			}
		}

		val DEFAULT = Theme(
			"Fallback Theme",
			"Fallback theme in use due to an error.",
			ThemeLayout.DEFAULT,
			emptyList(),
			PickupStyle.DEFAULT,
			emptyList()
		)
	}
}
