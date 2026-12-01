package dev.obscuria.loot_journal.client.renderer

import dev.obscuria.loot_journal.client.StackingMode
import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.event.ItemPickupEvent
import dev.obscuria.loot_journal.client.event.OverflowPickupEvent
import dev.obscuria.loot_journal.client.layout.LayoutResult
import dev.obscuria.loot_journal.client.registry.ThemeRegistry
import dev.obscuria.loot_journal.client.theme.BakedTheme
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import dev.obscuria.loot_journal.config.ClientConfig
import dev.obscuria.loot_journal.versioned.GuiRenderer
import net.minecraft.Util
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiGraphics
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.min

object PickupOverlay {

	private val slots = mutableMapOf<Int, PickupContainer>()
	private val activeContainers = mutableListOf<PickupContainer>()
	private val queuedPickups = mutableListOf<PickupEvent>()

	fun add(event: PickupEvent) {
		if (maybeMerge(event)) return
		addInternal(mapNextEvent(event))
	}

	fun render(graphics: GuiGraphics) {
		graphics.pose().pushPose()
		ClientConfig.SCREEN_ANCHOR.get().transform(graphics)

		updateLayout()

		activeContainers.removeAll {
			it.render(graphics).also { shouldRemove ->
				if (shouldRemove) slots.remove(it.index)
			}
		}

		graphics.pose().popPose()

		if (queuedPickups.isEmpty() || isAllSlotsOccupied()) return

		while (queuedPickups.isNotEmpty()) {
			val pickup = queuedPickups.first()
			val index = findFreeSlot()
			if (index <= -1) break
			val container = PickupContainer(pickup, index)
			addContainer(container)
			slots[index] = container
			queuedPickups.removeFirst()
		}
	}

	private fun updateLayout() {
		val mode = ClientConfig.STACKING_MODE.get()

		activeContainers.forEachIndexed { index, container ->
			val logicalIndex = if (mode == StackingMode.FIXED_SLOTS) container.index else index
			container.targetY = computeTargetY(logicalIndex)

			if (mode == StackingMode.FIXED_SLOTS) {
				container.currentY = container.targetY
			} else {
				val diff = container.targetY - container.currentY
				if (abs(diff) < 0.5f) {
					container.currentY = container.targetY
				} else {
					val speed = 10f
					container.currentY += diff * min(1f, (container.delta * speed).toFloat())
				}
			}
		}
	}

	private fun computeTargetY(index: Int): Float {
		val step = ThemeRegistry.activeTheme.elementHeight + ClientConfig.SEPARATION.get()
		return ClientConfig.GROWTH_DIRECTION.get().calculate(index, step).toFloat()
	}

	private fun mapNextEvent(event: PickupEvent): PickupEvent {
		if (event !is ItemPickupEvent) return event
		return if (shouldCombineNext()) OverflowPickupEvent(event) else event
	}

	private fun addInternal(event: PickupEvent) {
		if (maybeMerge(event)) return

		val index = findFreeSlot()
		if (index > -1) {
			val container = PickupContainer(event, index)
			addContainer(container)
			slots[index] = container
		} else if (shouldEnqueue(event)) {
			queuedPickups.add(event)
		}
	}

	private fun addContainer(container: PickupContainer) {
		if (ClientConfig.STACKING_MODE.get() == StackingMode.SMOOTH_FLOW) {
			activeContainers.add(0, container)
		} else {
			activeContainers.add(container)
		}
	}

	private fun maybeMerge(event: PickupEvent): Boolean {
		activeContainers.forEach { if (it.mergeWith(event)) return true }
		queuedPickups.forEach { if (it.mergeWith(event)) return true }
		return false
	}

	private fun shouldEnqueue(event: PickupEvent): Boolean {
		return event is OverflowPickupEvent || queuedPickups.size < ClientConfig.QUEUE_SIZE.get()
	}

	private fun shouldCombineNext(): Boolean {
		return isAllSlotsOccupied() && queuedPickups.size >= ClientConfig.QUEUE_SIZE.get() - 1
	}

	private fun findFreeSlot(): Int {
		for (i in 0 until ClientConfig.DISPLAY_CAPACITY.get()) {
			if (i !in slots) return i
		}
		return -1
	}

