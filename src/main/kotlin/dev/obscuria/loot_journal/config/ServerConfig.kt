package dev.obscuria.loot_journal.config

import dev.obscuria.fragmentum.api.config.ConfigBuilder
import dev.obscuria.fragmentum.api.config.Configurable
import dev.obscuria.loot_journal.LootJournal

object ServerConfig {

	val SEND_PICKUPS: Configurable<Boolean>
	val BACKPACK_COMPAT: Configurable<Boolean>

	internal val VALUES: Set<Configurable<*>>

	init {
		val builder = ConfigBuilder.create("obscuria/loot_journal-server.toml")

		builder.comment(
			"===========[ Loot Journal Server Config ]===========",
			"            Need help or have questions?",
			"      Join our Discord: https://dsc.gg/obscuria",
			"====================================================",
			""
		)

		builder.comment(
			"Show players the exact number of items they picked up, even when only part of a stack fits",
			"into their inventory. Players without Loot Journal are not affected.",
			"If disabled, pickup amounts come from vanilla and may be inaccurate for partial pickups."
		)
		SEND_PICKUPS = builder.defineBool("send_pickups", true)
		builder.comment(
			"Also show pickups that go straight into a backpack added by another mod instead of the player's inventory.",
			"Works on Forge and NeoForge only, and only if 'send_pickups' is enabled.",
			"Turn this off if a backpack mod causes notifications for items the player did not actually receive."
		)
		BACKPACK_COMPAT = builder.defineBool("backpack_compat", true)

		VALUES = builder.buildServer(LootJournal.MOD_ID)
	}

	internal fun init() = Unit
}
