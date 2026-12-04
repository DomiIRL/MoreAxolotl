package de.kxmischesdomi.more_axolotl;

import de.kxmischesdomi.more_axolotl.common.registry.ModItems;
import de.kxmischesdomi.more_axolotl.util.Ids;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
//? if >=1.20.5 {
import net.minecraft.world.item.trading.ItemCost;
import java.util.Optional;
//?}
//? if !mav2 {
/*import de.kxmischesdomi.more_axolotl.common.CustomAxolotlVariant;
import io.github.akashiikun.mavapi.v1.api.ModdedAxolotlVariant;
*///?}

public final class MoreAxolotl {

	// Items, variants and assets live in this namespace on every loader. Forge and NeoForge mod ids cannot
	// contain a dash, so the mod itself is more_axolotl there.
	public static final String NAMESPACE = "more-axolotl";
	//? if fabric {
	public static final String MOD_ID = NAMESPACE;
	//?} else {
	/*public static final String MOD_ID = "more_axolotl";
	*///?}

	private MoreAxolotl() {
	}

	public static Identifier id(String path) {
		return Ids.of(NAMESPACE, path);
	}

	// MavAPI 1 extends the Axolotl.Variant enum at runtime; MavAPI 2 reads the variants from data/more-axolotl/mavapi
	public static void registerVariants() {
		//? if !mav2 {
		/*// Worlds from before MavAPI saved the variant as this number
		int legacyIndex = 100;
		for (CustomAxolotlVariant variant : CustomAxolotlVariant.values()) {
			ModdedAxolotlVariant.Builder builder = ModdedAxolotlVariant.register(variant.id());
			//? if mavindex {
			builder.setLegacyIndex(legacyIndex++);
			//?}
			if (variant.isNatural()) {
				builder.natural();
			}
			builder.build();
		}
		*///?}
	}

	// A fisherman's first level trade below 26.1; from 26.1 trades are data, see data/more-axolotl/villager_trade
	public static MerchantOffer catalogOffer() {
		//? if >=1.20.5 {
		return new MerchantOffer(new ItemCost(Items.BOOK), Optional.of(new ItemCost(Items.EMERALD, 3)), new ItemStack(ModItems.AXOLOTL_CATALOG), 0, 1, 3, 0);
		//?} else {
		/*return new MerchantOffer(new ItemStack(Items.BOOK), new ItemStack(Items.EMERALD, 3), new ItemStack(ModItems.AXOLOTL_CATALOG), 0, 1, 3, 0);
		*///?}
	}

}
