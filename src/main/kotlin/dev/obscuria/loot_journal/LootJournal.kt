package dev.obscuria.loot_journal

import dev.obscuria.fragmentum.Fragmentum
import dev.obscuria.fragmentum.api.network.FragmentumNetworking
import dev.obscuria.loot_journal.config.ServerConfig
import dev.obscuria.loot_journal.network.ClientboundItemPickedPayload
import dev.obscuria.loot_journal.network.ClientboundXpPickedPayload
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object LootJournal {

	const val MOD_ID: String = /*$ mod_id*/ "loot_journal";
	const val MOD_VERSION: String = /*$ mod_version*/ "7.0.0";
	const val MOD_FRIENDLY_NAME: String = /*$ mod_name*/ "Loot Journal";
	val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)

	fun id(path: String) = Fragmentum.id(MOD_ID, path)

	fun onInitialize() {
		ServerConfig.init()
		FragmentumNetworking.registrar(MOD_ID).apply {
			registerClientbound(ClientboundItemPickedPayload.INFO)
			registerClientbound(ClientboundXpPickedPayload.INFO)
		}
	}
}
