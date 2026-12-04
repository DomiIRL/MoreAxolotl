package de.kxmischesdomi.more_axolotl.mixin.client;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
//? if >=1.21.2 {
import de.kxmischesdomi.more_axolotl.client.AxolotlLook;
import de.kxmischesdomi.more_axolotl.client.AxolotlLookHolder;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//?} else {
/*import com.mojang.blaze3d.vertex.PoseStack;
import de.kxmischesdomi.more_axolotl.client.AxolotlLook;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

// Tints the rainbow axolotl's body
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {

	//? if >=1.21.2 {
	@Inject(method = "getModelTint", at = @At("HEAD"), cancellable = true)
	private void moreAxolotl$getModelTint(LivingEntityRenderState state, CallbackInfoReturnable<Integer> cir) {
		if (state instanceof AxolotlLookHolder holder) {
			AxolotlLook look = holder.moreAxolotl$look();
			if (look != null && look.rainbowColor() != -1) {
				cir.setReturnValue(look.rainbowColor());
			}
		}
	}
	//?} else {
	/*// The color of the axolotl being rendered, -1 for none; render runs on the render thread only
	@Unique private static int rainbowColor = -1;

	@Inject(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At("HEAD"))
	private void moreAxolotl$render(LivingEntity entity, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int light, CallbackInfo ci) {
		rainbowColor = entity instanceof Axolotl axolotl ? AxolotlLook.of(axolotl).rainbowColor() : -1;
	}

	//? if >=1.21 {
	@ModifyArg(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V"), index = 4)
	private int moreAxolotl$tint(int color) {
		return rainbowColor == -1 ? color : (color & 0xFF000000) | (rainbowColor & 0xFFFFFF);
	}
	//?} else {
	/^@ModifyArg(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;IIFFFF)V"), index = 4)
	private float moreAxolotl$tintRed(float red) {
		return rainbowColor == -1 ? red : (rainbowColor >> 16 & 0xFF) / 255f;
	}

	@ModifyArg(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;IIFFFF)V"), index = 5)
	private float moreAxolotl$tintGreen(float green) {
		return rainbowColor == -1 ? green : (rainbowColor >> 8 & 0xFF) / 255f;
	}

	@ModifyArg(method = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;IIFFFF)V"), index = 6)
	private float moreAxolotl$tintBlue(float blue) {
		return rainbowColor == -1 ? blue : (rainbowColor & 0xFF) / 255f;
	}
	^///?}
	*///?}

}
