package dev.obscuria.loot_journal.client.gui

import dev.obscuria.fragmentum.api.common.color.ARGB
import dev.obscuria.fragmentum.api.common.easing.Easing
import dev.obscuria.fragmentum.api.config.Configurable
import dev.obscuria.fragmentum.api.config.dsl.CategoryScope
import dev.obscuria.fragmentum.api.config.dsl.ConfigKeys
import dev.obscuria.fragmentum.api.config.dsl.GroupEntry
import dev.obscuria.fragmentum.api.config.dsl.OptionEntry
import dev.obscuria.fragmentum.api.config.dsl.buildConfigScreen
import dev.obscuria.fragmentum.api.config.dsl.group
import dev.obscuria.fragmentum.api.config.dsl.widget.buttonOption
import dev.obscuria.fragmentum.api.config.dsl.widget.checkBoxOption
import dev.obscuria.fragmentum.api.config.dsl.widget.colorArgbOption
import dev.obscuria.fragmentum.api.config.dsl.widget.doubleSliderOption
import dev.obscuria.fragmentum.api.config.dsl.widget.dropdownStringListOption
import dev.obscuria.fragmentum.api.config.dsl.widget.dropdownStringOption
import dev.obscuria.fragmentum.api.config.dsl.widget.enumCycleOption
import dev.obscuria.fragmentum.api.config.dsl.widget.intSliderOption
import dev.obscuria.fragmentum.api.config.dsl.widget.label
import dev.obscuria.fragmentum.api.config.dsl.widget.stringFieldOption
import dev.obscuria.fragmentum.api.config.format.DoubleFormatter
import dev.obscuria.fragmentum.api.config.format.DoubleFormatters
import dev.obscuria.loot_journal.LootJournal
import dev.obscuria.loot_journal.client.registry.ThemeRegistry
import dev.obscuria.loot_journal.client.theme.BakedTheme
import dev.obscuria.loot_journal.client.theme.variable.BooleanVariable
import dev.obscuria.loot_journal.client.theme.variable.ColorVariable
import dev.obscuria.loot_journal.client.theme.variable.DoubleVariable
import dev.obscuria.loot_journal.client.theme.variable.IntVariable
import dev.obscuria.loot_journal.client.theme.variable.Variable
import dev.obscuria.loot_journal.config.ClientConfig
import net.minecraft.ChatFormatting
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.screens.Screen
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.chat.CommonComponents
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.Style

object ConfigScreen {

