package dev.obscuria.loot_journal.network

import dev.obscuria.fragmentum.api.network.PacketPayload
import net.minecraft.world.item.ItemStack

data class ClientboundItemPickedPayload(
	val stack: ItemStack,
	val entityId: Int = NO_ENTITY
) : PacketPayload {

	override fun info() = INFO

	companion object {

		const val NO_ENTITY: Int = -1

		internal val INFO = PacketPayload.Info(
			ClientboundItemPickedPayload::class.java,
			//? 1.20.1 {
			/*{ payload, buf -> buf.writeItem(payload.stack); buf.writeVarInt(payload.entityId) },
			{ buf -> ClientboundItemPickedPayload(buf.readItem(), buf.readVarInt()) },
			*///?} else {
			net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type(dev.obscuria.loot_journal.LootJournal.id("item_picked")),
			net.minecraft.network.codec.StreamCodec.composite(
				ItemStack.STREAM_CODEC, ClientboundItemPickedPayload::stack,
				net.minecraft.network.codec.ByteBufCodecs.VAR_INT, ClientboundItemPickedPayload::entityId,
				::ClientboundItemPickedPayload
			),
			//?}
			ClientPayloadListener::handle
		)
	}
}
