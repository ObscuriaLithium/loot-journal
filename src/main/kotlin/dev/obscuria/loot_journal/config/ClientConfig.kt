package dev.obscuria.loot_journal.config

import dev.obscuria.fragmentum.api.common.easing.Easing
import dev.obscuria.fragmentum.api.config.ConfigBuilder
import dev.obscuria.fragmentum.api.config.Configurable
import dev.obscuria.loot_journal.LootJournal
import dev.obscuria.loot_journal.client.*
import dev.obscuria.loot_journal.client.layout.LayoutParser
import dev.obscuria.loot_journal.client.layout.PickupLayout
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceLocation
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.tags.TagKey

object ClientConfig {

	val ENABLE_LOOT_JOURNAL: Configurable<Boolean>
	val SHOW_ITEM_PICKUPS: Configurable<Boolean>
	val SHOW_XP_PICKUPS: Configurable<Boolean>
	val SHOW_OVERFLOW_PICKUPS: Configurable<Boolean>
	val ABBREVIATE_NUMBERS: Configurable<Boolean>
	val IGNORE_SERVER_PICKUPS: Configurable<Boolean>
	val MERGE_MODE: Configurable<MergeMode>
	val STACKING_MODE: Configurable<StackingMode>
	val MAX_NAME_WIDTH: Configurable<Int>
	val DISPLAY_TIME: Configurable<Double>
	val DISPLAY_CAPACITY: Configurable<Int>
	val QUEUE_SIZE: Configurable<Int>

	val THEME: Configurable<String>

	val SCREEN_ANCHOR: Configurable<ScreenAnchor>
	val GROWTH_DIRECTION: Configurable<GrowthDirection>
	val ANCHOR_X_OFFSET: Configurable<Int>
	val ANCHOR_Y_OFFSET: Configurable<Int>
	val SEPARATION: Configurable<Int>
	val SCALE: Configurable<Double>
	val ELEMENT_ORDER: Configurable<String>
	val ELEMENT_PADDING_LEFT: Configurable<Int>
	val ELEMENT_PADDING_RIGHT: Configurable<Int>
	val ELEMENT_PADDING_TOP: Configurable<Int>
	val ELEMENT_PADDING_BOTTOM: Configurable<Int>

	val FADE_IN_TIME: Configurable<Double>
	val FADE_OUT_TIME: Configurable<Double>
	val FADE_IN_EASING: Configurable<Easing>
	val FADE_OUT_EASING: Configurable<Easing>
	val PULSE_STRENGTH: Configurable<Double>
	val PULSE_TIME: Configurable<Double>
	val PULSE_PEAK: Configurable<Double>
	val PULSE_EASE_IN: Configurable<Easing>
	val PULSE_EASE_OUT: Configurable<Easing>
	val RAY_GLOW_ENABLED: Configurable<Boolean>

	val TRACK_ITEM_PICKUPS: Configurable<Boolean>
	val TRACK_XP_PICKUPS: Configurable<Boolean>
	val ENABLE_PLAYER_FILTERING: Configurable<Boolean>
	val PLAYER_WHITELIST: Configurable<List<String>>

	val ENABLE_CUSTOM_SOUND: Configurable<Boolean>
	val SOUND_ID: Configurable<String>
	val SOUND_VOLUME: Configurable<Double>
	val SOUND_PITCH: Configurable<Double>
	val SOUND_PITCH_VARIANCE: Configurable<Double>

	val ENABLE_FILTERING: Configurable<Boolean>
	val HIDE_YOUR_COMMON_ITEMS: Configurable<Boolean>
	val HIDE_OTHER_COMMON_ITEMS: Configurable<Boolean>
	val DEFAULT_FILTER_RULE: Configurable<DefaultFilterRule>
	val ITEM_ID_BLACKLIST: Configurable<List<String>>
	val ITEM_ID_WHITELIST: Configurable<List<String>>
	val ITEM_TAG_BLACKLIST: Configurable<List<String>>
	val ITEM_TAG_WHITELIST: Configurable<List<String>>
	val MOD_ID_BLACKLIST: Configurable<List<String>>
	val MOD_ID_WHITELIST: Configurable<List<String>>

	internal val VALUES: Set<Configurable<*>>

