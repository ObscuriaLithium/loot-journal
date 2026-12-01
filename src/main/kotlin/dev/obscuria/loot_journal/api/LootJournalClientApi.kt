package dev.obscuria.loot_journal.api

import dev.obscuria.loot_journal.client.event.ItemPickupEvent
import dev.obscuria.loot_journal.client.event.XpPickupEvent
import dev.obscuria.loot_journal.client.renderer.PickupOverlay
import dev.obscuria.loot_journal.config.ClientConfig
import net.minecraft.client.Minecraft
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.EquipmentSlot
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.Rarity

object LootJournalClientApi {

	/**
	 * Notifies the client about an item pickup, subject to the configured display and tracking settings.
	 *
	 * @param player the player who picked up the item
	 * @param stack the picked-up item stack
	 */
	@JvmStatic
	fun notifyItemPicked(player: AbstractClientPlayer, stack: ItemStack) {
		if (!ClientConfig.ENABLE_LOOT_JOURNAL.get()) return
		if (stack.isEmpty) return
		if (isLocalPlayer(player)) {
			if (!ClientConfig.SHOW_ITEM_PICKUPS.get()) return
		} else {
			if (!ClientConfig.TRACK_ITEM_PICKUPS.get()) return
			if (!isTrackablePlayer(player)) return
		}
		if (!isAllowed(player, stack)) return
		PickupOverlay.add(ItemPickupEvent(player, stack))
	}

	/**
	 * Notifies the client about an experience pickup, subject to the configured display and tracking settings.
	 *
	 * @param player the player who picked up the experience
	 * @param count the amount of experience picked up
	 */
	@JvmStatic
	fun notifyXpPicked(player: AbstractClientPlayer, count: Int) {
		if (!ClientConfig.ENABLE_LOOT_JOURNAL.get()) return
		if (isLocalPlayer(player)) {
			if (!ClientConfig.SHOW_XP_PICKUPS.get()) return
		} else {
			if (!ClientConfig.TRACK_XP_PICKUPS.get()) return
			if (!isTrackablePlayer(player)) return
		}
		PickupOverlay.add(XpPickupEvent(player, count))
	}

	/**
	 * Checks whether an item pickup notification is allowed by the configured filtering rules.
	 *
	 * @param player the player who picked up the item
	 * @param stack the picked-up item stack
	 * @return whether the item is allowed to appear in the pickup journal
	 */
	@JvmStatic
	fun isAllowed(player: Player, stack: ItemStack): Boolean {
		if (!ClientConfig.ENABLE_FILTERING.get()) return true
		val isLocal = isLocalPlayer(player)
		if (stack.rarity == Rarity.COMMON) {
			if (isLocal && ClientConfig.HIDE_YOUR_COMMON_ITEMS.get()) return false
			if (!isLocal && ClientConfig.HIDE_OTHER_COMMON_ITEMS.get()) return false
		}
		return ClientConfig.DEFAULT_FILTER_RULE.get().isAllowed(stack)
	}

	/**
	 * Checks whether the given player is the local client player.
	 *
	 * @param player the player to check
	 * @return whether the player is the local client player
	 */
	@JvmStatic
	fun isLocalPlayer(player: Player?): Boolean {
		return isSamePlayer(Minecraft.getInstance().player, player)
	}

	/**
	 * Checks whether a player can be tracked.
	 *
	 * @param player the player to check
	 * @return whether the player meets the tracking requirements
	 */
	@JvmStatic
	fun isTrackablePlayer(player: Player?): Boolean {
		if (player == null || !player.isAlive || player.isSpectator) return false
		if (player.hasEffect(MobEffects.INVISIBILITY)) return false
		if (player.getItemBySlot(EquipmentSlot.HEAD).`is`(Items.CARVED_PUMPKIN)) return false
		if (!ClientConfig.ENABLE_PLAYER_FILTERING.get()) return true
		return player.gameProfile.name in ClientConfig.PLAYER_WHITELIST.get()
	}

	/**
	 * Checks whether two player instances represent the same player.
	 *
	 * @param first the first player
	 * @param second the second player
	 * @return whether both players have the same UUID
	 */
	@JvmStatic
	fun isSamePlayer(first: Player?, second: Player?): Boolean {
		if (first == null || second == null) return false
		return first.gameProfile.id == second.gameProfile.id
	}
}
