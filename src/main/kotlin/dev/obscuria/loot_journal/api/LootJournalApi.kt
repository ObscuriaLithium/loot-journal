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
	 * @param sourceEntityId id of the item entity the stack was taken from. When the pickup is also reported by
	 * the vanilla take-item packet for this entity, the client shows only one notification.
	 * Leave it at the default if the pickup has no (or no vanilla-reported) item entity.
	 */
	@JvmStatic
	@JvmOverloads
	fun sendItemPicked(
		player: ServerPlayer,
		stack: ItemStack,
		sourceEntityId: Int = ClientboundItemPickedPayload.NO_ENTITY
	) {
		FragmentumNetworking.sendTo(player, ClientboundItemPickedPayload(stack, sourceEntityId))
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
