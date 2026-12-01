package dev.obscuria.loot_journal.platform.fabric;

//? fabric {
/*import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import dev.obscuria.loot_journal.LootJournalClient;
import dev.obscuria.loot_journal.client.renderer.PickupOverlay;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.gui.GuiGraphics;

@Entrypoint("client")
public final class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		LootJournalClient.INSTANCE.onInitializeClient();
		HudRenderCallback.EVENT.register(FabricClientEntrypoint::renderPickupOverlay);
	}

	private static void renderPickupOverlay(
			GuiGraphics graphics,
			//? 1.20.1
			//float delta
			//? 1.21.1
			net.minecraft.client.DeltaTracker delta
	) {
		PickupOverlay.INSTANCE.render(graphics);
	}
}
*///?}
