package dev.obscuria.loot_journal.network

import dev.obscuria.loot_journal.api.LootJournalClientApi
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.world.entity.player.Player

internal object ClientPayloadListener {

	fun handle(player: Player, payload: ClientboundItemPickedPayload) {
		if (player !is AbstractClientPlayer) return
		LootJournalClientApi.notifyItemPicked(player, payload.stack)
	}

	fun handle(player: Player, payload: ClientboundXpPickedPayload) {
		if (player !is AbstractClientPlayer) return
		LootJournalClientApi.notifyXpPicked(player, payload.count)
	}
}
