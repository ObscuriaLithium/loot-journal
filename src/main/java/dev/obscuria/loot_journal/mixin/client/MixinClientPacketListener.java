package dev.obscuria.loot_journal.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kikugie.fletching_table.annotation.MixinEnvironment;
import dev.obscuria.loot_journal.hook.HookClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
@MixinEnvironment(type = MixinEnvironment.Env.CLIENT)
public abstract class MixinClientPacketListener {

	private @Shadow ClientLevel level;

	@Inject(method = "handleTakeItemEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/util/thread/BlockableEventLoop;)V", shift = At.Shift.AFTER))
	private void handleTakeItemEntity$onHandle(ClientboundTakeItemEntityPacket packet, CallbackInfo info) {
		HookClientPacketListener.INSTANCE.onHandleTakeItemEntity(level, packet);
	}

	@WrapOperation(method = "handleTakeItemEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;playLocalSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V"))
	private void modifyPickupSound(
			ClientLevel level, double x, double y, double z, SoundEvent sound,
			SoundSource category, float volume, float pitch, boolean delay,
			Operation<Void> original
	) {
		HookClientPacketListener.INSTANCE.onPlayPickupSound(level, sound, volume, pitch, (actualSound, actualVolume, actualPitch) -> {
			original.call(level, x, y, z, actualSound, category, actualVolume, actualPitch, delay);
		});
	}
}
