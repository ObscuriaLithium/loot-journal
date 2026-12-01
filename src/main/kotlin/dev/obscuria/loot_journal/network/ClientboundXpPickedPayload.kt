package dev.obscuria.loot_journal.network

import dev.obscuria.fragmentum.api.network.PacketPayload

data class ClientboundXpPickedPayload(
	val count: Int
) : PacketPayload {

	override fun info() = INFO

	companion object {

		internal val INFO = PacketPayload.Info(
			ClientboundXpPickedPayload::class.java,
			//? 1.20.1 {
			/*{ payload, buf -> buf.writeInt(payload.count) },
			{ buf -> ClientboundXpPickedPayload(buf.readInt()) },
			*///?} else {
			net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type(dev.obscuria.loot_journal.LootJournal.id("xp_picked")),
			net.minecraft.network.codec.ByteBufCodecs.INT.map(::ClientboundXpPickedPayload, ClientboundXpPickedPayload::count),
			//?}
			ClientPayloadListener::handle
		)
	}
}
