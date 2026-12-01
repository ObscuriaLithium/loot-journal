package dev.obscuria.loot_journal.client.layout

import dev.obscuria.loot_journal.client.renderer.PickupRenderUtil

class LayoutResult {

	private val _entries = mutableListOf<LayoutEntry>()
	private var rawMinX = Int.MAX_VALUE
	private var rawMaxX = Int.MIN_VALUE

	val entries: List<LayoutEntry>
		get() = _entries
	val width: Int
		get() = if (_entries.isEmpty()) 0 else rawMaxX - rawMinX
	val height: Int
		get() = PickupRenderUtil.PICKUP_HEIGHT
	val minX: Int
		get() = if (_entries.isEmpty()) 0 else rawMinX
	val maxX: Int
		get() = if (_entries.isEmpty()) 0 else rawMaxX
	val centerX: Int
		get() = minX + width / 2
	val centerY: Int
		get() = height / 2

	fun add(entry: LayoutEntry) {
		_entries.add(entry)
		rawMinX = minOf(rawMinX, entry.x)
		rawMaxX = maxOf(rawMaxX, entry.x + entry.width)
	}

	fun findFirst(id: String): LayoutEntry? {
		return _entries.firstOrNull { it.token.id == id }
	}
}
