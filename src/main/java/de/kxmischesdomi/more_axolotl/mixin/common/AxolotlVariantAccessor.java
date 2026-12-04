package de.kxmischesdomi.more_axolotl.mixin.common;

import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Axolotl.Variant.class)
public interface AxolotlVariantAccessor {

	@Accessor("common")
	boolean isCommon();

	// MavAPI 1.0 answers getName with a placeholder for its own variants while a flag of it is set
	@Accessor("name")
	String moreAxolotl$name();

	//? if <1.19 {
	/*// MavAPI 1.0.1 adds its variants to this array, not to values()
	@Accessor("BY_ID")
	static Axolotl.Variant[] moreAxolotl$byId() {
		throw new AssertionError();
	}
	*///?}

}