	fun create(parent: Screen) = buildConfigScreen(parent, LootJournal.MOD_ID) {
        title = Component.literal("${LootJournal.MOD_FRIENDLY_NAME} v${LootJournal.MOD_VERSION}")
        onSave = { saveAll() }

        category("general") {
            +checkBoxOption(ClientConfig.ENABLE_LOOT_JOURNAL)
            +checkBoxOption(ClientConfig.SHOW_ITEM_PICKUPS)
            +checkBoxOption(ClientConfig.SHOW_XP_PICKUPS)
            +checkBoxOption(ClientConfig.SHOW_OVERFLOW_PICKUPS)
            +checkBoxOption(ClientConfig.ABBREVIATE_NUMBERS)
            +checkBoxOption(ClientConfig.IGNORE_SERVER_PICKUPS)
            section("display")
            +enumCycleOption(ClientConfig.MERGE_MODE)
            +enumCycleOption(ClientConfig.STACKING_MODE)
            +intSliderOption(ClientConfig.MAX_NAME_WIDTH, 5, 0, 500, Formatters.PIXELS)
            +doubleSliderOption(ClientConfig.DISPLAY_TIME, 0.5, 1.0, 10.0, DoubleFormatters.SECONDS)
            +intSliderOption(ClientConfig.DISPLAY_CAPACITY, 1, 1, 64, Formatters.ENTRIES)
            +intSliderOption(ClientConfig.QUEUE_SIZE, 1, 0, 256, Formatters.ENTRIES)
        }

        category("themes") {
            +dropdownStringOption(ClientConfig.THEME, ThemeRegistry::listThemeIds)
            hint("theme_options")
            dynamicThemeOptions()
        }

        category("layout") {
            +enumCycleOption(ClientConfig.SCREEN_ANCHOR)
            +enumCycleOption(ClientConfig.GROWTH_DIRECTION)
            +intSliderOption(ClientConfig.ANCHOR_X_OFFSET, 1, -256, 256, Formatters.PIXELS)
            +intSliderOption(ClientConfig.ANCHOR_Y_OFFSET, 1, -256, 256, Formatters.PIXELS)
            +intSliderOption(ClientConfig.SEPARATION, 1, 0, 16, Formatters.PIXELS)
            +doubleSliderOption(ClientConfig.SCALE, 0.1, 0.1, 3.0, DoubleFormatters.PERCENTAGE)
            section("elements")
            hint("elements")
            +stringFieldOption(ClientConfig.ELEMENT_ORDER)
            +intSliderOption(ClientConfig.ELEMENT_PADDING_LEFT, 1, 0, 32, Formatters.PIXELS)
            +intSliderOption(ClientConfig.ELEMENT_PADDING_RIGHT, 1, 0, 32, Formatters.PIXELS)
            +intSliderOption(ClientConfig.ELEMENT_PADDING_TOP, 1, 0, 16, Formatters.PIXELS)
            +intSliderOption(ClientConfig.ELEMENT_PADDING_BOTTOM, 1, 0, 16, Formatters.PIXELS)
        }

        category("effects") {
            +doubleSliderOption(ClientConfig.FADE_IN_TIME, 0.1, 0.0, 5.0, DoubleFormatters.SECONDS)
            +doubleSliderOption(ClientConfig.FADE_OUT_TIME, 0.1, 0.0, 5.0, DoubleFormatters.SECONDS)
            +easingOption(ClientConfig.FADE_IN_EASING)
            +easingOption(ClientConfig.FADE_OUT_EASING)
            section("pulse")
            hint("pulse")
            +doubleSliderOption(ClientConfig.PULSE_STRENGTH, 0.1, 0.0, 10.0, DoubleFormatters.PERCENTAGE)
            +doubleSliderOption(ClientConfig.PULSE_TIME, 0.1, 0.0, 5.0, DoubleFormatters.SECONDS)
            +doubleSliderOption(ClientConfig.PULSE_PEAK, 0.05, 0.0, 1.0, DoubleFormatters.RAW)
            +easingOption(ClientConfig.PULSE_EASE_IN)
            +easingOption(ClientConfig.PULSE_EASE_OUT)
            section("special_effects")
            hint("special_effects")
            +checkBoxOption(ClientConfig.RAY_GLOW_ENABLED)
        }

        category("tracking") {
            hint("tracking")
            +checkBoxOption(ClientConfig.TRACK_ITEM_PICKUPS)
            +checkBoxOption(ClientConfig.TRACK_XP_PICKUPS)
            +checkBoxOption(ClientConfig.ENABLE_PLAYER_FILTERING)
            +dropdownPlayerListOption(ClientConfig.PLAYER_WHITELIST)
        }

        category("sounds") {
            +checkBoxOption(ClientConfig.ENABLE_CUSTOM_SOUND)
            +soundOption(ClientConfig.SOUND_ID)
            +doubleSliderOption(ClientConfig.SOUND_VOLUME, 0.05, 0.0, 2.0, DoubleFormatters.PERCENTAGE)
            +doubleSliderOption(ClientConfig.SOUND_PITCH, 0.05, 0.0, 2.0, DoubleFormatters.RAW)
            +doubleSliderOption(ClientConfig.SOUND_PITCH_VARIANCE, 0.05, 0.0, 2.0, DoubleFormatters.RAW)
        }

        category("filtering") {
            +checkBoxOption(ClientConfig.ENABLE_FILTERING)
            +checkBoxOption(ClientConfig.HIDE_YOUR_COMMON_ITEMS)
            +checkBoxOption(ClientConfig.HIDE_OTHER_COMMON_ITEMS)
            +enumCycleOption(ClientConfig.DEFAULT_FILTER_RULE)
            section("filters")
            +screenButton("item_id_filters", ::createItemIdFilterScreen)
            +screenButton("item_tag_filters", ::createItemTagFilterScreen)
            +screenButton("mod_id_filters", ::createModIdFilterScreen)
        }
    }

