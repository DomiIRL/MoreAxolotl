package de.kxmischesdomi.more_axolotl.mixin.client;

import de.kxmischesdomi.more_axolotl.common.AxolotlVariantManager;
import de.kxmischesdomi.more_axolotl.common.CustomAxolotlVariant;
import de.kxmischesdomi.more_axolotl.common.VariantAccess;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author Akashii_Kun_
 * @since 1.0
 */
@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {

	@Inject(method = "getBlockLightLevel", at = @At("RETURN"), cancellable = true)
	private void moreAxolotl$getBlockLightLevel(Entity entity, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
		if (entity instanceof Axolotl axolotl && AxolotlVariantManager.isMoreAxolotl(VariantAccess.get(axolotl), CustomAxolotlVariant.GLOW, CustomAxolotlVariant.RAINBOW)) {
			cir.setReturnValue(15);
		}
	}

}
