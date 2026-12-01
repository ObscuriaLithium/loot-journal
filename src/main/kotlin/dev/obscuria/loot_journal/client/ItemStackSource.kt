package dev.obscuria.loot_journal.client

import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack

enum class ItemStackSource(
	private val function: (Player, (ItemStack) -> Unit) -> Unit
) {
	INVENTORY({ player, consumer -> player.inventory.items.forEach(consumer) });

	fun forEach(player: Player, consumer: (ItemStack) -> Unit) {
		function.invoke(player, consumer)
	}
}
