package dev.obscuria.loot_journal.network

import dev.obscuria.fragmentum.api.network.PacketPayload
import net.minecraft.world.item.ItemStack

data class ClientboundItemPickedPayload(
	val stack: ItemStack
) : PacketPayload {

	override fun info() = INFO

	companion object {

		internal val INFO = PacketPayload.Info(
			ClientboundItemPickedPayload::class.java,
			//? 1.20.1 {
			/*{ payload, buf -> buf.writeItem(payload.stack) },
			{ buf -> ClientboundItemPickedPayload(buf.readItem()) },
			*///?} else {
			net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type(dev.obscuria.loot_journal.LootJournal.id("item_picked")),
			ItemStack.STREAM_CODEC.map(::ClientboundItemPickedPayload, ClientboundItemPickedPayload::stack),
			//?}
			ClientPayloadListener::handle
		)
	}
}
