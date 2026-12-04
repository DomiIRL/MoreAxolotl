package de.kxmischesdomi.more_axolotl.mixin.common;

import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

// Only applied with MavAPI 1, see MixinPlugin
@Mixin(Axolotl.Variant.class)
public interface AxolotlVariantAccessor {

	@Accessor("common")
	boolean isCommon();

}
