package dev.obscuria.loot_journal.client.theme

import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.theme.condition.RootCondition
import dev.obscuria.loot_journal.client.theme.style.PickupStyle

data class ThemeRule(
	val condition: RootCondition,
	val style: PickupStyle
) {

	fun matches(event: PickupEvent): Boolean {
		return condition.matches(event)
	}
}
