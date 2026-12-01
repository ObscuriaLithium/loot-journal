package dev.obscuria.loot_journal.client.event

import com.mojang.blaze3d.systems.RenderSystem
import dev.obscuria.loot_journal.LootJournal
import dev.obscuria.loot_journal.api.LootJournalClientApi
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import net.minecraft.ChatFormatting
import net.minecraft.client.Minecraft
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceLocation
import kotlin.math.cos

class XpPickupEvent(
	override val player: AbstractClientPlayer,
	override var count: Int
) : PickupEvent {

	override val supportsTotalCount: Boolean
		get() = true

	override val displayName: Component
		get() = buildDisplayName()

	override val total: Int
		get() = Minecraft.getInstance().player?.totalExperience ?: 0

	private var style: PickupStyle = PickupStyle.DEFAULT

	override fun renderIcon(context: PickupContext) {
		context.renderer.blit(ICON, -8, -8, 0f, 0f, 16, 16, 16, 32)
		RenderSystem.enableBlend()
		context.pushModulate(0.5f + 0.5f * cos(context.timeInSeconds * 10f))
		context.renderer.blit(ICON, -8, -8, 0f, 16f, 16, 16, 16, 32)
		context.popModulate()
		RenderSystem.disableBlend()
	}

	override fun mergeWith(event: PickupEvent): Boolean {
		if (!LootJournalClientApi.isSamePlayer(player, event.player)) return false
		if (event !is XpPickupEvent) return false
		this.count += event.count
		return true
	}

	override fun bindStyle(style: PickupStyle) {
		this.style = style
	}

	private fun buildDisplayName(): Component {
		val result = Component.translatable("pickup.loot_journal.xp")
		if (style.text.ignoreFormatting.get()) return result
		return result.withStyle(ChatFormatting.GREEN)
	}

	private companion object {

		val ICON: ResourceLocation = LootJournal.id("textures/gui/experience.png")
	}
}
