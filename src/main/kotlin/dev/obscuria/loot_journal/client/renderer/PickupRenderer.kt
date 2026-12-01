package dev.obscuria.loot_journal.client.renderer

import com.mojang.blaze3d.vertex.PoseStack
import dev.obscuria.fragmentum.api.common.color.ARGB
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack

interface PickupRenderer {

	val pose: PoseStack

	fun fill(x: Int, y: Int, w: Int, h: Int, color: ARGB)

	fun blit(tex: ResourceLocation, x: Int, y: Int, u: Float, v: Float, w: Int, h: Int, wTex: Int, hTex: Int)

	fun blit(tex: ResourceLocation, x: Int, y: Int, w: Int, h: Int, u: Float, v: Float, wReg: Int, hReg: Int, wTex: Int, hTex: Int)

	fun renderString(text: Component, x: Int, y: Int, color: Int = 0xFFFFFF, dropShadow: Boolean = false)

	fun renderPlayerFace(player: AbstractClientPlayer, x: Int, y: Int, size: Int)

	fun renderItem(stack: ItemStack, x: Int, y: Int)
}
