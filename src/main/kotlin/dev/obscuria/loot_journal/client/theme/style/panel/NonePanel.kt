package dev.obscuria.loot_journal.client.theme.style.panel

import com.mojang.serialization.MapCodec
import dev.obscuria.loot_journal.client.renderer.PickupContext

object NonePanel : PickupPanel {

	val CODEC: MapCodec<NonePanel> = MapCodec.unit(NonePanel)

	override fun render(context: PickupContext) {}

	override fun codec() = CODEC
}
