package dev.obscuria.loot_journal.client.theme.condition

import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.event.ItemPickupEvent
import net.minecraft.world.item.ItemStack

interface ItemStackCondition : PickupCondition {

	fun matches(stack: ItemStack): Boolean

	override fun matches(event: PickupEvent): Boolean {
		return event is ItemPickupEvent && matches(event.stack)
	}
}
