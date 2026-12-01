package dev.obscuria.loot_journal.client.event

import dev.obscuria.loot_journal.api.LootJournalClientApi
import dev.obscuria.loot_journal.client.ItemStackSource
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import dev.obscuria.loot_journal.config.ClientConfig
import dev.obscuria.loot_journal.versioned.ItemCounter
import dev.obscuria.loot_journal.versioned.ItemStackHelper.hasCustomName
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.Font
import net.minecraft.client.player.AbstractClientPlayer
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style
import net.minecraft.world.item.ItemStack

class ItemPickupEvent(
	override val player: AbstractClientPlayer,
	val stack: ItemStack
) : PickupEvent {

	override var displayName: Component = Component.empty()
		private set
	override var count: Int = stack.count
		private set
	override var total: Int = 0
		private set

	override val supportsTotalCount: Boolean
		get() = LootJournalClientApi.isLocalPlayer(player)

	private var style: PickupStyle = PickupStyle.DEFAULT

	init {
		recountTotalCount(count)
	}

	override fun renderIcon(context: PickupContext) {
		context.renderer.renderItem(stack, -8, -8)
	}

	override fun mergeWith(event: PickupEvent): Boolean {
		if (!LootJournalClientApi.isSamePlayer(player, event.player)) return false
		if (event !is ItemPickupEvent) return false
		if (!ClientConfig.MERGE_MODE.get().canMerge(stack, event.stack)) return false
		this.count += event.count
		updateDisplayName()
		recountTotalCount(event.count)
		return true
	}

	override fun bindStyle(style: PickupStyle) {
		this.style = style
		updateDisplayName()
	}

	private fun updateDisplayName() {
		val name = Component.translatable("pickup.loot_journal.item", stack.hoverName).string
		val trimmedName = trimToWidth(Minecraft.getInstance().font, name, ClientConfig.MAX_NAME_WIDTH.get())
		this.displayName = Component.literal(trimmedName).withStyle(resolveNameStyle())
	}

	private fun resolveNameStyle(): Style {
		if (style.text.ignoreFormatting.get()) return Style.EMPTY
		val nameStyle = stack.displayName.style
		return if (stack.hasCustomName()) nameStyle.withItalic(true) else nameStyle
	}

	private fun recountTotalCount(baseCount: Int) {
		if (!supportsTotalCount) return
		this.total = baseCount
		val localPlayer = Minecraft.getInstance().player ?: return
		for (source in ItemStackSource.entries) {
			source.forEach(localPlayer) {
				total += ItemCounter.count(stack, it)
			}
		}
	}

	private fun trimToWidth(font: Font, text: String, maxWidth: Int): String {
		if (font.width(text) <= maxWidth) return text
		val ellipsisWidth = font.width(ELLIPSIS)
		if (ellipsisWidth > maxWidth) return ""
		return font.plainSubstrByWidth(text, maxWidth - ellipsisWidth) + ELLIPSIS
	}

	private companion object {

		const val ELLIPSIS = "..."
	}
}
