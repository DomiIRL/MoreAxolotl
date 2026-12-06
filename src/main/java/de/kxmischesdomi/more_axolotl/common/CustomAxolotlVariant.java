package de.kxmischesdomi.more_axolotl.common;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import net.minecraft.resources.Identifier;

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
public enum CustomAxolotlVariant {

	ALBINO("albino"),
	BLACK("black"),
	CHIMERA("chimera"),
	ENIGMA("enigma"),
	FIREFLY("firefly"),
	FIREFLY_INVERTED("firefly_inverted"),
	LAPIS("lapis"),
	NEON("neon"),
	GLOW("glow"),
	PIEBALD("piebald"),
	GRAY("gray"),
	SHINY("shiny"),
	MOSAIC_BLACK("mosaic_black"),
	MOSAIC_WILD("mosaic_wild"),
	SKELETON("skeleton"),
	DROWNED("drowned"),
	RAINBOW("rainbow"),
	SCULK("sculk"),
	;

	private final Identifier id;

	CustomAxolotlVariant(String name) {
		this.id = MoreAxolotl.id(name);
	}

	public Identifier id() {
		return id;
	}

}
