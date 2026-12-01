package dev.obscuria.loot_journal.client.layout.token

import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.renderer.PickupRenderUtil
import dev.obscuria.loot_journal.client.theme.style.PickupStyle

object IconToken : LayoutToken {

	override val id: String = "ICON"

	private const val ICON_SIZE = 16

	override fun measureWidth(event: PickupEvent, style: PickupStyle): Int {
		return ICON_SIZE + style.icon.paddingLeft.get() + style.icon.paddingRight.get()
	}

	override fun render(context: PickupContext, x: Int) {
		val scale = 1f + context.pulse * 0.2f
		val padding = if (context.isMirrored) {
			context.style.icon.paddingRight.get()
		} else {
			context.style.icon.paddingLeft.get()
		}
		val pivotX = x + padding + ICON_SIZE * 0.5
		val pivotY = PickupRenderUtil.PICKUP_HEIGHT * 0.5

		context.renderer.pose.pushPose()
		context.renderer.pose.translate(pivotX, pivotY, 0.0)
		context.renderer.pose.translate(0.0, -4.0 * context.pulse, 0.0)
		context.renderer.pose.scale(scale, scale, 1f)
		context.style.icon.render(context)
		context.renderer.pose.popPose()
	}
}
