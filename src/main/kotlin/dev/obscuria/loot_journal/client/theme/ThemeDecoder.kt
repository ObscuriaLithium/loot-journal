package dev.obscuria.loot_journal.client.theme

import com.mojang.serialization.Codec
import com.mojang.serialization.DataResult
import com.mojang.serialization.DynamicOps
import com.mojang.serialization.MapLike
import dev.obscuria.loot_journal.client.theme.condition.RootCondition
import dev.obscuria.loot_journal.client.theme.style.PickupStyle
import dev.obscuria.loot_journal.client.theme.util.DynamicMerge
import dev.obscuria.loot_journal.client.theme.variable.VariableListCodec

internal object ThemeDecoder {

	private class ThemeDecodeException(message: String) : RuntimeException(message)

	fun <T> decode(ops: DynamicOps<T>, input: T): DataResult<Theme> = try {
		DataResult.success(build(ops, input))
	} catch (exception: ThemeDecodeException) {
		val message = exception.message ?: "Invalid theme"
		DataResult.error { message }
	}

	private fun <T> build(ops: DynamicOps<T>, input: T): Theme {

		val root = ops.mapOf(input)
			?: throw ThemeDecodeException("Theme must be a JSON object")
		val displayName = ops.stringOf(root.get("display_name"))
			?: throw ThemeDecodeException("Missing string field 'display_name'")
		val description = ops.stringOf(root.get("description"))
			?: "No description provided"
		val layout = root.get("layout")?.let { parse(ThemeLayout.CODEC, ops, it, "layout") }
			?: ThemeLayout.DEFAULT
		val variables = root.get("variables")?.let { parse(VariableListCodec, ops, it, "variables") }
			?: emptyList()

		val baseRaw: T? = root.get("base")
		val base = baseRaw?.let { parse(PickupStyle.CODEC, ops, it, "base") } ?: PickupStyle.DEFAULT

		val rulesRaw: T? = root.get("rules")
		val rules = ArrayList<ThemeRule>()

		if (rulesRaw != null) {
			val list = ops.listOf(rulesRaw) ?: throw ThemeDecodeException("'rules' must be a list")
			list.forEachIndexed { index, rule -> rules.add(parseRule(ops, rule, index, baseRaw)) }
		}

		return Theme(displayName, description, layout, variables, base, rules)
	}

	private fun <T> parseRule(ops: DynamicOps<T>, rule: T, index: Int, base: T?): ThemeRule {

		val where = "rules[$index]"
		val fields = ops.mapOf(rule) ?: throw ThemeDecodeException("$where must be an object")

		val conditionRaw = fields.get("when")
		val condition = conditionRaw?.let { parse(RootCondition.CODEC, ops, it, "$where.when") } ?: RootCondition.EMPTY

		val patch = fields.get("style")
		val merged = if (patch == null) base else if (base == null) patch else DynamicMerge.deepMerge(ops, base, patch)
		val style = merged?.let { parse(PickupStyle.CODEC, ops, it, "$where.style") } ?: PickupStyle.DEFAULT

		return ThemeRule(condition, style)
	}

	private fun <T, A> parse(codec: Codec<A>, ops: DynamicOps<T>, value: T, where: String): A {
		val result = codec.parse(ops, value)
		val problem = result.error()
		if (problem.isPresent) throw ThemeDecodeException("$where: ${problem.get().message()}")
		return result.result().get()
	}

	private fun <T> DynamicOps<T>.stringOf(input: T?): String? {
		if (input == null) return null
		return getStringValue(input).result().orElse(null)
	}

	private fun <T> DynamicOps<T>.mapOf(input: T?): MapLike<T>? {
		if (input == null) return null
		return getMap(input).result().orElse(null)
	}

	private fun <T> DynamicOps<T>.listOf(input: T?): List<T>? {
		if (input == null) return null
		return getStream(input).result().orElse(null)?.toList()
	}
}
