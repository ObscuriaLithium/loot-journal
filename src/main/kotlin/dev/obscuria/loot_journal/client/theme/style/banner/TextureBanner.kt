package dev.obscuria.loot_journal.client.theme.style.banner

import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.color.argbOf
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.vars.Var
import dev.obscuria.loot_journal.client.theme.util.intTuple
import net.minecraft.resources.ResourceLocation

data class TextureBanner(
	val texture: ResourceLocation,
	val textureWidth: Int,
	val textureHeight: Int,
	val uOffset: Int,
	val vOffset: Int,
	val uWidth: Int,
	val vHeight: Int,
	val pivotX: Int,
	val pivotY: Int,
	val tint: Var<ARGB> = NO_TINT
) : PickupBanner {

	override fun render(context: PickupContext) {
		val x: Int
		val u: Int
		val w: Int

		if (context.isMirrored) {
			x = -(uWidth - pivotX)
			u = uOffset + uWidth
			w = -uWidth
		} else {
			x = -pivotX
			u = uOffset
			w = uWidth
		}

		val y = -pivotY

		context.pushModulate(tint.get())
		context.renderer.blit(
			texture, x, y, uWidth, vHeight,
			u.toFloat(), vOffset.toFloat(), w, vHeight,
			textureWidth, textureHeight
		)
		context.popModulate()
	}

	override fun codec() = CODEC

	companion object {

		private val NO_TINT: Var<ARGB> = Var.DirectVar(argbOf("#FFFFFFFF"))

		val CODEC: MapCodec<TextureBanner> = RecordCodecBuilder.mapCodec { builder ->
			builder.group(
				ResourceLocation.CODEC.fieldOf("texture").forGetter(TextureBanner::texture),
				intTuple(2).fieldOf("size").forGetter { listOf(it.textureWidth, it.textureHeight) },
				intTuple(4).fieldOf("region").forGetter { listOf(it.uOffset, it.vOffset, it.uWidth, it.vHeight) },
				intTuple(2).fieldOf("pivot").forGetter { listOf(it.pivotX, it.pivotY) },
				Var.COLOR.optionalFieldOf("tint", NO_TINT).forGetter(TextureBanner::tint)
			).apply(builder) { texture, size, region, pivot, tint ->
				TextureBanner(texture, size[0], size[1], region[0], region[1], region[2], region[3], pivot[0], pivot[1], tint)
			}
		}
	}
}
