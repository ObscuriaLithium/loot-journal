package dev.obscuria.loot_journal.versioned

//? 1.20.1 {
/*import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.ListTag
import net.minecraft.world.item.ItemStack
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object ItemCounter {

	private const val TAG_BLOCK: String = "BlockEntityTag"
	private const val TAG_ITEMS: String = "Items"

	fun count(target: ItemStack, stack: ItemStack): Int {
		return countSelf(target, stack) + countShulkerBox(target, stack) + countContainer(target, stack)
	}

	private fun countSelf(target: ItemStack, stack: ItemStack): Int {
		return if (ItemStack.isSameItem(target, stack)) stack.count else 0
	}

	private fun countShulkerBox(target: ItemStack, stack: ItemStack): Int {
		return (stack.tag?.get(TAG_BLOCK) as? CompoundTag)?.let { compound ->
			(compound.get(TAG_ITEMS) as? ListTag)?.let { list ->
				countPackedList(target, list)
			} ?: 0
		} ?: 0
	}

	private fun countContainer(target: ItemStack, stack: ItemStack): Int {
		return (stack.tag?.get(TAG_ITEMS) as? ListTag)?.let { list ->
			countPackedList(target, list)
		} ?: 0
	}

	private fun countPackedList(target: ItemStack, list: ListTag): Int {
		return list.sumOf {
			if (it !is CompoundTag) 0
			else count(target, ItemStack.of(it))
		}
	}
}
*///?}
