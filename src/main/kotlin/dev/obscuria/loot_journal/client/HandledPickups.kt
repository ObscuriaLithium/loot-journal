package dev.obscuria.loot_journal.client

import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap
import net.minecraft.client.Minecraft
import net.minecraft.client.multiplayer.ClientLevel
import java.lang.ref.WeakReference

object HandledPickups {

	const val TIMEOUT_TICKS: Long = 80L

	private const val NONE: Long = Long.MIN_VALUE

	private val deadlines = Int2LongOpenHashMap().apply { defaultReturnValue(NONE) }
	private var level: WeakReference<ClientLevel>? = null

	fun mark(entityId: Int) {
		if (entityId < 0) return
		val now = sync() ?: return
		purge(now)
		deadlines.put(entityId, now + TIMEOUT_TICKS)
	}

	fun consume(entityId: Int): Boolean {
		if (entityId < 0) return false
		val now = sync() ?: return false
		val deadline = deadlines.remove(entityId)
		return deadline != NONE && deadline >= now
	}

	fun clear() {
		deadlines.clear()
		level = null
	}

	private fun sync(): Long? {
		val current = Minecraft.getInstance().level
		if (current == null) {
			clear()
			return null
		}
		if (level?.get() !== current) {
			deadlines.clear()
			level = WeakReference(current)
		}
		return current.gameTime
	}

	private fun purge(now: Long) {
		val iterator = deadlines.values.iterator()
		while (iterator.hasNext()) {
			if (iterator.next() < now) iterator.remove()
		}
	}
}
