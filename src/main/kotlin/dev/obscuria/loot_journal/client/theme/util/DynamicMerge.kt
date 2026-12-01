package dev.obscuria.loot_journal.client.theme.util

import com.mojang.datafixers.util.Pair
import com.mojang.serialization.DynamicOps

object DynamicMerge {

	fun <T> deepMerge(ops: DynamicOps<T>, base: T, patch: T): T {
		val baseValues = ops.getMapValues(base).result().orElse(null) ?: return patch
		val patchValues = ops.getMapValues(patch).result().orElse(null) ?: return patch
		val merged = mutableMapOf<T, T>()
		baseValues.forEach { merged[it.first] = it.second }
		patchValues.forEach { merged[it.first] = deepMergeSafely(ops, merged[it.first], it.second) }
		return ops.createMap(merged.map { Pair.of(it.key, it.value) }.stream())
	}

	private fun <T> deepMergeSafely(ops: DynamicOps<T>, base: T?, patch: T): T {
		return if (base != null) deepMerge(ops, base, patch) else patch
	}
}
