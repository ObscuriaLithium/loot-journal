package dev.obscuria.loot_journal.client.layout.token

import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.PickupStyle

data class GapToken(val size: Int) : LayoutToken {

	override val id: String = "GAP"

	override fun measureWidth(event: PickupEvent, style: PickupStyle): Int = size

	override fun render(context: PickupContext, x: Int) {}
}