	init {
		val builder = ConfigBuilder.create("obscuria/loot_journal-client.toml")

		builder.comment(
			"===========[ Loot Journal Client Config ]===========",
			" Please prefer editing the config through the in-game ",
			" configuration screen (available via the mods list),",
			" as it includes many hints and features.",
			" ",
			"-------------------[ Community ]--------------------",
			"            Need help or have questions?",
			"      Join our Discord: https://dsc.gg/obscuria",
			"====================================================",
			""
		)

		builder.pushCategory("general")
		ENABLE_LOOT_JOURNAL = builder.defineBool("enable_loot_journal", true)
		SHOW_ITEM_PICKUPS = builder.defineBool("show_item_pickups", true)
		SHOW_XP_PICKUPS = builder.defineBool("show_xp_pickups", true)
		SHOW_OVERFLOW_PICKUPS = builder.defineBool("show_overflow_pickups", true)
		ABBREVIATE_NUMBERS = builder.defineBool("abbreviate_numbers", true)
		IGNORE_SERVER_PICKUPS = builder.defineBool("ignore_server_pickups", false)
		MERGE_MODE = builder.defineEnum("merge_mode", MergeMode.TYPE_NAMED)
		STACKING_MODE = builder.defineEnum("stacking_mode", StackingMode.SMOOTH_FLOW)
		MAX_NAME_WIDTH = builder.defineInt("max_name_width", 100, 0, 500)
		DISPLAY_TIME = builder.defineDouble("display_time", 4.0, 1.0, 60.0)
		DISPLAY_CAPACITY = builder.defineInt("display_capacity", 9, 1, 64)
		QUEUE_SIZE = builder.defineInt("queue_size", 9, 0, 256)
		builder.popCategory()

		builder.pushCategory("themes")
		THEME = builder.defineString("active_theme", "loot_journal:classic")
		builder.popCategory()

		builder.pushCategory("layout")
		SCREEN_ANCHOR = builder.defineEnum("screen_anchor", ScreenAnchor.BOTTOM_RIGHT)
		GROWTH_DIRECTION = builder.defineEnum("growth_direction", GrowthDirection.NATURAL)
		ANCHOR_X_OFFSET = builder.defineInt("anchor_x_offset", 0, -256, 256)
		ANCHOR_Y_OFFSET = builder.defineInt("anchor_y_offset", 32, -256, 256)
		SEPARATION = builder.defineInt("separation", 2, 0, 16)
		SCALE = builder.defineDouble("scale", 1.0, 0.1, 3.0)
		ELEMENT_ORDER = builder.defineString("element_order", "COUNT 4px NAME 4px ICON 4px TOTAL")
		ELEMENT_PADDING_LEFT = builder.defineInt("element_padding_left", 0, 0, 32)
		ELEMENT_PADDING_RIGHT = builder.defineInt("element_padding_right", 0, 0, 32)
		ELEMENT_PADDING_TOP = builder.defineInt("element_padding_top", 0, 0, 16)
		ELEMENT_PADDING_BOTTOM = builder.defineInt("element_padding_bottom", 0, 0, 16)
		builder.popCategory()

		builder.pushCategory("effects")
		FADE_IN_TIME = builder.defineDouble("fade_in_time", 0.8, 0.0, 5.0)
		FADE_OUT_TIME = builder.defineDouble("fade_out_time", 1.0, 0.0, 5.0)
		FADE_IN_EASING = builder.defineEnum("fade_in_easing", Easing.EASE_OUT_BACK)
		FADE_OUT_EASING = builder.defineEnum("fade_out_easing", Easing.EASE_IN_CUBIC)
		PULSE_STRENGTH = builder.defineDouble("pulse_strength", 1.0, 0.0, 10.0)
		PULSE_TIME = builder.defineDouble("pulse_time", 0.5, 0.0, 5.0)
		PULSE_PEAK = builder.defineDouble("pulse_peak", 0.1, 0.0, 1.0)
		PULSE_EASE_IN = builder.defineEnum("pulse_ease_in", Easing.EASE_OUT_CUBIC)
		PULSE_EASE_OUT = builder.defineEnum("pulse_ease_out", Easing.EASE_OUT_ELASTIC)
		RAY_GLOW_ENABLED = builder.defineBool("enable_ray_glow", true)
		builder.popCategory()

		builder.pushCategory("tracking")
		TRACK_ITEM_PICKUPS = builder.defineBool("track_item_pickups", false)
		TRACK_XP_PICKUPS = builder.defineBool("track_xp_pickups", false)
		ENABLE_PLAYER_FILTERING = builder.defineBool("enable_player_filtering", false)
		PLAYER_WHITELIST = builder.defineList("player_whitelist", emptyList())
		builder.popCategory()

		builder.pushCategory("sounds")
		ENABLE_CUSTOM_SOUND = builder.defineBool("enable_custom_sound", false)
		SOUND_ID = builder.defineString("sound_id", "minecraft:entity.item.pickup")
		SOUND_VOLUME = builder.defineDouble("sound_volume", 0.2, 0.0, 2.0)
		SOUND_PITCH = builder.defineDouble("sound_pitch", 2.0, 0.0, 2.0)
		SOUND_PITCH_VARIANCE = builder.defineDouble("sound_pitch_variance", 0.7, 0.0, 2.0)
		builder.popCategory()

		builder.pushCategory("filtering")
		ENABLE_FILTERING = builder.defineBool("enable_filtering", false)
		HIDE_YOUR_COMMON_ITEMS = builder.defineBool("hide_your_common_items", false)
		HIDE_OTHER_COMMON_ITEMS = builder.defineBool("hide_other_common_items", false)
		DEFAULT_FILTER_RULE = builder.defineEnum("default_filter_rule", DefaultFilterRule.ALLOW_ALL)
		ITEM_ID_BLACKLIST = builder.defineList("item_id_blacklist", emptyList())
		ITEM_ID_WHITELIST = builder.defineList("item_id_whitelist", emptyList())
		ITEM_TAG_BLACKLIST = builder.defineList("item_tag_blacklist", emptyList())
		ITEM_TAG_WHITELIST = builder.defineList("item_tag_whitelist", emptyList())
		MOD_ID_BLACKLIST = builder.defineList("mod_id_blacklist", emptyList())
		MOD_ID_WHITELIST = builder.defineList("mod_id_whitelist", emptyList())
		builder.popCategory()

		VALUES = builder.buildClient(LootJournal.MOD_ID)
	}

