package dev.obscuria.loot_journal.platform.neoforge;

//? neoforge {
import dev.obscuria.loot_journal.LootJournal;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(LootJournal.MOD_ID)
public class NeoforgeEntrypoint {

	public NeoforgeEntrypoint(IEventBus eventBus) {
		LootJournal.INSTANCE.onInitialize();
		NeoforgePickupEvents.INSTANCE.register(NeoForge.EVENT_BUS);
	}
}
//?}
