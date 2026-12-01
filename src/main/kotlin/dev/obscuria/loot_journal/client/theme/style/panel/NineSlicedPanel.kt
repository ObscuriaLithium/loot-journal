package dev.obscuria.loot_journal.client.theme.style.panel

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.color.argbOf
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.vars.Var
import dev.obscuria.loot_journal.client.theme.util.intTuple
import net.minecraft.resources.ResourceLocation

data class NineSlicedPanel(
	val texture: ResourceLocation,
	val textureWidth: Int,
	val textureHeight: Int,
	val uOffset: Int,
	val vOffset: Int,
	val uWidth: Int,
	val vHeight: Int,
	val uSlice: Int,
	val vSlice: Int,
	val tint: Var<ARGB> = NO_TINT
) : PickupPanel {

	override fun render(context: PickupContext) {
		context.pushModulate(tint.get())
		renderSlices(context)
		context.popModulate()
	}

	private fun renderSlices(context: PickupContext) {
		val targetWidth = context.width
		val targetHeight = context.height
		val mirrored = context.isMirrored

		val left = uSlice
		val right = uSlice
		val top = vSlice
		val bottom = vSlice

		val centerW = targetWidth - left - right
		val centerH = targetHeight - top - bottom

		val texCenterW = uWidth - left - right
		val texCenterH = vHeight - top - bottom

		val uLeft = uOffset
		val uRight = uOffset + uWidth - right
		val uCenter = uOffset + left

		val vTop = vOffset
		val vBottom = vOffset + vHeight - bottom
		val vCenter = vOffset + top

		blitSlice(
			context, 0, 0, left, top,
			if (mirrored) uRight else uLeft, vTop,
			left, top, mirrored
		)

		blitSlice(
			context, targetWidth - right, 0, right, top,
			if (mirrored) uLeft else uRight, vTop,
			right, top, mirrored
		)

		blitSlice(
			context, 0, targetHeight - bottom, left, bottom,
			if (mirrored) uRight else uLeft, vBottom,
			left, bottom, mirrored
		)

		blitSlice(
			context, targetWidth - right, targetHeight - bottom, right, bottom,
			if (mirrored) uLeft else uRight, vBottom,
			right, bottom, mirrored
		)

		blitSlice(
			context, left, 0, centerW, top,
			uCenter, vTop,
			texCenterW, top, mirrored
		)

		blitSlice(
			context, left, targetHeight - bottom, centerW, bottom,
			uCenter, vBottom,
			texCenterW, bottom, mirrored
		)

		blitSlice(
			context, 0, top, left, centerH,
			if (mirrored) uRight else uLeft, vCenter,
			left, texCenterH, mirrored
		)

		blitSlice(
			context, targetWidth - right, top, right, centerH,
			if (mirrored) uLeft else uRight, vCenter,
			right, texCenterH, mirrored
		)

		blitSlice(
			context, left, top, centerW, centerH,
			uCenter, vCenter,
			texCenterW, texCenterH, mirrored
		)
	}

	override fun codec() = CODEC

	private fun blitSlice(
		context: PickupContext,
		x: Int, y: Int,
		w: Int, h: Int,
		u: Int, v: Int,
		texW: Int, texH: Int,
		mirrored: Boolean
	) {
		val actualU = if (mirrored) u + texW else u
		val actualTexW = if (mirrored) -texW else texW

		context.renderer.blit(
			texture, x, y, w, h,
			actualU.toFloat(), v.toFloat(), actualTexW, texH,
			textureWidth, textureHeight
		)
	}

	companion object {

		private val NO_TINT: Var<ARGB> = Var.DirectVar(argbOf("#FFFFFFFF"))

		val CODEC: MapCodec<NineSlicedPanel> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				ResourceLocation.CODEC.fieldOf("texture").forGetter(NineSlicedPanel::texture),
				intTuple(2).fieldOf("size").forGetter { listOf(it.textureWidth, it.textureHeight) },
				intTuple(4).fieldOf("region").forGetter { listOf(it.uOffset, it.vOffset, it.uWidth, it.vHeight) },
				Codec.INT.fieldOf("slice").forGetter(NineSlicedPanel::uSlice),
				Var.COLOR.optionalFieldOf("tint", NO_TINT).forGetter(NineSlicedPanel::tint)
			).apply(builder) { texture, size, region, slice, tint ->
				NineSlicedPanel(
					texture,
					size[0],
					size[1],
					region[0],
					region[1],
					region[2],
					region[3],
					slice,
					slice,
					tint
				)
			}
		}
	}
}
