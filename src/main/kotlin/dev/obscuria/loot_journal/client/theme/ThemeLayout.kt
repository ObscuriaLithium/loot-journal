package dev.obscuria.loot_journal.client.theme

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.loot_journal.client.theme.style.vars.Var
import java.util.Optional

data class ThemeLayout(
	val screenMargin: Var<Int>,
	val paddingLeft: Var<Int>,
	val paddingRight: Var<Int>,
	val paddingTop: Var<Int>,
	val paddingBottom: Var<Int>
) {

	companion object {

		private val ZERO: Var<Int> = Var.DirectVar(0)
		val DEFAULT = ThemeLayout(ZERO, ZERO, ZERO, ZERO, ZERO)
		val CODEC: Codec<ThemeLayout> = RecordCodecBuilder.create { builder ->
			builder.group(
				Var.INT.optionalFieldOf("margin").forGetter { Optional.of(it.screenMargin) },
				Var.INT.optionalFieldOf("padding").forGetter { Optional.empty() },
				Var.INT.optionalFieldOf("padding_x").forGetter { Optional.empty() },
				Var.INT.optionalFieldOf("padding_y").forGetter { Optional.empty() },
				Var.INT.optionalFieldOf("padding_left").forGetter { Optional.of(it.paddingLeft) },
				Var.INT.optionalFieldOf("padding_right").forGetter { Optional.of(it.paddingRight) },
				Var.INT.optionalFieldOf("padding_top").forGetter { Optional.of(it.paddingTop) },
				Var.INT.optionalFieldOf("padding_bottom").forGetter { Optional.of(it.paddingBottom) }
			).apply(builder) { margin, padding, paddingX, paddingY, left, right, top, bottom ->
				ThemeLayout(
					pick(margin),
					pick(left, paddingX, padding),
					pick(right, paddingX, padding),
					pick(top, paddingY, padding),
					pick(bottom, paddingY, padding)
				)
			}
		}

		private fun pick(vararg candidates: Optional<Var<Int>>): Var<Int> {
			return candidates.firstOrNull { it.isPresent }?.get() ?: ZERO
		}
	}
}
