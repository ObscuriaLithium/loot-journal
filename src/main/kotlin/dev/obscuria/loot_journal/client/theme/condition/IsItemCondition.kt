package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.MapCodec
import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.event.ItemPickupEvent

object IsItemCondition : PickupCondition {

	val CODEC: MapCodec<IsItemCondition> = MapCodec.unit(IsItemCondition)

	override fun matches(event: PickupEvent) = event is ItemPickupEvent

	override fun codec() = CODEC
}
