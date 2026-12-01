package dev.obscuria.loot_journal.client.theme.variable

import com.mojang.serialization.MapCodec
import dev.obscuria.fragmentum.api.registry.BootstrapContext
import dev.obscuria.loot_journal.client.registry.LootJournalClientRegistries
import dev.obscuria.loot_journal.client.theme.BakedTheme
import dev.obscuria.loot_journal.versioned.CodecHelper.dispatch

interface Variable<T : Any> {

	val key: String
	val displayName: String
	val description: String
	val defaultValue: T

	fun resolve(theme: BakedTheme): T

	fun codec(): MapCodec<out Variable<*>>

	companion object {

		val CODEC = LootJournalClientRegistries.THEME_VARIABLE_TYPE.dispatch(Variable<*>::codec)

		fun defaultNameKey(key: String): String = "config.loot_journal.theme.$key"

		fun defaultDescriptionKey(key: String): String = "config.loot_journal.theme.$key.desc"

		internal fun bootstrap(context: BootstrapContext<MapCodec<out Variable<*>>>) {
			context.register("boolean", BooleanVariable::CODEC)
			context.register("color", ColorVariable::CODEC)
			context.register("int", IntVariable::CODEC)
			context.register("double", DoubleVariable::CODEC)
		}
	}
}
