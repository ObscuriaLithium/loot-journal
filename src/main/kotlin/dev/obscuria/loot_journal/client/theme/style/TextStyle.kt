package dev.obscuria.loot_journal.client.theme.style

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.color.argbOf
import dev.obscuria.loot_journal.client.theme.style.vars.Var
import dev.obscuria.loot_journal.client.theme.style.vars.VarType
import net.minecraft.resources.ResourceLocation
import java.util.Optional

data class TextStyle(
	val font: Optional<ResourceLocation>,
	val nameColor: Var<ARGB>,
	val pickupCountColor: Var<ARGB>,
	val totalCountColor: Var<ARGB>,
	val dropShadow: Var<Boolean>,
	val ignoreFormatting: Var<Boolean>
) {

	companion object {

		private val WHITE: ARGB = argbOf("#FFFFFFFF")
		private val IMPLICIT_NAME_COLOR = implicitColor("name_color")
		private val IMPLICIT_PICKUP_COUNT_COLOR = implicitColor("pickup_count_color")
		private val IMPLICIT_TOTAL_COUNT_COLOR = implicitColor("total_count_color")
		private val TRUE: Var<Boolean> = Var.DirectVar(true)
		private val FALSE: Var<Boolean> = Var.DirectVar(false)

		val CODEC: Codec<TextStyle> = RecordCodecBuilder.create { builder ->
			builder.group(
				ResourceLocation.CODEC.optionalFieldOf("font").forGetter(TextStyle::font),
				Var.COLOR.optionalFieldOf("name_color", IMPLICIT_NAME_COLOR).forGetter(TextStyle::nameColor),
				Var.COLOR.optionalFieldOf("pickup_count_color", IMPLICIT_PICKUP_COUNT_COLOR).forGetter(TextStyle::pickupCountColor),
				Var.COLOR.optionalFieldOf("total_count_color", IMPLICIT_TOTAL_COUNT_COLOR).forGetter(TextStyle::totalCountColor),
				Var.BOOL.optionalFieldOf("drop_shadow", TRUE).forGetter(TextStyle::dropShadow),
				Var.BOOL.optionalFieldOf("ignore_formatting", FALSE).forGetter(TextStyle::ignoreFormatting)
			).apply(builder, ::TextStyle)
		}

		val DEFAULT = TextStyle(
			Optional.empty(),
			IMPLICIT_NAME_COLOR,
			IMPLICIT_PICKUP_COUNT_COLOR,
			IMPLICIT_TOTAL_COUNT_COLOR,
			TRUE,
			FALSE
		)

		private fun implicitColor(name: String): Var<ARGB> {
			return Var.ThemeVar(VarType.COLOR_ARGB, name, WHITE, true)
		}
	}
}
