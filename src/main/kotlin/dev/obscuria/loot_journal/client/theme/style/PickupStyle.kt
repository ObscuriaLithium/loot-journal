package dev.obscuria.loot_journal.client.theme.style

import com.mojang.serialization.Codec
import com.mojang.serialization.codecs.RecordCodecBuilder
import dev.obscuria.loot_journal.client.theme.style.banner.PickupBanner
import dev.obscuria.loot_journal.client.theme.style.banner.NoneBanner
import dev.obscuria.loot_journal.client.theme.style.icon.PickupIcon
import dev.obscuria.loot_journal.client.theme.style.icon.SimpleIcon
import dev.obscuria.loot_journal.client.theme.style.panel.PickupPanel
import dev.obscuria.loot_journal.client.theme.style.panel.NonePanel

data class PickupStyle(
	val panel: PickupPanel,
	val banner: PickupBanner,
	val icon: PickupIcon,
	val text: TextStyle
) {

	companion object {

		val CODEC: Codec<PickupStyle> = RecordCodecBuilder.create { builder ->
			builder.group(
				PickupPanel.CODEC.optionalFieldOf("panel", NonePanel).forGetter(PickupStyle::panel),
				PickupBanner.CODEC.optionalFieldOf("banner", NoneBanner).forGetter(PickupStyle::banner),
				PickupIcon.CODEC.optionalFieldOf("icon", SimpleIcon.DEFAULT).forGetter(PickupStyle::icon),
				TextStyle.CODEC.optionalFieldOf("text", TextStyle.DEFAULT).forGetter(PickupStyle::text)
			).apply(builder, ::PickupStyle)
		}

		val DEFAULT = PickupStyle(NonePanel, NoneBanner, SimpleIcon.DEFAULT, TextStyle.DEFAULT)
	}
}
