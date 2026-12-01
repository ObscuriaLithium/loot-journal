package dev.obscuria.loot_journal.client.theme.variable

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.loot_journal.client.theme.BakedTheme

data class IntVariable(
	override val key: String,
	override val displayName: String,
	override val description: String,
	override val defaultValue: Int,
	val min: Int,
	val max: Int,
	val step: Int
) : Variable<Int> {

	override fun resolve(theme: BakedTheme): Int {
		return theme.overrides.getInt(key)?.coerceIn(min, max) ?: defaultValue
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<IntVariable> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				Codec.STRING.fieldOf("key").forGetter(IntVariable::key),
				Codec.STRING.optionalFieldOf("display_name", "").forGetter(IntVariable::displayName),
				Codec.STRING.optionalFieldOf("description", "").forGetter(IntVariable::description),
				Codec.INT.fieldOf("default").forGetter(IntVariable::defaultValue),
				Codec.INT.optionalFieldOf("min", -32).forGetter(IntVariable::min),
				Codec.INT.optionalFieldOf("max", 32).forGetter(IntVariable::max),
				Codec.INT.optionalFieldOf("step", 1).forGetter(IntVariable::step)
			).apply(builder) { key, displayName, description, default, min, max, step ->
				val lower = minOf(min, default)
				val upper = maxOf(max, default)
				IntVariable(
					key,
					displayName.ifEmpty { Variable.defaultNameKey(key) },
					description.ifEmpty { Variable.defaultDescriptionKey(key) },
					default, lower, upper, maxOf(1, step)
				)
			}
		}
	}
}
