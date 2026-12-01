package dev.obscuria.loot_journal.client.registry

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import dev.obscuria.fragmentum.api.registry.AssetRegistry
import dev.obscuria.fragmentum.api.registry.BootstrapContext
import dev.obscuria.fragmentum.api.registry.FragmentumRegistry
import dev.obscuria.loot_journal.LootJournal
import dev.obscuria.loot_journal.client.theme.Theme
import dev.obscuria.loot_journal.client.theme.condition.PickupCondition
import dev.obscuria.loot_journal.client.theme.style.banner.PickupBanner
import dev.obscuria.loot_journal.client.theme.style.effect.IconEffect
import dev.obscuria.loot_journal.client.theme.style.icon.PickupIcon
import dev.obscuria.loot_journal.client.theme.style.panel.PickupPanel
import dev.obscuria.loot_journal.client.theme.variable.Variable
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceKey

object LootJournalClientRegistries {

	internal val REGISTRAR = FragmentumRegistry.registrar(LootJournal.MOD_ID)

	val THEME_VARIABLE_TYPE = REGISTRAR.createRegistry(Keys.THEME_VARIABLE_TYPE)
	val PICKUP_CONDITION_TYPE = REGISTRAR.createRegistry(Keys.PICKUP_CONDITION_TYPE)
	val PICKUP_PANEL_TYPE = REGISTRAR.createRegistry(Keys.PICKUP_PANEL_TYPE)
	val PICKUP_BANNER_TYPE = REGISTRAR.createRegistry(Keys.PICKUP_BANNER_TYPE)
	val PICKUP_ICON_TYPE = REGISTRAR.createRegistry(Keys.PICKUP_ICON_TYPE)
	val ICON_EFFECT_TYPE = REGISTRAR.createRegistry(Keys.ICON_EFFECT_TYPE)

	object Keys {

		val THEME_VARIABLE_TYPE = key<MapCodec<out Variable<*>>>("theme_variable_type")
		val PICKUP_CONDITION_TYPE = key<MapCodec<out PickupCondition>>("pickup_condition_type")
		val PICKUP_PANEL_TYPE = key<MapCodec<out PickupPanel>>("pickup_panel_type")
		val PICKUP_BANNER_TYPE = key<MapCodec<out PickupBanner>>("pickup_banner_type")
		val PICKUP_ICON_TYPE = key<MapCodec<out PickupIcon>>("pickup_icon_type")
		val ICON_EFFECT_TYPE = key<MapCodec<out IconEffect>>("icon_effect_type")

		private fun <T> key(name: String): ResourceKey<Registry<T>> {
			return ResourceKey.createRegistryKey(LootJournal.id(name))
		}
	}

	object Assets {

		val THEME = create("pickups/theme", Theme.CODEC)

		private fun <T : Any> create(path: String, codec: Codec<T>): AssetRegistry<T> {
			return AssetRegistry.create(LootJournal.id(path), path, codec)
		}

		internal fun init() = Unit
	}

	internal fun init() {
		Variable.bootstrap(BootstrapContext.create(REGISTRAR, Keys.THEME_VARIABLE_TYPE, LootJournal::id))
		PickupCondition.bootstrap(BootstrapContext.create(REGISTRAR, Keys.PICKUP_CONDITION_TYPE, LootJournal::id))
		PickupPanel.bootstrap(BootstrapContext.create(REGISTRAR, Keys.PICKUP_PANEL_TYPE, LootJournal::id))
		PickupBanner.bootstrap(BootstrapContext.create(REGISTRAR, Keys.PICKUP_BANNER_TYPE, LootJournal::id))
		PickupIcon.bootstrap(BootstrapContext.create(REGISTRAR, Keys.PICKUP_ICON_TYPE, LootJournal::id))
		IconEffect.bootstrap(BootstrapContext.create(REGISTRAR, Keys.ICON_EFFECT_TYPE, LootJournal::id))
		Assets.init()
	}
}
