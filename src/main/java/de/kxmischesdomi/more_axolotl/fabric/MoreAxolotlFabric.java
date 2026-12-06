//? if fabric {
package de.kxmischesdomi.more_axolotl.fabric;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import de.kxmischesdomi.more_axolotl.common.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.world.item.CreativeModeTabs;
//? if >=26.1 {
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
//?} else {
/*import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
*///?}

public class MoreAxolotlFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		ModItems.init();

		//? if >=26.1 {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> output.accept(ModItems.AXOLOTL_CATALOG));
		//?} else {
		/*ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> entries.accept(ModItems.AXOLOTL_CATALOG));
		*///?}

		//? if <26.1 && >=1.21.11 {
		/*TradeOfferHelper.registerVillagerOffers(VillagerProfession.FISHERMAN, 1, factories -> factories.add((level, entity, random) -> MoreAxolotl.catalogOffer()));
		*///?} else if <26.1 {
		/*TradeOfferHelper.registerVillagerOffers(VillagerProfession.FISHERMAN, 1, factories -> factories.add((entity, random) -> MoreAxolotl.catalogOffer()));
		*///?}
	}

}
//?}
