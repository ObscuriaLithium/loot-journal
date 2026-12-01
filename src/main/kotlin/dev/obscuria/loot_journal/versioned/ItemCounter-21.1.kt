package dev.obscuria.loot_journal.versioned

//? 1.21.1 {
import net.minecraft.core.component.DataComponents
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.component.ItemContainerContents
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object ItemCounter {

	fun count(target: ItemStack, stack: ItemStack): Int {
		return countSelf(target, stack) + countContainer(target, stack)
	}

	private fun countSelf(target: ItemStack, stack: ItemStack): Int {
		return if (ItemStack.isSameItem(target, stack)) stack.count else 0
	}

	private fun countContainer(target: ItemStack, stack: ItemStack): Int {
		val container = stack.get(DataComponents.CONTAINER) ?: return 0
		if (container === ItemContainerContents.EMPTY) return 0
		return container.nonEmptyItems().sumOf { count(target, it) }
	}
}
//?}
