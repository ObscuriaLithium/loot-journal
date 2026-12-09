package dev.obscuria.loot_journal.hook

import dev.obscuria.loot_journal.api.LootJournalClientApi
import dev.obscuria.loot_journal.api.LootJournalClientApi.notifyItemPicked
import dev.obscuria.loot_journal.api.LootJournalClientApi.notifyXpPicked
import dev.obscuria.loot_journal.client.HandledPickups
import dev.obscuria.loot_journal.config.ClientConfig
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.world.entity.ExperienceOrb
import net.minecraft.world.entity.item.ItemEntity
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object HookClientPacketListener {

	fun onHandleTakeItemEntity(level: ClientLevel, packet: ClientboundTakeItemEntityPacket) {
		if (!ClientConfig.ENABLE_LOOT_JOURNAL.get()) return
		val player = level.getEntity(packet.playerId) as? AbstractClientPlayer ?: return
		when (val entity = level.getEntity(packet.itemId)) {
			is ItemEntity -> {
				if (LootJournalClientApi.isLocalPlayer(player) && HandledPickups.consume(entity.id)) return
				notifyItemPicked(player, entity.item.copyWithCount(packet.amount))
			}
			is ExperienceOrb -> notifyXpPicked(player, entity.value)
		}
	}

	fun onPlayPickupSound(
		level: ClientLevel,
		sound: SoundEvent,
		volume: Float,
		pitch: Float,
		consumer: SoundEventConsumer
	) {
		if (ClientConfig.ENABLE_CUSTOM_SOUND.get() && sound == SoundEvents.ITEM_PICKUP) {
			val sound = ClientConfig.Cache.PICKUP_SOUND
			val volume = ClientConfig.SOUND_VOLUME.get()
			val pitch = level.random.triangle(ClientConfig.SOUND_PITCH.get(), ClientConfig.SOUND_PITCH_VARIANCE.get())
			consumer.accept(sound, volume.toFloat(), pitch.toFloat())
		} else consumer.accept(sound, volume, pitch)
	}

	fun interface SoundEventConsumer {

		fun accept(sound: SoundEvent, volume: Float, pitch: Float)
	}
}
