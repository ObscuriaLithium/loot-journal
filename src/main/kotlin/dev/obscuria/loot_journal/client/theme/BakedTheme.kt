package dev.obscuria.loot_journal.client.theme

import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.color.argbOf
import dev.obscuria.loot_journal.LootJournal
import dev.obscuria.loot_journal.client.event.PickupEvent
import dev.obscuria.loot_journal.client.renderer.PickupRenderUtil
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import dev.obscuria.loot_journal.client.theme.style.vars.VarType
import dev.obscuria.loot_journal.config.ClientConfig
import dev.obscuria.loot_journal.config.ThemeOverrides
import net.minecraft.resources.ResourceLocation

class BakedTheme(
	val id: ResourceLocation,
	val theme: Theme
) {

	private val cache = mutableMapOf<String, Any>()
	private val warned = mutableSetOf<String>()

	val variables = theme.variables.associateBy { it.key }
	val overrides = ThemeOverrides()

	init {
		loadOverrides()
	}

	val displayName: String
		get() = theme.displayName
	val description: String
		get() = theme.description

	val screenMargin: Int
		get() = theme.layout.screenMargin.get(this) + ClientConfig.ANCHOR_X_OFFSET.get()
	val elementPaddingLeft: Int
		get() = theme.layout.paddingLeft.get(this) + ClientConfig.ELEMENT_PADDING_LEFT.get()
	val elementPaddingRight: Int
		get() = theme.layout.paddingRight.get(this) + ClientConfig.ELEMENT_PADDING_RIGHT.get()
	val elementPaddingTop: Int
		get() = theme.layout.paddingTop.get(this) + ClientConfig.ELEMENT_PADDING_TOP.get()
	val elementPaddingBottom: Int
		get() = theme.layout.paddingBottom.get(this) + ClientConfig.ELEMENT_PADDING_BOTTOM.get()
	val elementHeight: Int
		get() = PickupRenderUtil.PICKUP_HEIGHT + elementPaddingTop + elementPaddingBottom

	fun findStyle(event: PickupEvent): PickupStyle {
		return theme.rules.firstOrNull { it.matches(event) }?.style ?: theme.base
	}

	fun <V> value(
		type: VarType<V>,
		key: String,
		fallback: V? = null,
		silent: Boolean = false
	): V {
		val raw = cache[key] ?: resolveRaw(key, silent)?.also { cache[key] = it }
		type.cast(raw)?.let { return it }

		if (raw != null) {
			warnOnce("type:$key", "Theme variable '$key' of theme '$displayName' cannot be used as ${type.name}")
		}

		return fallback ?: type.defaultValue
	}

	fun loadOverrides() {
		overrides.load(id)
	}

	fun saveOverrides() {
		overrides.save(id)
	}

	fun clearCache() {
		cache.clear()
	}

	private fun resolveRaw(key: String, silent: Boolean): Any? {
		val variable = variables[key]
		if (variable == null) {
			if (!silent) warnOnce("missing:$key", "Theme '$displayName' does not declare variable '$key'")
			return null
		}
		return try {
			variable.resolve(this)
		} catch (exception: Exception) {
			warnOnce("error:$key", "Failed to resolve theme variable '$key' of theme '$displayName': $exception")
			null
		}
	}

	private fun warnOnce(id: String, message: String) {
		if (warned.add(id)) LootJournal.LOGGER.warn(message)
	}

	companion object {

		val WHITE: ARGB = argbOf("#ffffffff")
		val DEFAULT = BakedTheme(LootJournal.id("fallback"), Theme.DEFAULT)
	}
}
