package dev.obscuria.loot_journal.api

import dev.obscuria.fragmentum.api.network.FragmentumNetworking
import dev.obscuria.loot_journal.network.ClientboundItemPickedPayload
import dev.obscuria.loot_journal.network.ClientboundXpPickedPayload
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.item.ItemStack

object LootJournalApi {

	/**
	 * Sends an item pickup notification to the player from the server.
	 *
	 * @param player the player to notify
	 * @param stack the picked-up item stack
	 */
	@JvmStatic
	fun sendItemPicked(player: ServerPlayer, stack: ItemStack) {
		FragmentumNetworking.sendTo(player, ClientboundItemPickedPayload(stack))
	}

	/**
	 * Sends an experience pickup notification to the player from the server.
	 *
	 * @param player the player to notify
	 * @param count the amount of experience picked up
	 */
	@JvmStatic
	fun sendXpPicked(player: ServerPlayer, count: Int) {
		FragmentumNetworking.sendTo(player, ClientboundXpPickedPayload(count))
	}
}
