package dev.obscuria.loot_journal.client.theme.style.panel

import com.mojang.serialization.MapCodec
import dev.obscuria.fragmentum.api.registry.BootstrapContext
import dev.obscuria.loot_journal.client.registry.LootJournalClientRegistries
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.versioned.CodecHelper.dispatch

interface PickupPanel {

	fun render(context: PickupContext)

	fun codec(): MapCodec<out PickupPanel>

	companion object {

		val CODEC = LootJournalClientRegistries.PICKUP_PANEL_TYPE.dispatch(PickupPanel::codec)

		internal fun bootstrap(context: BootstrapContext<MapCodec<out PickupPanel>>) {
			context.register("none", NonePanel::CODEC)
			context.register("fill", FillPanel::CODEC)
			context.register("nine_sliced", NineSlicedPanel::CODEC)
		}
	}
}
