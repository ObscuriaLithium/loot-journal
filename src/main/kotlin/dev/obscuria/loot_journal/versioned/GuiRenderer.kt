package dev.obscuria.loot_journal.versioned

import com.mojang.blaze3d.vertex.PoseStack
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.loot_journal.client.renderer.PickupRenderer
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.PlayerFaceRenderer
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal class GuiRenderer(
	val graphics: GuiGraphics
) : PickupRenderer {

	override val pose: PoseStack
		get() = graphics.pose()

	override fun fill(x: Int, y: Int, w: Int, h: Int, color: ARGB) {
		graphics.fill(x, y, x + w, y + h, color.decimal())
	}

	override fun blit(tex: ResourceLocation, x: Int, y: Int, u: Float, v: Float, w: Int, h: Int, wTex: Int, hTex: Int) {
		graphics.blit(tex, x, y, u, v, w, h, wTex, hTex)
	}

	override fun blit(tex: ResourceLocation, x: Int, y: Int, w: Int, h: Int, u: Float, v: Float, wReg: Int, hReg: Int, wTex: Int, hTex: Int) {
		graphics.blit(tex, x, y, w, h, u, v, wReg, hReg, wTex, hTex)
	}

	override fun renderString(text: Component, x: Int, y: Int, color: Int, dropShadow: Boolean) {
		graphics.drawString(Minecraft.getInstance().font, text, x, y, color, dropShadow)
	}

	override fun renderPlayerFace(player: AbstractClientPlayer, x: Int, y: Int, size: Int) {
		//~ if >1.20.1 'skinTextureLocation' -> 'skin'
		PlayerFaceRenderer.draw(graphics, player.skin, x, y, size)
	}

	override fun renderItem(stack: ItemStack, x: Int, y: Int) {
		graphics.renderFakeItem(stack, x, y)
	}
}
