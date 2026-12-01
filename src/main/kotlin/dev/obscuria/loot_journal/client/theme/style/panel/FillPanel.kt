package dev.obscuria.loot_journal.client.theme.style.panel

import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.vars.Var

data class FillPanel(
	val color: Var<ARGB>
) : PickupPanel {

	override fun render(context: PickupContext) {
		context.renderer.fill(0, 0, context.width, context.height, color.get())
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<FillPanel> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				Var.COLOR.fieldOf("color").forGetter(FillPanel::color)
			).apply(builder, ::FillPanel)
		}
	}
}
