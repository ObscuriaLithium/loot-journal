package dev.obscuria.loot_journal.platform.neoforge;

//? neoforge {
import dev.obscuria.loot_journal.LootJournal;
import dev.obscuria.loot_journal.LootJournalClient;
import dev.obscuria.loot_journal.client.renderer.PickupOverlay;
import dev.obscuria.loot_journal.config.ConfigScreenBuilder;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@Mod(value = LootJournal.MOD_ID, dist = Dist.CLIENT)
public class NeoforgeClientEntrypoint {

	public NeoforgeClientEntrypoint(IEventBus eventBus, ModContainer container) {
		LootJournalClient.INSTANCE.onInitializeClient();
		eventBus.addListener(NeoforgeClientEntrypoint::registerGuiLayers);
		container.registerExtensionPoint(
				IConfigScreenFactory.class,
				NeoforgeClientEntrypoint::createConfigScreen);
	}

	private static Screen createConfigScreen(ModContainer container, Screen parent) {
		return ConfigScreenBuilder.INSTANCE.create(parent);
	}

	private static void registerGuiLayers(RegisterGuiLayersEvent event) {
		event.registerAbove(
				VanillaGuiLayers.SELECTED_ITEM_NAME,
				LootJournal.INSTANCE.id("pickup_overlay"),
				NeoforgeClientEntrypoint::renderPickupOverlay);
	}

	private static void renderPickupOverlay(GuiGraphics graphics, DeltaTracker delta) {
		PickupOverlay.INSTANCE.render(graphics);
	}
}
//?}
