package dev.obscuria.loot_journal.client.layout.token

import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style

object NameToken : LayoutToken {

	override val id: String = "NAME"

	override fun measureWidth(event: PickupEvent, style: PickupStyle): Int {
		return Minecraft.getInstance().font.width(event.displayName)
	}

	override fun render(context: PickupContext, x: Int) {
		val color = context.style.text.nameColor.get().toRGB().decimal()
		val text = Component.empty()
			.append(context.event.displayName)
			.withStyle(Style.EMPTY.withColor(color))
		context.renderer.renderString(text, x, 3, dropShadow = context.style.text.dropShadow.get())
	}
}
