package dev.obscuria.loot_journal.client.theme.variable

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.color.argbOf
import dev.obscuria.loot_journal.client.theme.BakedTheme

data class ColorVariable(
	override val key: String,
	override val displayName: String,
	override val description: String,
	override val defaultValue: ARGB
) : Variable<ARGB> {

	override fun resolve(theme: BakedTheme): ARGB = runCatching {
		argbOf(theme.overrides.getString(key) ?: return defaultValue)
	}.getOrNull() ?: defaultValue

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<ColorVariable> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				Codec.STRING.fieldOf("key").forGetter(ColorVariable::key),
				Codec.STRING.optionalFieldOf("display_name", "").forGetter(ColorVariable::displayName),
				Codec.STRING.optionalFieldOf("description", "").forGetter(ColorVariable::description),
				ARGB.CODEC.fieldOf("default").forGetter(ColorVariable::defaultValue)
			).apply(builder) { key, displayName, description, default ->
				ColorVariable(
					key,
					displayName.ifEmpty { Variable.defaultNameKey(key) },
					description.ifEmpty { Variable.defaultDescriptionKey(key) },
					default
				)
			}
		}
	}
}
