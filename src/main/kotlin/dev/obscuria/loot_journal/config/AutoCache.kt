package dev.obscuria.loot_journal.config

import kotlin.reflect.KProperty

fun <T> autoCache(vararg sources: () -> Any?, compute: () -> T): AutoCache<T> {
	return AutoCache({ sources.map { it() } }, compute)
}

class AutoCache<T>(
	private val keyProvider: () -> Any?,
	private val compute: () -> T
) {
	private var lastHash = 0
	private var value: T? = null
	private var initialized = false

	@Suppress("UNCHECKED_CAST")
	fun get(): T {
		val hash = keyProvider().hashCode()
		if (!initialized || hash != lastHash) {
			value = compute()
			lastHash = hash
			initialized = true
		}
		return value as T
	}

	operator fun getValue(thisRef: Any?, property: KProperty<*>): T = get()
}
