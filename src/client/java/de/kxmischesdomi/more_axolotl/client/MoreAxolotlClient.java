package de.kxmischesdomi.more_axolotl.client;

import de.kxmischesdomi.more_axolotl.client.screen.AxolotlCatalogScreen;
import de.kxmischesdomi.more_axolotl.common.item.AxolotlCatalogItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
public final class MoreAxolotlClient {

	private MoreAxolotlClient() {
	}

	public static void init() {
		AxolotlCatalogItem.openCatalogAction = player -> openScreen(new AxolotlCatalogScreen(player.level()));
	}

	// The screen moved from Minecraft to its Gui in 26.2
	public static Screen currentScreen() {
		//? if >=26.2 {
		return Minecraft.getInstance().gui.screen();
		//?} else {
		/*return Minecraft.getInstance().screen;
		*///?}
	}

	public static void openScreen(Screen screen) {
		//? if >=26.2 {
		Minecraft.getInstance().gui.setScreen(screen);
		//?} else {
		/*Minecraft.getInstance().setScreen(screen);
		*///?}
	}

}
