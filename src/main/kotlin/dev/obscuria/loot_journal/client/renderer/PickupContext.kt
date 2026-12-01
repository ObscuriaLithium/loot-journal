package dev.obscuria.loot_journal.client.renderer

import com.mojang.blaze3d.systems.RenderSystem
import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.color.argbOf
import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.layout.LayoutResult
import dev.obscuria.loot_journal.client.layout.PickupLayout
import dev.obscuria.loot_journal.client.theme.BakedTheme
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import dev.obscuria.loot_journal.config.ClientConfig
import net.minecraft.Util
import java.util.*
import kotlin.math.pow

class PickupContext internal constructor(
	val renderer: PickupRenderer,
	val container: PickupOverlay.PickupContainer,
	val progress: Float,
	val pulse: Float
) {

	private val colorStack = ArrayDeque<ARGB>()
	private var modulate: ARGB = WHITE

	val event: PickupEvent
		get() = container.event
	val theme: BakedTheme
		get() = container.theme
	val style: PickupStyle
		get() = container.style
	val layout: LayoutResult
		get() = container.layout

	val isMirrored: Boolean
		get() = ClientConfig.SCREEN_ANCHOR.get().mirrored

	val width: Int
		get() = layout.width + theme.elementPaddingLeft + theme.elementPaddingRight
	val height: Int
		get() = layout.height + theme.elementPaddingTop + theme.elementPaddingBottom

	val paddingLeft: Int
		get() = theme.elementPaddingLeft
	val paddingRight: Int
		get() = theme.elementPaddingRight
	val paddingTop: Int
		get() = theme.elementPaddingTop
	val paddingBottom: Int
		get() = theme.elementPaddingBottom
	val paddingEdge: Int
		get() = if (isMirrored) paddingRight else paddingLeft

	val originOffset: Double
		get() {
			val offset = -220.0 + 220.0 * (1.0 - (progress - 1.0).pow(2))
			return (if (isMirrored) offset else -offset) - (if (isMirrored) 0 else width)
		}

	val timeInSeconds: Float
		get() = (Util.getMillis() - container.startTime) * 0.001f

	fun measureLayout(layout: PickupLayout): LayoutResult {
		return layout.measure(event, style, isMirrored)
	}

	fun pushModulate(a: Float) {
		pushModulate(a, 1f, 1f, 1f)
	}

	fun pushModulate(r: Float, g: Float, b: Float) {
		pushModulate(1f, r, g, b)
	}

	fun pushModulate(a: Float, r: Float, g: Float, b: Float) {
		pushModulate(argbOf(a, r, g, b))
	}

	fun pushModulate(modulate: ARGB) {
		colorStack.push(this.modulate)
		this.modulate = argbOf(
			this.modulate.alpha * modulate.alpha,
			this.modulate.red * modulate.red,
			this.modulate.green * modulate.green,
			this.modulate.blue * modulate.blue
		)
		applyModulate()
	}

	fun popModulate() {
		check(colorStack.isNotEmpty()) { "Color stack underflow" }
		modulate = colorStack.pop()
		applyModulate()
	}

	private fun applyModulate() {
		RenderSystem.setShaderColor(modulate.red, modulate.green, modulate.blue, modulate.alpha)
	}

	companion object {

		private val WHITE: ARGB = argbOf(1f, 1f, 1f, 1f)
	}
}
