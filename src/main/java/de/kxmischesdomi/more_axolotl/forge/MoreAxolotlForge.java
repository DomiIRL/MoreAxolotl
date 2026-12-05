//? if forge {
/*package de.kxmischesdomi.more_axolotl.forge;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import de.kxmischesdomi.more_axolotl.common.registry.ModItems;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
//? if >=1.20 {
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
//?} else if >=1.19.3 {
/^import net.minecraftforge.event.CreativeModeTabEvent;
^///?}
//? if >=1.19.3 {
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
//?} else if >=1.19 {
/^import net.minecraft.core.Registry;
^///?}
//? if >=1.19 {
import net.minecraftforge.registries.RegisterEvent;
//?} else {
/^import net.minecraft.world.item.Item;
import net.minecraftforge.event.RegistryEvent;
^///?}

@Mod(MoreAxolotl.MOD_ID)
public class MoreAxolotlForge {

	// Forge before 1.20 only calls a no-argument mod constructor
	public MoreAxolotlForge() {
		FMLJavaModLoadingContext context = FMLJavaModLoadingContext.get();
		context.getModEventBus().addListener(MoreAxolotlForge::onCommonSetup);

		//? if >=1.19.3 {
		context.getModEventBus().addListener(MoreAxolotlForge::onRegister);
		context.getModEventBus().addListener(MoreAxolotlForge::onBuildCreativeTab);
		//?} else if >=1.19 {
		/^// Before 1.19.3 the catalog picks its creative tab itself, see ModItems
		context.getModEventBus().addListener(MoreAxolotlForge::onRegister);
		^///?} else {
		/^// Before 1.19 every registry fires its own generic event
		context.getModEventBus().addGenericListener(Item.class, (RegistryEvent.Register<Item> event) -> ModItems.init());
		^///?}

		MinecraftForge.EVENT_BUS.addListener(MoreAxolotlForge::onVillagerTrades);

		// Forge has no client-only mod entrypoint; the call is only linked on the client, so the server never loads the screen classes
		if (FMLEnvironment.dist == Dist.CLIENT) {
			MoreAxolotlForgeClient.init();
		}
	}

	// MavAPI 1 adds a variant by copying Axolotl.Variant.values() without a lock, and MAVM registers from its own
	// constructor, which Forge runs in parallel with this one, so registering in the constructor as well loses one mod's variants
	// now and then. Enqueued work runs on the main thread after every mod constructor has finished.
	private static void onCommonSetup(FMLCommonSetupEvent event) {
		event.enqueueWork(MoreAxolotl::registerVariants);
	}

	//? if >=1.19 {
	// Vanilla registries only accept entries while their RegisterEvent runs
	private static void onRegister(RegisterEvent event) {
		//? if >=1.19.3 {
		if (event.getRegistryKey().equals(Registries.ITEM)) {
		//?} else {
		/^if (event.getRegistryKey().equals(Registry.ITEM_REGISTRY)) {
		^///?}
			ModItems.init();
		}
	}
	//?}

	//? if >=1.19.3 {
	//? if >=1.20 {
	private static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
	//?} else {
	/^private static void onBuildCreativeTab(CreativeModeTabEvent.BuildContents event) {
		if (event.getTab() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
	^///?}
			event.accept(ModItems.AXOLOTL_CATALOG);
		}
	}
	//?}

	private static void onVillagerTrades(VillagerTradesEvent event) {
		if (event.getType() == VillagerProfession.FISHERMAN) {
			event.getTrades().get(1).add((trader, random) -> MoreAxolotl.catalogOffer());
		}
	}

}
*///?}
