package dev.obscuria.loot_journal.client.theme.style.icon

import com.mojang.serialization.MapCodec
import dev.obscuria.fragmentum.api.registry.BootstrapContext
import dev.obscuria.loot_journal.client.registry.LootJournalClientRegistries
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.vars.Var
import dev.obscuria.loot_journal.client.theme.util.withDefaultType
import dev.obscuria.loot_journal.versioned.CodecHelper.dispatch

interface PickupIcon {

	val paddingLeft: Var<Int>
	val paddingRight: Var<Int>

	fun render(context: PickupContext)

	fun codec(): MapCodec<out PickupIcon>

	companion object {

		val CODEC = LootJournalClientRegistries.PICKUP_ICON_TYPE.dispatch(PickupIcon::codec).withDefaultType("simple")

		internal fun bootstrap(context: BootstrapContext<MapCodec<out PickupIcon>>) {
			context.register("simple", SimpleIcon::CODEC)
		}
	}
}
