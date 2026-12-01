package dev.obscuria.loot_journal.client

import dev.obscuria.loot_journal.config.ClientConfig

enum class GrowthDirection {
	NATURAL,
	UP,
	DOWN;

	fun calculate(index: Int, step: Int): Int {
		return index * (if (resolve() == UP) -step else step)
	}

	fun resolve(): GrowthDirection {
		return if (this == NATURAL) ClientConfig.SCREEN_ANCHOR.get().direction else this
	}
}
