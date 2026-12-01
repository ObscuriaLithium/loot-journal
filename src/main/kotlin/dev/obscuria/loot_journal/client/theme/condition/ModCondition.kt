package dev.obscuria.loot_journal.client.theme.condition

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.world.item.ItemStack

data class ModCondition(
	val value: String
) : ItemStackCondition {

	@Suppress("DEPRECATION")
	override fun matches(stack: ItemStack): Boolean {
		return stack.item.builtInRegistryHolder().key().location().namespace == value
	}

	override fun codec() = CODEC

	companion object {

		val CODEC: MapCodec<ModCondition> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				Codec.STRING.fieldOf("value").forGetter(ModCondition::value)
			).apply(builder, ::ModCondition)
		}
	}
}
