package dev.obscuria.loot_journal.client

import com.mojang.blaze3d.platform.Window
import dev.obscuria.loot_journal.client.registry.ThemeRegistry
import dev.obscuria.loot_journal.config.ClientConfig
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics

enum class ScreenAnchor(
	val direction: GrowthDirection,
	val xFunc: (Window, Int) -> Int,
	val yFunc: (Window, Int) -> Int,
	val mirrored: Boolean,
	val bottom: Boolean
) {
	TOP_LEFT(
		GrowthDirection.DOWN,
		{ _, offset -> offset },
		{ _, offset -> offset },
		true, false
	),
	TOP_RIGHT(
		GrowthDirection.DOWN,
		{ window, offset -> window.guiScaledWidth - offset },
		{ _, offset -> offset },
		false, false
	),
	BOTTOM_LEFT(
		GrowthDirection.UP,
		{ _, offset -> offset },
		{ window, offset -> window.guiScaledHeight - offset - elementHeight },
		true, true
	),
	BOTTOM_RIGHT(
		GrowthDirection.UP,
		{ window: Window, offset: Int -> window.guiScaledWidth - offset },
		{ window: Window, offset: Int -> window.guiScaledHeight - offset - elementHeight },
		false, true
	);

	fun transform(graphics: GuiGraphics) {
		val window = Minecraft.getInstance().window
		graphics.pose().translate(computeX(window).toFloat(), computeY(window).toFloat(), 0f)
		val scale = ClientConfig.SCALE.get().toFloat()
		graphics.pose().scale(scale, scale, scale)
	}

	fun computeX(window: Window): Int {
		return xFunc.invoke(window, ThemeRegistry.activeTheme.screenMargin)
	}

	fun computeY(window: Window): Int {
		return yFunc.invoke(window, ClientConfig.ANCHOR_Y_OFFSET.get())
	}

	companion object {

		private val elementHeight: Int
			get() = ThemeRegistry.activeTheme.elementHeight
	}
}
