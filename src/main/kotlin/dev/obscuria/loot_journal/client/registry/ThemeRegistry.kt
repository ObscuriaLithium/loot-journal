package dev.obscuria.loot_journal.client.registry

import dev.obscuria.fragmentum.api.registry.AssetRegistry
import dev.obscuria.loot_journal.LootJournal
import dev.obscuria.loot_journal.client.theme.BakedTheme
import dev.obscuria.loot_journal.client.theme.Theme
import dev.obscuria.loot_journal.config.ClientConfig
import net.minecraft.resources.ResourceLocation

object ThemeRegistry {

	private val themes = mutableMapOf<ResourceLocation, BakedTheme>()
	private val builtInOrder = listOf(
		LootJournal.id("classic"),
		LootJournal.id("minimal"),
		LootJournal.id("tooltip"),
		LootJournal.id("contrast"),
		LootJournal.id("java"),
		LootJournal.id("bedrock"),
		LootJournal.id("dungeons")
	)

	var activeTheme = BakedTheme.DEFAULT
		private set

	internal fun init() {
		AssetRegistry.ON_RELOAD_END.register {
			clear()
			LootJournalClientRegistries.Assets.THEME.entries.forEach(ThemeRegistry::add)
			updateActiveTheme()
		}
	}

	fun stream(): Sequence<BakedTheme> {
		return builtInOrder.asSequence()
			.mapNotNull(themes::get) +
			themes.entries.asSequence()
				.filter { it.key !in builtInOrder }
				.sortedBy { it.key }
				.map { it.value }
	}

	fun add(entry: Map.Entry<ResourceLocation, Theme>) {
		add(entry.key, entry.value)
	}

	fun add(id: ResourceLocation, theme: Theme) {
		add(id, theme.bake(id))
	}

	fun add(id: ResourceLocation, theme: BakedTheme) {
		themes[id] = theme
	}

	fun getId(theme: BakedTheme): ResourceLocation {
		return theme.id
	}

	fun isBuiltin(theme: BakedTheme): Boolean {
		return theme.id in builtInOrder
	}

	fun updateActiveTheme() {
		val selected = ClientConfig.THEME.get()
		activeTheme = themes.entries.firstOrNull {
			it.key.toString() == selected
		}?.value ?: BakedTheme.DEFAULT
	}

	fun clearCache() {
		themes.values.forEach(BakedTheme::clearCache)
	}

	fun clear() {
		themes.clear()
	}

	fun listThemeIds(): List<String> {
		return stream().map { it.id.toString() }.toList()
	}
}
