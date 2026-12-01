package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack

data class ItemCondition(
	val value: Item
) : ItemStackCondition {

	override fun matches(stack: ItemStack): Boolean {
		return stack.item == value
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<ItemCondition> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				BuiltInRegistries.ITEM.byNameCodec().fieldOf("value").forGetter(ItemCondition::value)
			).apply(builder, ::ItemCondition)
		}
	}
}
