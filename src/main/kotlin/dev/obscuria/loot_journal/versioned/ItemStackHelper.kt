package dev.obscuria.loot_journal.versioned

import net.minecraft.world.item.ItemStack
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object ItemStackHelper {

	fun isSameItemSameData(first: ItemStack, second: ItemStack): Boolean {
		//? 1.20.1
		//return ItemStack.isSameItemSameTags(first, second)
		//? 1.21.1
		return ItemStack.isSameItemSameComponents(first, second)
	}

	fun ItemStack.hasCustomName(): Boolean {
		//? 1.20.1
		//return hasCustomHoverName()
		//? 1.21.1
		return has(net.minecraft.core.component.DataComponents.CUSTOM_NAME)
	}
}
