package dev.obscuria.loot_journal.platform.forge;

//? forge {
/*import dev.obscuria.loot_journal.LootJournal;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;

@Mod(LootJournal.MOD_ID)
public final class ForgeEntrypoint {

	public ForgeEntrypoint() {
		LootJournal.INSTANCE.onInitialize();
		ForgePickupEvents.INSTANCE.register(MinecraftForge.EVENT_BUS);
		DistExecutor.safeRunWhenOn(Dist.CLIENT, () -> ForgeClientEntrypoint::init);
	}
}
*///?}
