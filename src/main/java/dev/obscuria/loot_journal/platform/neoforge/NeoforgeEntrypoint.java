package dev.obscuria.loot_journal.platform.neoforge;

//? neoforge {
import dev.obscuria.loot_journal.LootJournal;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(LootJournal.MOD_ID)
public class NeoforgeEntrypoint {

	public NeoforgeEntrypoint(IEventBus eventBus) {
		LootJournal.INSTANCE.onInitialize();
	}
}
//?}
