package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.core.registries.Registries
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack

data class ItemTagCondition(
	val value: TagKey<Item>
) : ItemStackCondition {

	override fun matches(stack: ItemStack): Boolean {
		return stack.`is`(value)
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<ItemTagCondition> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				TagKey.codec(Registries.ITEM).fieldOf("value").forGetter(ItemTagCondition::value)
			).apply(builder, ::ItemTagCondition)
		}
	}
}
