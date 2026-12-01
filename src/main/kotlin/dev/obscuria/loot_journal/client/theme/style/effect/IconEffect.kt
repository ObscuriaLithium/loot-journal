package dev.obscuria.loot_journal.client.theme.style.effect

import com.mojang.datafixers.util.Either
import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.MapCodec
import dev.obscuria.fragmentum.api.registry.BootstrapContext
import dev.obscuria.loot_journal.client.registry.LootJournalClientRegistries
import dev.obscuria.loot_journal.client.renderer.PickupContext
import dev.obscuria.loot_journal.versioned.CodecHelper.dispatch
import kotlin.text.substringAfter

interface IconEffect {

	fun render(context: PickupContext)

	fun codec(): MapCodec<out IconEffect>

	companion object {

		private val PRESETS = mapOf(
			"none" to NoneEffect,
			"epic_glow" to RayGlowEffect.EPIC,
			"xp_glow" to RayGlowEffect.XP
		)

		private val OBJECT_CODEC = LootJournalClientRegistries.ICON_EFFECT_TYPE.dispatch(IconEffect::codec)
		private val PRESET_CODEC: Codec<IconEffect> = Codec.STRING.flatXmap(::parsePreset) {
			DataResult.error { "Effect presets cannot be encoded" }
		}

		val CODEC: Codec<IconEffect> = Codec.either(PRESET_CODEC, OBJECT_CODEC).xmap(
			{ either -> either.map({ it }, { it }) },
			{ Either.right(it) }
		)

		internal fun bootstrap(context: BootstrapContext<MapCodec<out IconEffect>>) {
			context.register("none", NoneEffect::CODEC)
			context.register("ray_glow", RayGlowEffect::CODEC)
		}

		private fun parsePreset(input: String): DataResult<IconEffect> {
			val preset = PRESETS[input.substringAfter(':')]
			return if (preset != null) {
				DataResult.success(preset)
			} else {
				DataResult.error { "Unknown effect preset '$input'" }
			}
		}
	}
}
