//? if fabric {
package de.kxmischesdomi.more_axolotl.fabric;

import de.kxmischesdomi.more_axolotl.client.MoreAxolotlClient;
import net.fabricmc.api.ClientModInitializer;

public class MoreAxolotlFabricClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		MoreAxolotlClient.init();
	}

}
//?}
