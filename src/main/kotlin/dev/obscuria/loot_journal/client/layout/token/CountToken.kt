package dev.obscuria.loot_journal.client.layout.token

import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.renderer.PickupRenderUtil
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style

object CountToken : LayoutToken {

	override val id: String = "COUNT"

	override fun measureWidth(event: PickupEvent, style: PickupStyle): Int {
		val count = event.count
		if (count == 0) return 0
		return Minecraft.getInstance().font.width(format(count, null))
	}

	override fun render(context: PickupContext, x: Int) {
		val count = context.event.count
		if (count == 0) return
		context.renderer.renderString(
			format(count, context.style), x, 3,
			dropShadow = context.style.text.dropShadow.get()
		)
	}

	private fun format(count: Int, style: PickupStyle?): Component {
		val color = style?.text?.pickupCountColor?.get()?.toRGB()?.decimal() ?: 0xffffff
		return Component
			.literal("x" + PickupRenderUtil.abbreviate(count))
			.withStyle(Style.EMPTY.withColor(color))
	}
}
