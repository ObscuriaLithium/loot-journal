package dev.obscuria.loot_journal.platform.forge;

//? forge {
/*import dev.obscuria.loot_journal.LootJournalClient;
import dev.obscuria.loot_journal.client.gui.ConfigScreen;
import dev.obscuria.loot_journal.client.renderer.PickupOverlay;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class ForgeClientEntrypoint {

	public static void init() {
		LootJournalClient.INSTANCE.onInitializeClient();
		var eventBus = FMLJavaModLoadingContext.get().getModEventBus();
		eventBus.addListener(ForgeClientEntrypoint::registerGuiOverlays);
		ModLoadingContext.get().registerExtensionPoint(
				ConfigScreenHandler.ConfigScreenFactory.class,
				ForgeClientEntrypoint::configScreenFactory);
	}

	private static ConfigScreenHandler.ConfigScreenFactory configScreenFactory() {
		return new ConfigScreenHandler.ConfigScreenFactory((client, parent) -> ConfigScreen.INSTANCE.create(parent));
	}

	private static void registerGuiOverlays(RegisterGuiOverlaysEvent event) {
		event.registerAbove(VanillaGuiOverlay.ITEM_NAME.id(), "pickup_overlay", ForgeClientEntrypoint::renderPickupOverlay);
	}

	private static void renderPickupOverlay(ForgeGui gui, GuiGraphics graphics, float partialTicks, int width, int height) {
		PickupOverlay.INSTANCE.render(graphics);
	}
}
*///?}
