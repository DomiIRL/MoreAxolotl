package de.kxmischesdomi.more_axolotl.common;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import de.kxmischesdomi.more_axolotl.util.Ids;
import net.minecraft.resources.Identifier;

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
public enum CustomAxolotlVariant {

	ALBINO("albino", true),
	BLACK("black", true),
	CHIMERA("chimera", false),
	ENIGMA("enigma", false),
	FIREFLY("firefly", false),
	FIREFLY_INVERTED("firefly_inverted", false),
	LAPIS("lapis", true),
	NEON("neon", true),
	GLOW("glow", true),
	PIEBALD("piebald", false),
	GRAY("gray", true),
	SHINY("shiny", false),
	MOSAIC_BLACK("mosaic_black", false),
	MOSAIC_WILD("mosaic_wild", false),
	SKELETON("skeleton", false),
	DROWNED("drowned", false),
	RAINBOW("rainbow", false),
	SCULK("sculk", false),
	;

	private final String name;
	private final boolean natural;
	private final Identifier id;

	CustomAxolotlVariant(String name, boolean natural) {
		this.name = name;
		this.natural = natural;
		this.id = Ids.of(MoreAxolotl.NAMESPACE, name);
	}

	public String getName() {
		return this.name;
	}

	public boolean isNatural() {
		return natural;
	}

	public Identifier id() {
		return id;
	}

}
