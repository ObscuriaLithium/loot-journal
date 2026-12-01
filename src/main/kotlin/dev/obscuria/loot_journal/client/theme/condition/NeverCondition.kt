package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.MapCodec
import dev.obscuria.loot_journal.client.event.PickupEvent

object NeverCondition : PickupCondition {

	val CODEC: MapCodec<NeverCondition> = MapCodec.unit(NeverCondition)

	override fun matches(event: PickupEvent) = false

	override fun codec() = CODEC
}
