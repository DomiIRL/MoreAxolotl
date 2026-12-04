package de.kxmischesdomi.more_axolotl.mixin.common;

import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Axolotl.Variant.class)
public interface AxolotlVariantAccessor {

	@Accessor("common")
	boolean isCommon();

	//? if <1.19 {
	/*// MavAPI 1.0.1 adds its variants to this array, not to values()
	@Accessor("BY_ID")
	static Axolotl.Variant[] moreAxolotl$byId() {
		throw new AssertionError();
	}
	*///?}

}
