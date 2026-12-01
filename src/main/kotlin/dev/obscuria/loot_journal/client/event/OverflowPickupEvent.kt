package dev.obscuria.loot_journal.client.event

import dev.obscuria.loot_journal.api.LootJournalClientApi
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.network.chat.Component
import net.minecraft.world.item.ItemStack
import kotlin.math.max

class OverflowPickupEvent(
	override val player: AbstractClientPlayer,
	stack: ItemStack
) : PickupEvent {

	constructor(event: ItemPickupEvent) : this(event.player, event.stack)

	override val displayName: Component = Component.translatable("pickup.loot_journal.overflow")
	override val supportsTotalCount: Boolean = false
	override val total: Int = 0

	override var count: Int = stack.count
		private set

	private val stacks = mutableListOf(stack)

	override fun renderIcon(context: PickupContext) {
		if (stacks.isEmpty()) return
		val interval = max(0.2, 1.0 - 0.05 * stacks.size)
		val index = (context.timeInSeconds / interval % stacks.size).toInt()
		context.renderer.renderItem(stacks[index], -8, -8)
	}

	override fun mergeWith(event: PickupEvent): Boolean {
		if (!LootJournalClientApi.isSamePlayer(player, event.player)) return false
		if (event !is OverflowPickupEvent) return false
		this.stacks.addAll(event.stacks)
		this.count += event.count
		return true
	}

	override fun bindStyle(style: PickupStyle) {}
}
