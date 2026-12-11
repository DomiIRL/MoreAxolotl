//? if fabric {
package dev.svrt.domiirl.more_axolotl.fabric;

import dev.svrt.domiirl.more_axolotl.client.MoreAxolotlClient;
import net.fabricmc.api.ClientModInitializer;

public class MoreAxolotlFabricClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		MoreAxolotlClient.init();
	}

}
//?}
