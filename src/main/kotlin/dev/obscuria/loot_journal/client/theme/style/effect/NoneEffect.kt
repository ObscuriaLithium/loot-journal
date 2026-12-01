package dev.obscuria.loot_journal.client.theme.style.effect

import com.mojang.serialization.MapCodec
import dev.obscuria.loot_journal.client.renderer.PickupContext

object NoneEffect : IconEffect {

	val CODEC: MapCodec<NoneEffect> = MapCodec.unit(NoneEffect)

	override fun render(context: PickupContext) {}

	override fun codec() = CODEC
}
