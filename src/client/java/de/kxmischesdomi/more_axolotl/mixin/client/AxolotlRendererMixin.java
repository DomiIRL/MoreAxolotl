package de.kxmischesdomi.more_axolotl.mixin.client;

import de.kxmischesdomi.more_axolotl.client.AxolotlLook;
import de.kxmischesdomi.more_axolotl.client.layer.AxolotlLeafLayer;
import de.kxmischesdomi.more_axolotl.client.layer.AxolotlMouthLayer;
import net.minecraft.client.renderer.entity.AxolotlRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=1.21.2 {
import de.kxmischesdomi.more_axolotl.client.AxolotlLookHolder;
import net.minecraft.client.renderer.entity.state.AxolotlRenderState;
//?}

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
@Mixin(AxolotlRenderer.class)
public abstract class AxolotlRendererMixin {

	@Inject(method = "<init>", at = @At("TAIL"))
	@SuppressWarnings({"unchecked", "rawtypes"})
	private void moreAxolotl$addLayers(EntityRendererProvider.Context context, CallbackInfo ci) {
		RenderLayerParent parent = (RenderLayerParent) this;
		LivingEntityRendererInvoker renderer = (LivingEntityRendererInvoker) this;
		renderer.moreAxolotl$addLayer(new AxolotlMouthLayer(parent));
		renderer.moreAxolotl$addLayer(new AxolotlLeafLayer(parent));
	}

	// A name like skelotl changes only how the axolotl looks
	//? if >=1.21.2 {
	@Inject(method = "extractRenderState(Lnet/minecraft/world/entity/animal/axolotl/Axolotl;Lnet/minecraft/client/renderer/entity/state/AxolotlRenderState;F)V", at = @At("RETURN"))
	private void moreAxolotl$extractRenderState(Axolotl axolotl, AxolotlRenderState state, float partialTick, CallbackInfo ci) {
		((AxolotlLookHolder) state).moreAxolotl$setLook(AxolotlLook.of(axolotl));
	}

	@Inject(method = "getTextureLocation(Lnet/minecraft/client/renderer/entity/state/AxolotlRenderState;)Lnet/minecraft/resources/Identifier;", at = @At("HEAD"), cancellable = true)
	private void moreAxolotl$getTextureLocation(AxolotlRenderState state, CallbackInfoReturnable<Identifier> cir) {
		AxolotlLook look = ((AxolotlLookHolder) state).moreAxolotl$look();
		//? if >=26.1 {
		// Babies use the variant's own baby texture there is no name variant of
		if (look != null && look.renamed() && !look.baby()) {
		//?} else {
		/*if (look != null && look.renamed()) {
		*///?}
			cir.setReturnValue(look.texture());
		}
	}
	//?} else {
	/*@Inject(method = "getTextureLocation(Lnet/minecraft/world/entity/animal/axolotl/Axolotl;)Lnet/minecraft/resources/Identifier;", at = @At("HEAD"), cancellable = true)
	private void moreAxolotl$getTextureLocation(Axolotl axolotl, CallbackInfoReturnable<Identifier> cir) {
		AxolotlLook look = AxolotlLook.of(axolotl);
		if (look.renamed()) {
			cir.setReturnValue(look.texture());
		}
	}
	*///?}

}
