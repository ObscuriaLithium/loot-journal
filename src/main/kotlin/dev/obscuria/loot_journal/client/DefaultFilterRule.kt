package dev.obscuria.loot_journal.client

import dev.obscuria.loot_journal.config.ClientConfig
import net.minecraft.world.item.ItemStack

enum class DefaultFilterRule {
	ALLOW_ALL,
	DENY_ALL;

	fun isAllowed(stack: ItemStack): Boolean {
		val namespace = stack.item.builtInRegistryHolder().key().location().namespace
		return if (this == ALLOW_ALL) {
			namespace !in ClientConfig.MOD_ID_BLACKLIST.get()
				&& stack.item !in ClientConfig.Cache.ITEM_BLACKLIST
				&& ClientConfig.Cache.TAG_BLACKLIST.none { stack.`is`(it) }
		} else {
			namespace in ClientConfig.MOD_ID_WHITELIST.get()
				|| stack.item in ClientConfig.Cache.ITEM_WHITELIST
				|| ClientConfig.Cache.TAG_WHITELIST.any { stack.`is`(it) }
		}
	}
}
