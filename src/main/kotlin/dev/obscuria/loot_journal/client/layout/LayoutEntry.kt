package dev.obscuria.loot_journal.client.layout

import dev.obscuria.loot_journal.client.layout.token.LayoutToken

data class LayoutEntry(
	val token: LayoutToken,
	val x: Int,
	val width: Int
) {

	val centerX: Int
		get() = x + width / 2
}
