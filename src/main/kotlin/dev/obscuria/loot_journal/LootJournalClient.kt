package dev.obscuria.loot_journal

import dev.obscuria.loot_journal.client.registry.LootJournalClientRegistries
import dev.obscuria.loot_journal.client.registry.ThemeRegistry
import dev.obscuria.loot_journal.config.ClientConfig

object LootJournalClient {

	fun onInitializeClient() {
		LootJournalClientRegistries.init()
		ThemeRegistry.init()
		ClientConfig.init()
	}
}
