package dev.obscuria.loot_journal.client.theme.variable

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.loot_journal.client.theme.BakedTheme

data class BooleanVariable(
	override val key: String,
	override val displayName: String,
	override val description: String,
	override val defaultValue: Boolean
) : Variable<Boolean> {

	override fun resolve(theme: BakedTheme): Boolean {
		return theme.overrides.getBoolean(key) ?: defaultValue
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<BooleanVariable> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				Codec.STRING.fieldOf("key").forGetter(BooleanVariable::key),
				Codec.STRING.optionalFieldOf("display_name", "").forGetter(BooleanVariable::displayName),
				Codec.STRING.optionalFieldOf("description", "").forGetter(BooleanVariable::description),
				Codec.BOOL.fieldOf("default").forGetter(BooleanVariable::defaultValue)
			).apply(builder) { key, displayName, description, default ->
				BooleanVariable(
					key,
					displayName.ifEmpty { Variable.defaultNameKey(key) },
					description.ifEmpty { Variable.defaultDescriptionKey(key) },
					default
				)
			}
		}
	}
}
