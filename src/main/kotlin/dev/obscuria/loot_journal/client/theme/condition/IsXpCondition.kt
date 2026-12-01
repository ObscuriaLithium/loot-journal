package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.MapCodec
import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.event.XpPickupEvent

object IsXpCondition : PickupCondition {

	val CODEC: MapCodec<IsXpCondition> = MapCodec.unit(IsXpCondition)

	override fun matches(event: PickupEvent) = event is XpPickupEvent

	override fun codec() = CODEC
}
