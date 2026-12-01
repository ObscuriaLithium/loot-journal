package dev.obscuria.loot_journal.client

import dev.obscuria.loot_journal.versioned.ItemStackHelper
import dev.obscuria.loot_journal.versioned.ItemStackHelper.hasCustomName
import net.minecraft.world.item.ItemStack

enum class MergeMode(
	private val predicate: (ItemStack, ItemStack) -> Boolean
) {
	TYPE_NAMED(::isSameItemNamed),
	TYPE(ItemStack::isSameItem),
	STRICT(ItemStackHelper::isSameItemSameData),
	NONE({ _, _ -> false });

	fun canMerge(first: ItemStack, second: ItemStack): Boolean {
		return predicate.invoke(first, second)
	}
}

private fun isSameItemNamed(first: ItemStack, second: ItemStack): Boolean {
	return ItemStack.isSameItem(first, second)
		&& !first.hasCustomName()
		&& !second.hasCustomName()
}
