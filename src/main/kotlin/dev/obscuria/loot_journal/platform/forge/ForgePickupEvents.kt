package dev.obscuria.loot_journal.platform.forge

//? forge {
/*import dev.obscuria.loot_journal.config.ServerConfig
import dev.obscuria.loot_journal.hook.HookServerPickup.onExternalPickup
import net.minecraft.world.item.ItemStack
import net.minecraftforge.event.entity.player.EntityItemPickupEvent
import net.minecraftforge.eventbus.api.Event
import net.minecraftforge.eventbus.api.EventPriority
import net.minecraftforge.eventbus.api.IEventBus
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object ForgePickupEvents {

	private var snapshot = ItemStack.EMPTY
	private var snapshotEntityId = -1

	fun register(eventBus: IEventBus) {
		eventBus.addListener(EventPriority.HIGHEST, true, ::captureSnapshot)
		eventBus.addListener(EventPriority.LOWEST, true, ::resolveSnapshot)
	}

	private fun captureSnapshot(event: EntityItemPickupEvent) {
		reset()
		if (!ServerConfig.BACKPACK_COMPAT.get()) return
		val entity = event.item
		if (entity.isRemoved || entity.item.isEmpty) return
		snapshot = entity.item.copy()
		snapshotEntityId = entity.id
	}

	private fun resolveSnapshot(event: EntityItemPickupEvent) {
		val entity = event.item
		val taken = snapshot
		val sameEntity = snapshotEntityId == entity.id
		reset()
		if (!sameEntity || taken.isEmpty) return
		if (!event.isCanceled && event.result == Event.Result.DEFAULT) return
		event.entity.onExternalPickup(entity, taken)
	}

	private fun reset() {
		snapshot = ItemStack.EMPTY
		snapshotEntityId = -1
	}
}
*///?}
