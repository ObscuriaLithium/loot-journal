package dev.obscuria.loot_journal.client.layout.token

import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.PickupStyle

interface LayoutToken {

	val id: String

	fun measureWidth(event: PickupEvent, style: PickupStyle): Int

	fun render(context: PickupContext, x: Int)
}
