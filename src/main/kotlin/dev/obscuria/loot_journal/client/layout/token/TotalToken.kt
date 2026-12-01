package dev.obscuria.loot_journal.client.layout.token

import dev.obscuria.loot_journal.api.LootJournalClientApi
import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.renderer.PickupRenderUtil
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style

object TotalToken : LayoutToken {

	override val id: String = "TOTAL"

	override fun measureWidth(event: PickupEvent, style: PickupStyle): Int {
		if (!LootJournalClientApi.isLocalPlayer(event.player)) return 12
		if (!event.supportsTotalCount) return 0
		return Minecraft.getInstance().font.width(format(event.total, null))
	}

	override fun render(context: PickupContext, x: Int) {
		val event = context.event
		if (LootJournalClientApi.isLocalPlayer(event.player)) {
			if (!event.supportsTotalCount) return
			context.renderer.renderString(
				format(event.total, context.style), x, 3,
				dropShadow = context.style.text.dropShadow.get()
			)
		} else {
			context.renderer.renderPlayerFace(event.player, x, 1, 12)
		}
	}

	private fun format(total: Int, style: PickupStyle?): Component {
		val color = style?.text?.totalCountColor?.get()?.toRGB()?.decimal() ?: 0xffffff
		return Component
			.literal(PickupRenderUtil.abbreviate(total))
			.withStyle(Style.EMPTY.withColor(color))
	}
}