	internal fun init() = Unit

	object Cache {

		val PULSE_EASE by autoCache(PULSE_EASE_IN::get, PULSE_EASE_OUT::get, PULSE_PEAK::get) {
			PULSE_EASE_IN.get().mergeOut(PULSE_EASE_OUT.get(), PULSE_PEAK.get().toFloat())
		}

		val LAYOUT by autoCache(ELEMENT_ORDER::get) {
			runCatching { LayoutParser.parse(ELEMENT_ORDER.get()) }.getOrElse {
				LootJournal.LOGGER.error("Failed to parse element order: {}", it.message)
				PickupLayout.DEFAULT
			}
		}

		val PICKUP_SOUND by autoCache(SOUND_ID::get) {
			ResourceLocation.tryParse(SOUND_ID.get())?.let {
				SoundEvent.createVariableRangeEvent(it)
			} ?: SoundEvents.ITEM_PICKUP
		}

		val ITEM_BLACKLIST by autoCache(ITEM_ID_BLACKLIST::get) {
			ITEM_ID_BLACKLIST.get()
				.mapNotNull(ResourceLocation::tryParse)
				.map { BuiltInRegistries.ITEM.get(it) }
		}

		val ITEM_WHITELIST by autoCache(ITEM_ID_WHITELIST::get) {
			ITEM_ID_WHITELIST.get()
				.mapNotNull(ResourceLocation::tryParse)
				.map { BuiltInRegistries.ITEM.get(it) }
		}

		val TAG_BLACKLIST by autoCache(ITEM_TAG_BLACKLIST::get) {
			ITEM_TAG_BLACKLIST.get()
				.mapNotNull(ResourceLocation::tryParse)
				.map { TagKey.create(Registries.ITEM, it) }
		}

		val TAG_WHITELIST by autoCache(ITEM_TAG_WHITELIST::get) {
			ITEM_TAG_WHITELIST.get()
				.mapNotNull(ResourceLocation::tryParse)
				.map { TagKey.create(Registries.ITEM, it) }
		}
	}
}
