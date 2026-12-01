package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.datafixers.util.Pair
import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.DynamicOps
import dev.obscuria.loot_journal.client.event.PickupEvent

data class RootCondition(
	val condition: PickupCondition
) {

	fun matches(event: PickupEvent): Boolean {
		return condition.matches(event)
	}

	companion object {

		val CODEC: Codec<RootCondition> = object : Codec<RootCondition> {

			override fun <T> encode(input: RootCondition, ops: DynamicOps<T>, prefix: T): DataResult<T> {
				return PickupCondition.CODEC.encode(input.condition, ops, prefix)
			}

			override fun <T> decode(ops: DynamicOps<T>, input: T): DataResult<Pair<RootCondition, T>> {
				val parsed = ConditionShorthand.parse(ops, input)
				val problem = parsed.error()
				if (problem.isPresent) {
					val message = problem.get().message()
					return DataResult.error { message }
				}
				return DataResult.success(Pair.of(RootCondition(parsed.result().get()), input))
			}
		}

		val EMPTY = RootCondition(AlwaysCondition)
	}
}
