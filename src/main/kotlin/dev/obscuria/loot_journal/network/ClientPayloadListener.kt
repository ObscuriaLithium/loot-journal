package dev.obscuria.loot_journal.network

import dev.obscuria.loot_journal.api.LootJournalClientApi
import dev.obscuria.loot_journal.client.HandledPickups
import dev.obscuria.loot_journal.config.ClientConfig
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.world.entity.player.Player

internal object ClientPayloadListener {

	fun handle(player: Player, payload: ClientboundItemPickedPayload) {
		if (ClientConfig.IGNORE_SERVER_PICKUPS.get()) return
		if (player !is AbstractClientPlayer) return
		HandledPickups.mark(payload.entityId)
		LootJournalClientApi.notifyItemPicked(player, payload.stack)
	}

	fun handle(player: Player, payload: ClientboundXpPickedPayload) {
		if (player !is AbstractClientPlayer) return
		LootJournalClientApi.notifyXpPicked(player, payload.count)
	}
}
