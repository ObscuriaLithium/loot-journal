package dev.obscuria.loot_journal.platform.neoforge

//? neoforge {
import dev.obscuria.loot_journal.config.ServerConfig
import dev.obscuria.loot_journal.hook.HookServerPickup.onExternalPickup
import net.minecraft.world.item.ItemStack
import net.neoforged.bus.api.EventPriority
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.common.util.TriState
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent

object NeoforgePickupEvents {

	private var snapshot: ItemStack = ItemStack.EMPTY
	private var snapshotEntityId = -1

	fun register(eventBus: IEventBus) {
		eventBus.addListener(EventPriority.HIGHEST, true, ::captureSnapshot)
		eventBus.addListener(EventPriority.LOWEST, true, ::resolveSnapshot)
	}

	private fun captureSnapshot(event: ItemEntityPickupEvent.Pre) {
		reset()
		if (!ServerConfig.SEND_PICKUPS.get()) return
		val entity = event.itemEntity
		if (entity.isRemoved || entity.item.isEmpty) return
		snapshot = entity.item.copy()
		snapshotEntityId = entity.id
	}

	private fun resolveSnapshot(event: ItemEntityPickupEvent.Pre) {
		val entity = event.itemEntity
		val taken = snapshot
		val sameEntity = snapshotEntityId == entity.id
		reset()
		if (!sameEntity || taken.isEmpty) return
		if (event.canPickup() == TriState.DEFAULT) return
		event.player.onExternalPickup(entity, taken)
	}

	private fun reset() {
		snapshot = ItemStack.EMPTY
		snapshotEntityId = -1
	}
}
//?}
