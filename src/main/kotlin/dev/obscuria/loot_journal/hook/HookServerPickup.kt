package dev.obscuria.loot_journal.hook

import dev.obscuria.loot_journal.api.LootJournalApi
import dev.obscuria.loot_journal.config.ServerConfig
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object HookServerPickup {

	fun Player.onInventoryAdd(entity: ItemEntity, template: ItemStack, taken: Int) {
		report(entity, template, taken)
	}

	fun Player.onExternalPickup(entity: ItemEntity, snapshot: ItemStack) {
		val remaining = if (entity.isRemoved) 0 else entity.item.count
		report(entity, snapshot, snapshot.count - remaining)
	}

	private fun Player.report(entity: ItemEntity, stack: ItemStack, amount: Int) {
		if (amount <= 0 || stack.isEmpty) return
		if (this !is ServerPlayer || connection == null) return
		if (!ServerConfig.SEND_PICKUPS.get()) return
		LootJournalApi.sendItemPicked(this, stack.copyWithCount(amount), entity.id)
	}
}
