package dev.obscuria.loot_journal.config

import com.google.gson.*
import dev.obscuria.fragmentum.Fragmentum
import dev.obscuria.loot_journal.LootJournal
import net.minecraft.resources.ResourceLocation
import java.nio.file.Files
import java.nio.file.Path

class ThemeOverrides {

	private val overrides = mutableMapOf<String, JsonElement>()

	fun getInt(key: String): Int? = getSafely(key) { it.asInt }
	fun getDouble(key: String): Double? = getSafely(key) { it.asDouble }
	fun getBoolean(key: String): Boolean? = getSafely(key) { it.asBoolean }
	fun getString(key: String): String? = getSafely(key) { it.asString }

	fun setInt(key: String, value: Int) {
		overrides[key] = JsonPrimitive(value)
	}

	fun setDouble(key: String, value: Double) {
		overrides[key] = JsonPrimitive(value)
	}

	fun setBoolean(key: String, value: Boolean) {
		overrides[key] = JsonPrimitive(value)
	}

	fun setString(key: String, value: String) {
		overrides[key] = JsonPrimitive(value)
	}

	fun load(id: ResourceLocation) {
		overrides.clear()
		val configPath = getConfigPath(id)
		if (!Files.exists(configPath)) return
		try {
			Files.newBufferedReader(configPath).use { reader ->
				val root = JsonParser.parseReader(reader)
				if (!root.isJsonObject) return
				root.asJsonObject.entrySet().forEach {
					overrides[it.key] = it.value
				}
			}
		} catch (exception: Exception) {
			LootJournal.LOGGER.error("Failed to load theme overrides: {}", configPath, exception)
		}
	}

	fun save(id: ResourceLocation) {
		val configPath = getConfigPath(id)
		try {
			Files.createDirectories(configPath.parent)
			val rootObject = JsonObject()
			overrides.forEach(rootObject::add)
			Files.newBufferedWriter(configPath).use {
				GSON.toJson(rootObject, it)
			}
		} catch (exception: Exception) {
			LootJournal.LOGGER.error("Failed to save theme overrides: {}", configPath, exception)
		}
	}

	private inline fun <T : Any> getSafely(key: String, mapper: (JsonElement) -> T): T? {
		return try {
			return overrides[key]?.let(mapper)
		} catch (_: Exception) {
			null
		}
	}

	private fun getConfigPath(id: ResourceLocation): Path {
		return themesDir().resolve("${id.namespace}-${id.path}.json")
	}

	private fun themesDir(): Path {
		return Fragmentum.PLATFORM.configDir()
			.resolve("obscuria")
			.resolve("loot_journal-themes")
	}

	companion object {

		private val GSON: Gson = GsonBuilder().setPrettyPrinting().create()
	}
}
