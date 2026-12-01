package dev.obscuria.loot_journal.versioned

import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.MapCodec
import dev.obscuria.loot_journal.LootJournal
import net.minecraft.core.Registry
import net.minecraft.resources.ResourceLocation
import org.jetbrains.annotations.ApiStatus

@ApiStatus.Internal
internal object CodecHelper {

	fun <T> Registry<MapCodec<out T>>.dispatch(codec: (T) -> MapCodec<out T>, key: String = "type"): Codec<T> {
		return this.lenientByNameCodec().dispatch(key, codec) { it/*?1.20.1{*//*.codec()*//*?}*/ }
	}

	private fun <T> Registry<MapCodec<out T>>.lenientByNameCodec(): Codec<MapCodec<out T>> {
		return ResourceLocation.CODEC.flatXmap({ lookupLenient(it) }, { keyOf(it) })
	}

	private fun <T> Registry<MapCodec<out T>>.lookupLenient(id: ResourceLocation): DataResult<MapCodec<out T>> {
		val codec = getOptional(id).orElse(null)
			?: id.takeIf { it.namespace == "minecraft" }
				?.let { getOptional(LootJournal.id(it.path)).orElse(null) }
		return if (codec != null) DataResult.success(codec)
		else DataResult.error { "Unknown type '$id'" }
	}

	private fun <T> Registry<MapCodec<out T>>.keyOf(type: MapCodec<out T>): DataResult<ResourceLocation> {
		val key = getKey(type)
		return if (key != null) DataResult.success(key)
		else DataResult.error { "Unregistered type" }
	}
}
