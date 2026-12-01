package dev.obscuria.loot_journal.client.theme.style.banner

import com.mojang.serialization.MapCodec
import dev.obscuria.fragmentum.api.registry.BootstrapContext
import dev.obscuria.loot_journal.client.registry.LootJournalClientRegistries
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.versioned.CodecHelper.dispatch

interface PickupBanner {

	fun render(context: PickupContext)

	fun codec(): MapCodec<out PickupBanner>

	companion object {

		val CODEC = LootJournalClientRegistries.PICKUP_BANNER_TYPE.dispatch(PickupBanner::codec)

		internal fun bootstrap(context: BootstrapContext<MapCodec<out PickupBanner>>) {
			context.register("none", NoneBanner::CODEC)
			context.register("texture", TextureBanner::CODEC)
		}
	}
}