	private fun isAllSlotsOccupied(): Boolean {
		return activeContainers.size >= ClientConfig.DISPLAY_CAPACITY.get()
	}

	class PickupContainer(
		val event: PickupEvent,
		var index: Int
	) {

		val startTime: Long = Util.getMillis()
		val theme: BakedTheme = ThemeRegistry.activeTheme
		val style: PickupStyle = theme.findStyle(event)
		var layout: LayoutResult

		var currentY = 0f
		var targetY = 0f

		var delta = 0.0
			private set

		private var virtualStartTime = -1L
		private var lastTime = 0L
		private var pulseStart = -1L
		private var pulse = 0.0
		private var targetProgress = 0.0
		private var progress = 0.0

		init {
			event.bindStyle(style)
			layout = measureLayout()
		}

		fun render(graphics: GuiGraphics): Boolean {
			val currentTime = Util.getMillis()

			if (virtualStartTime < 0L) {
				virtualStartTime = currentTime
				lastTime = currentTime
			}

			delta = (currentTime - lastTime) / 1000.0
			lastTime = currentTime

			val time = currentTime - virtualStartTime

			updatePulse(currentTime)
			updateTargetProgress(time)
			updateProgress()

			if (!Minecraft.getInstance().options.hideGui) {
				graphics.pose().pushPose()
				graphics.pose().translate(0.0, currentY.toDouble(), 0.0)

				val actualPulse = ClientConfig.Cache.PULSE_EASE.apply(pulse.toFloat()) * ClientConfig.PULSE_STRENGTH.get().toFloat()
				val context = PickupContext(GuiRenderer(graphics), this, progress.toFloat(), actualPulse)
				PickupRenderUtil.render(context)

				graphics.pose().popPose()
			}

			return time > displayTime
		}

		fun mergeWith(other: PickupEvent): Boolean {
			if (!event.mergeWith(other)) return false

			layout = measureLayout()
			val now = Util.getMillis()

			if (virtualStartTime > 0L) {
				val fadeInMs = (ClientConfig.FADE_IN_TIME.get() * 1000.0).toLong()
				val elapsed = now - virtualStartTime
				if (elapsed > fadeInMs) {
					virtualStartTime = now - fadeInMs
				}
			}

			pulseStart = now
			return true
		}

		private fun updateTargetProgress(timeMs: Long) {
			val fadeIn = ClientConfig.FADE_IN_TIME.get()
			val fadeOut = ClientConfig.FADE_OUT_TIME.get()
			val lifetime = ClientConfig.DISPLAY_TIME.get()

			val time = timeMs / 1000.0

			val holdEnd = fadeIn + lifetime
			val fadeOutEnd = fadeIn + lifetime + fadeOut

			targetProgress = when {
				time < fadeIn -> {
					val t = time / fadeIn
					ClientConfig.FADE_IN_EASING.get().apply(t.toFloat()).toDouble()
				}

				time < holdEnd -> 1.0

				time < fadeOutEnd -> {
					val t = (time - holdEnd) / fadeOut
					1.0 - ClientConfig.FADE_OUT_EASING.get().apply(t.toFloat())
				}

				else -> 0.0
			}
		}

		private fun updateProgress() {
			val speed = 12.0
			progress += (targetProgress - progress) * (1.0 - exp(-speed * delta))
		}

		private fun updatePulse(currentTime: Long) {
			if (pulseStart < 0L) return

			val elapsed = (currentTime - pulseStart) / 1000.0
			val pulseTime = ClientConfig.PULSE_TIME.get()

			if (elapsed < pulseTime) {
				pulse = elapsed / pulseTime
			} else {
				pulse = 0.0
				pulseStart = -1L
			}
		}

		private val displayTime: Long
			get() {
				val fadeIn = ClientConfig.FADE_IN_TIME.get()
				val fadeOut = ClientConfig.FADE_OUT_TIME.get()
				val lifetime = ClientConfig.DISPLAY_TIME.get()
				return ((fadeIn + lifetime + fadeOut) * 1000.0).toLong()
			}

		private fun measureLayout(): LayoutResult {
			return ClientConfig.Cache.LAYOUT.measure(event, style, ClientConfig.SCREEN_ANCHOR.get().mirrored)
		}
	}
}
