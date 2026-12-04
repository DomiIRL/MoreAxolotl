package de.kxmischesdomi.more_axolotl.client;

import de.kxmischesdomi.more_axolotl.common.AxolotlAccessor;
import de.kxmischesdomi.more_axolotl.common.AxolotlVariantManager;
import de.kxmischesdomi.more_axolotl.common.CustomAxolotlVariant;
import de.kxmischesdomi.more_axolotl.common.VariantAccess;
import de.kxmischesdomi.more_axolotl.util.Ids;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.axolotl.Axolotl;

// What MoreAxolotl draws for one axolotl in one frame. The variant is the one its name asks for, if any.
public record AxolotlLook(Identifier variant, boolean renamed, boolean leaf, float leafDurability, boolean mouthOpen, int age, boolean baby) {

	public static AxolotlLook of(Axolotl axolotl) {
		Identifier variant = VariantAccess.get(axolotl);
		Identifier named = null;
		String name = axolotl.hasCustomName() ? axolotl.getName().getString() : "";
		if (!name.isEmpty()) {
			named = AxolotlVariantManager.nameVariant(name);
		}
		AxolotlAccessor accessor = (AxolotlAccessor) axolotl;
		boolean mouthOpen = accessor.getMouthOpenTicks() > 0 || name.equalsIgnoreCase("pogl");
		return new AxolotlLook(named != null ? named : variant, named != null && !named.equals(variant), accessor.hasLeaf(),
			accessor.getLeafDurability(), mouthOpen, axolotl.tickCount + accessor.getGuiAge(), axolotl.isBaby());
	}

	public boolean is(CustomAxolotlVariant... variants) {
		return AxolotlVariantManager.isMoreAxolotl(variant, variants);
	}

	public int rainbowColor() {
		return is(CustomAxolotlVariant.RAINBOW) ? RainbowRendering.color(age) : -1;
	}

	// Where MavAPI looks for a variant's texture, and where MoreAxolotl keeps its own
	public Identifier texture() {
		return Ids.of(variant.getNamespace(), "textures/entity/axolotl/axolotl_" + variant.getPath() + ".png");
	}

	public Identifier mouthTexture() {
		return Ids.of(variant.getNamespace(), "textures/entity/axolotl/mouth/axolotl_" + variant.getPath() + "_mouth.png");
	}

}
