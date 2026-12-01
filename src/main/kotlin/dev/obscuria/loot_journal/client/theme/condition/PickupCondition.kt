package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.MapCodec
import dev.obscuria.fragmentum.api.registry.BootstrapContext
import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.registry.LootJournalClientRegistries
import dev.obscuria.loot_journal.versioned.CodecHelper.dispatch

interface PickupCondition {

	fun matches(event: PickupEvent): Boolean

	fun codec(): MapCodec<out PickupCondition>

	companion object {

		val CODEC = LootJournalClientRegistries.PICKUP_CONDITION_TYPE.dispatch(PickupCondition::codec, "condition")

		internal fun bootstrap(context: BootstrapContext<MapCodec<out PickupCondition>>) {
			context.register("always", AlwaysCondition::CODEC)
			context.register("never", NeverCondition::CODEC)
			context.register("all_of", AllOfCondition::CODEC)
			context.register("any_of", AnyOfCondition::CODEC)
			context.register("none_of", NoneOfCondition::CODEC)
			context.register("is_item", IsItemCondition::CODEC)
			context.register("is_xp", IsXpCondition::CODEC)
			context.register("item", ItemCondition::CODEC)
			context.register("item_tag", ItemTagCondition::CODEC)
			context.register("mod", ModCondition::CODEC)
			context.register("rarity", RarityCondition::CODEC)
		}
	}
}
