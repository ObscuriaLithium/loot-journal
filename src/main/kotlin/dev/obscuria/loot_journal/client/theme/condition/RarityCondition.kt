package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.world.item.ItemStack

data class RarityCondition(
	val value: String
) : ItemStackCondition {

	override fun matches(stack: ItemStack): Boolean {
		return stack.rarity.name.equals(value, ignoreCase = true)
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<RarityCondition> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				Codec.STRING.fieldOf("value").forGetter(RarityCondition::value)
			).apply(builder, ::RarityCondition)
		}
	}
}