	private const val SECTION_FORMAT = "config.loot_journal.section_format"

	private fun CategoryScope.section(key: String) {
		val sectionName = Component.translatable("config.loot_journal.section.$key")
		label(Component.translatable(SECTION_FORMAT, sectionName))
	}

	private fun CategoryScope.hint(key: String) {
		val hintKey = ConfigKeys.label(LootJournal.MOD_ID, key)
		val hintStyle = Style.EMPTY.withItalic(true).withColor(ChatFormatting.GRAY)
		label(Component.translatable(hintKey).withStyle(hintStyle))
	}

	private fun CategoryScope.dynamicThemeOptions() {
		ThemeRegistry.stream().forEach { theme ->
			if (theme.variables.isEmpty()) return@forEach
			group(Component.literal(theme.displayName)) {
				collapsed = true
				description = Component.literal(theme.description).withStyle(ChatFormatting.GRAY)
				val options = theme.variables.map { ThemeVariableOptions.create(it.value, theme) }
				options.forEach { it?.let(::add) }
			}
		}
	}

	private fun easingOption(delegate: Configurable<Easing>): OptionEntry {
		return dropdownStringOption(object : Configurable<String> {
            override val name: String get() = delegate.name
            override val default: String get() = delegate.default.serializedName
            override fun get(): String = delegate.get().serializedName
            override fun set(value: String) = delegate.set(Easing.valueOf(value))
            override fun save() = delegate.save()
        }, Easing.entries.map { it.serializedName }::toList)
	}

	private fun soundOption(delegate: Configurable<String>): OptionEntry {
		return dropdownStringOption(delegate, values = {
            BuiltInRegistries.SOUND_EVENT.map { it.location.toString() }
        })
	}

	private fun dropdownPlayerListOption(delegate: Configurable<List<String>>): GroupEntry {
		return dropdownStringListOption(delegate) {
            allowAnyValue = true
            valuesProvider = {
                val connection = Minecraft.getInstance().connection
                connection?.onlinePlayers?.map { it.profile.name } ?: emptyList()
            }
        }
	}

	private fun screenButton(key: String, factory: (Screen) -> Screen) = buttonOption(key) {
        text = Component.translatable("config.${LootJournal.MOD_ID}.button.edit")
        action { Minecraft.getInstance().setScreen(factory.invoke(it)) }
    }

	private fun createItemIdFilterScreen(parent: Screen) = createFilterScreen(
		parent, "item_id_filters",
		ClientConfig.ITEM_ID_BLACKLIST,
		ClientConfig.ITEM_ID_WHITELIST
	) {
		fun suggestItems() = BuiltInRegistries.ITEM.keySet().map { it.toString() }.sorted()
		+dropdownStringListOption(ClientConfig.ITEM_ID_BLACKLIST, values = ::suggestItems)
		+dropdownStringListOption(ClientConfig.ITEM_ID_WHITELIST, values = ::suggestItems)
	}

	private fun createItemTagFilterScreen(parent: Screen) = createFilterScreen(
		parent, "item_tag_filters",
		ClientConfig.ITEM_TAG_BLACKLIST,
		ClientConfig.ITEM_TAG_WHITELIST
	) {
		fun suggestTags() = BuiltInRegistries.ITEM.tagNames.map { it.location().toString() }.sorted().toList()
		+dropdownStringListOption(ClientConfig.ITEM_TAG_BLACKLIST, values = ::suggestTags)
		+dropdownStringListOption(ClientConfig.ITEM_TAG_WHITELIST, values = ::suggestTags)
	}

