package dev.obscuria.loot_journal.client.event

import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.network.chat.Component

interface PickupEvent {

	val displayName: Component
	val player: AbstractClientPlayer
	val supportsTotalCount: Boolean
	val count: Int
	val total: Int

	fun renderIcon(context: PickupContext)

	fun mergeWith(event: PickupEvent): Boolean

	fun bindStyle(style: PickupStyle)
}
