package de.kxmischesdomi.more_axolotl;

import de.kxmischesdomi.more_axolotl.common.registry.ModItems;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

import java.util.Optional;

public final class MoreAxolotl {

	// Items, variants and assets live in this namespace on every loader. NeoForge mod ids cannot contain a
	// dash, so the mod itself is more_axolotl there.
	public static final String NAMESPACE = "more-axolotl";
	//? if fabric {
	public static final String MOD_ID = NAMESPACE;
	//?} else {
	/*public static final String MOD_ID = "more_axolotl";
	*///?}

	private MoreAxolotl() {
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(NAMESPACE, path);
	}

	// A fisherman's first level trade below 26.1; from 26.1 trades are data, see data/more-axolotl/villager_trade
	public static MerchantOffer catalogOffer() {
		return new MerchantOffer(new ItemCost(Items.BOOK), Optional.of(new ItemCost(Items.EMERALD, 3)), new ItemStack(ModItems.AXOLOTL_CATALOG), 0, 1, 3, 0);
	}

}
