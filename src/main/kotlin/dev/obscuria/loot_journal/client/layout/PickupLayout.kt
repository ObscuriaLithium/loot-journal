package dev.obscuria.loot_journal.client.layout

import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.layout.token.LayoutToken
import dev.obscuria.loot_journal.client.layout.token.NameToken
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.PickupStyle

data class PickupLayout(
	val tokens: List<LayoutToken>
) {

	fun measure(event: PickupEvent, style: PickupStyle, mirrored: Boolean): LayoutResult {
		val result = LayoutResult()
		val ordered = if (mirrored) tokens.asReversed() else tokens

		var cursor = 0
		for (token in ordered) {
			val width = token.measureWidth(event, style)
			result.add(LayoutEntry(token, cursor, width))
			cursor += width
		}

		return result
	}

	fun measureTotalWidth(event: PickupEvent, style: PickupStyle): Int {
		return tokens.sumOf { it.measureWidth(event, style) }
	}

	fun render(context: PickupContext) {
		context.layout.entries.forEach { it.token.render(context, it.x) }
	}

	companion object {

		val DEFAULT = PickupLayout(listOf(NameToken))
	}
}
