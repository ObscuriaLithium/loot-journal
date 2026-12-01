package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.MapCodec
import dev.obscuria.loot_journal.client.event.PickupEvent

object AlwaysCondition : PickupCondition {

	val CODEC: MapCodec<AlwaysCondition> = MapCodec.unit(AlwaysCondition)

	override fun matches(event: PickupEvent) = true

	override fun codec() = CODEC
}
