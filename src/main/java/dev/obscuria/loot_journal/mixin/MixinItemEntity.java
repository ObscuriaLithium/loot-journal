package dev.obscuria.loot_journal.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import dev.obscuria.loot_journal.hook.HookServerPickup;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemEntity.class)
@MixinEnvironment(type = MixinEnvironment.Env.DEFAULT)
public abstract class MixinItemEntity {

	@WrapOperation(method = "playerTouch", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;add(Lnet/minecraft/world/item/ItemStack;)Z"))
	private boolean playerTouch$measureInventoryAdd(Inventory inventory, ItemStack stack, Operation<Boolean> original, Player player) {
		final var before = stack.getCount();
		final var template = stack.copy();
		final var result = original.call(inventory, stack);
		HookServerPickup.INSTANCE.onInventoryAdd(player, (ItemEntity) (Object) this, template, before - stack.getCount());
		return result;
	}
}
