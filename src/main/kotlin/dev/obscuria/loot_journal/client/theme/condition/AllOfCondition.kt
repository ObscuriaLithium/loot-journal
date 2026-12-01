package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.loot_journal.client.event.PickupEvent

data class AllOfCondition(
	val terms: List<PickupCondition>
) : PickupCondition {

	override fun matches(event: PickupEvent): Boolean {
		return terms.all { it.matches(event) }
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<AllOfCondition> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				PickupCondition.CODEC.listOf().fieldOf("terms").forGetter(AllOfCondition::terms)
			).apply(builder, ::AllOfCondition)
		}
	}
}
