package dev.obscuria.loot_journal.client.theme.style.banner

import com.mojang.serialization.MapCodec
import dev.obscuria.loot_journal.client.renderer.PickupContext

object NoneBanner : PickupBanner {

	val CODEC: MapCodec<NoneBanner> = MapCodec.unit(NoneBanner)

	override fun render(context: PickupContext) {}

	override fun codec() = CODEC
}