	private fun createModIdFilterScreen(parent: Screen) = createFilterScreen(
		parent, "mod_id_filters",
		ClientConfig.MOD_ID_BLACKLIST,
		ClientConfig.MOD_ID_WHITELIST
	) {
		fun suggestMods() = BuiltInRegistries.ITEM.keySet().map { it.namespace }.distinct().sorted()
		+dropdownStringListOption(ClientConfig.MOD_ID_BLACKLIST, values = ::suggestMods)
		+dropdownStringListOption(ClientConfig.MOD_ID_WHITELIST, values = ::suggestMods)
	}

	private fun createFilterScreen(
        parent: Screen, key: String,
        blacklist: Configurable<*>,
        whitelist: Configurable<*>,
        block: CategoryScope.() -> Unit = {}
	) = buildConfigScreen(parent, LootJournal.MOD_ID) {
        title = Component.translatable(ConfigKeys.option(LootJournal.MOD_ID, key))
        onSave = { blacklist.save(); whitelist.save() }
        category(title ?: CommonComponents.EMPTY) { hint(key); block.invoke(this) }
    }

	private fun saveAll() {
		ClientConfig.VALUES.forEach { it.save() }
		ThemeRegistry.stream().forEach { it.saveOverrides() }
		ThemeRegistry.clearCache()
		ThemeRegistry.updateActiveTheme()
	}

	private object ThemeVariableOptions {

		fun create(
            variable: Variable<*>,
            theme: BakedTheme
		): OptionEntry? {
			return when (variable) {
				is BooleanVariable -> booleanOption(variable, theme)
				is ColorVariable -> colorOption(variable, theme)
				is IntVariable -> intOption(variable, theme)
				is DoubleVariable -> doubleOption(variable, theme)
				else -> null
			}
		}

		private fun booleanOption(
            variable: BooleanVariable,
            theme: BakedTheme
		): OptionEntry {
			return checkBoxOption(object : Configurable<Boolean> {
                override val name get() = variable.key
                override val default get() = variable.defaultValue
                override fun get() = variable.resolve(theme)
                override fun set(value: Boolean) = theme.overrides.setBoolean(variable.key, value)
                override fun save() = Unit
            }) {
                name = Component.translatable(variable.displayName)
                description = Component.translatable(variable.description)
            }
		}

		private fun colorOption(
            variable: ColorVariable,
            theme: BakedTheme
		): OptionEntry {
			return colorArgbOption(object : Configurable<ARGB> {
                override val name get() = variable.key
                override val default get() = variable.defaultValue
                override fun get() = variable.resolve(theme)
                override fun set(value: ARGB) = theme.overrides.setString(variable.key, value.hex())
                override fun save() = Unit
            }) {
                name = Component.translatable(variable.displayName)
                description = Component.translatable(variable.description)
            }
		}

		private fun intOption(
            variable: IntVariable,
            theme: BakedTheme
		): OptionEntry {
			return intSliderOption(object : Configurable<Int> {
                override val name get() = variable.key
                override val default get() = variable.defaultValue
                override fun get() = variable.resolve(theme)
                override fun set(value: Int) = theme.overrides.setInt(variable.key, value)
                override fun save() = Unit
            }, variable.step, variable.min, variable.max, DoubleFormatters.RAW) {
                name = Component.translatable(variable.displayName)
                description = Component.translatable(variable.description)
            }
		}

		private fun doubleOption(
            variable: DoubleVariable,
            theme: BakedTheme
		): OptionEntry {
			return doubleSliderOption(object : Configurable<Double> {
                override val name get() = variable.key
                override val default get() = variable.defaultValue
                override fun get() = variable.resolve(theme)
                override fun set(value: Double) = theme.overrides.setDouble(variable.key, value)
                override fun save() = Unit
            }, variable.step, variable.min, variable.max, DoubleFormatters.RAW) {
                name = Component.translatable(variable.displayName)
                description = Component.translatable(variable.description)
            }
		}
	}

	private object Formatters {
		val PIXELS =
            DoubleFormatter { Component.translatable("config.${LootJournal.MOD_ID}.format.pixels", it.toInt()) }
		val ENTRIES =
            DoubleFormatter { Component.translatable("config.${LootJournal.MOD_ID}.format.entries", it.toInt()) }
	}
}
