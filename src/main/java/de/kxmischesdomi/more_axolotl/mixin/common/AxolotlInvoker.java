package de.kxmischesdomi.more_axolotl.mixin.common;

import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Axolotl.class)
public interface AxolotlInvoker {

	@Invoker("setVariant")
	void moreAxolotl$setVariant(Axolotl.Variant variant);

}
