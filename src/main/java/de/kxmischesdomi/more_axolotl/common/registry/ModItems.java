package de.kxmischesdomi.more_axolotl.common.registry;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import de.kxmischesdomi.more_axolotl.common.item.AxolotlCatalogItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
//? if >=1.21.2 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}

import java.util.function.Function;

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
public final class ModItems {

	public static Item AXOLOTL_CATALOG;

	private ModItems() {
	}

	public static void init() {
		AXOLOTL_CATALOG = register("axolotl_catalog", AxolotlCatalogItem::new, new Item.Properties().stacksTo(1));
	}

	private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
		Identifier id = MoreAxolotl.id(name);
		//? if >=1.21.2 {
		Item item = factory.apply(properties.setId(ResourceKey.create(Registries.ITEM, id)));
		//?} else {
		/*Item item = factory.apply(properties);
		*///?}
		return Registry.register(BuiltInRegistries.ITEM, id, item);
	}

}
