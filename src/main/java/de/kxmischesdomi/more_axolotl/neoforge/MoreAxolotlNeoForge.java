//? if neoforge {
/*package de.kxmischesdomi.more_axolotl.neoforge;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import de.kxmischesdomi.more_axolotl.common.registry.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
//? if <26.1 {
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;
//?}

@Mod(MoreAxolotl.MOD_ID)
public class MoreAxolotlNeoForge {

	public MoreAxolotlNeoForge(IEventBus modBus) {
		MoreAxolotl.registerVariants();

		// Vanilla registries only accept entries while their RegisterEvent runs
		modBus.addListener(RegisterEvent.class, event -> {
			if (event.getRegistryKey().equals(Registries.ITEM)) {
				ModItems.init();
			}
		});

		modBus.addListener(BuildCreativeModeTabContentsEvent.class, event -> {
			if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
				event.accept(ModItems.AXOLOTL_CATALOG);
			}
		});

		//? if <26.1 {
		NeoForge.EVENT_BUS.addListener(VillagerTradesEvent.class, event -> {
			if (event.getType().equals(VillagerProfession.FISHERMAN)) {
				//? if >=1.21.11 {
				event.getTrades().get(1).add((level, trader, random) -> MoreAxolotl.catalogOffer());
				//?} else {
				/^event.getTrades().get(1).add((trader, random) -> MoreAxolotl.catalogOffer());
				^///?}
			}
		});
		//?}
	}

}
*///?}
