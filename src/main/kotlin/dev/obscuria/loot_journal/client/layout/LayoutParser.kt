package dev.obscuria.loot_journal.client.layout

import dev.obscuria.loot_journal.client.layout.token.CountToken
import dev.obscuria.loot_journal.client.layout.token.GapToken
import dev.obscuria.loot_journal.client.layout.token.IconToken
import dev.obscuria.loot_journal.client.layout.token.LayoutToken
import dev.obscuria.loot_journal.client.layout.token.NameToken
import dev.obscuria.loot_journal.client.layout.token.TotalToken

object LayoutParser {

	private val digits = Regex("\\d+")
	private val whitespace = Regex("\\s+")

	fun parse(input: String): PickupLayout {
		val tokens = normalize(input).split(whitespace).map { part ->
			if (digits.matches(part)) {
				GapToken(part.toInt())
			} else createElement(part)
		}
		return PickupLayout(tokens)
	}

	private fun normalize(input: String): String {
		return input
			.replace("+", " ")
			.replace("-", " ")
			.replace("px", "")
			.trim()
	}

	private fun createElement(id: String): LayoutToken {
		return when (id.uppercase()) {
			"ICON" -> IconToken
			"NAME" -> NameToken
			"COUNT" -> CountToken
			"TOTAL" -> TotalToken
			else -> throw IllegalArgumentException("Unknown token: $id")
		}
	}
}
