package dev.obscuria.loot_journal.client.theme.variable

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.loot_journal.client.theme.BakedTheme

data class DoubleVariable(
	override val key: String,
	override val displayName: String,
	override val description: String,
	override val defaultValue: Double,
	val min: Double,
	val max: Double,
	val step: Double
) : Variable<Double> {

	override fun resolve(theme: BakedTheme): Double {
		return theme.overrides.getDouble(key)?.coerceIn(min, max) ?: defaultValue
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<DoubleVariable> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				Codec.STRING.fieldOf("key").forGetter(DoubleVariable::key),
				Codec.STRING.optionalFieldOf("display_name", "").forGetter(DoubleVariable::displayName),
				Codec.STRING.optionalFieldOf("description", "").forGetter(DoubleVariable::description),
				Codec.DOUBLE.fieldOf("default").forGetter(DoubleVariable::defaultValue),
				Codec.DOUBLE.optionalFieldOf("min", 0.0).forGetter(DoubleVariable::min),
				Codec.DOUBLE.optionalFieldOf("max", 2.0).forGetter(DoubleVariable::max),
				Codec.DOUBLE.optionalFieldOf("step", 0.05).forGetter(DoubleVariable::step)
			).apply(builder) { key, displayName, description, default, min, max, step ->
				val lower = minOf(min, default)
				val upper = maxOf(max, default)
				DoubleVariable(
					key,
					displayName.ifEmpty { Variable.defaultNameKey(key) },
					description.ifEmpty { Variable.defaultDescriptionKey(key) },
					default, lower, upper, if (step > 0.0) step else 0.05
				)
			}
		}
	}
}
