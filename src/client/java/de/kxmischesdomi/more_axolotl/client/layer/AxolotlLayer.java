package de.kxmischesdomi.more_axolotl.client.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import de.kxmischesdomi.more_axolotl.client.AxolotlLook;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.Identifier;
//? if >=1.21.9 {
import net.minecraft.client.renderer.SubmitNodeCollector;
//?} else {
/*import net.minecraft.client.renderer.MultiBufferSource;
*///?}
//? if >=1.21.2 {
import de.kxmischesdomi.more_axolotl.client.AxolotlLookHolder;
import net.minecraft.client.renderer.entity.state.AxolotlRenderState;
//?} else {
/*import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
*///?}

// A layer drawn with the axolotl's own model and a texture of MoreAxolotl's
//? if >=1.21.2 {
public abstract class AxolotlLayer<M extends EntityModel<? super AxolotlRenderState>> extends RenderLayer<AxolotlRenderState, M> {
//?} else {
/*public abstract class AxolotlLayer<M extends EntityModel<Axolotl>> extends RenderLayer<Axolotl, M> {
*///?}

	//? if >=1.21.2 {
	protected AxolotlLayer(RenderLayerParent<AxolotlRenderState, M> parent) {
	//?} else {
	/*protected AxolotlLayer(RenderLayerParent<Axolotl, M> parent) {
	*///?}
		super(parent);
	}

	// null skips the layer
	protected abstract Identifier texture(AxolotlLook look);

	// Body layers take the hurt flash and the rainbow tint like the axolotl itself
	protected boolean isBody() {
		return false;
	}

	private Identifier textureFor(AxolotlLook look) {
		//? if >=26.1 {
		// Baby axolotls have a model of their own from 26.1, the layer textures fit the adult one
		if (look.baby()) {
			return null;
		}
		//?}
		return texture(look);
	}

	private int color(AxolotlLook look) {
		return isBody() ? look.rainbowColor() : -1;
	}

	//? if >=1.21.9 {
	@Override
	public void submit(PoseStack poseStack, SubmitNodeCollector collector, int light, AxolotlRenderState state, float yRot, float xRot) {
		AxolotlLook look = ((AxolotlLookHolder) state).moreAxolotl$look();
		Identifier texture = look == null ? null : textureFor(look);
		if (texture != null) {
			renderColoredCutoutModel(this.getParentModel(), texture, poseStack, collector, light, state, color(look), 1);
		}
	}
	//?} else if >=1.21.2 {
	/*@Override
	public void render(PoseStack poseStack, MultiBufferSource buffers, int light, AxolotlRenderState state, float yRot, float xRot) {
		AxolotlLook look = ((AxolotlLookHolder) state).moreAxolotl$look();
		Identifier texture = look == null ? null : textureFor(look);
		if (texture != null) {
			renderColoredCutoutModel(this.getParentModel(), texture, poseStack, buffers, light, state, color(look));
		}
	}
	*///?} else {
	/*@Override
	public void render(PoseStack poseStack, MultiBufferSource buffers, int light, Axolotl axolotl, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
		AxolotlLook look = AxolotlLook.of(axolotl);
		Identifier texture = textureFor(look);
		if (texture == null) {
			return;
		}
		VertexConsumer consumer = buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
		int overlay = isBody() ? LivingEntityRenderer.getOverlayCoords(axolotl, 0) : OverlayTexture.NO_OVERLAY;
		int color = color(look);
		//? if >=1.21 {
		this.getParentModel().renderToBuffer(poseStack, consumer, light, overlay, color);
		//?} else {
		/^this.getParentModel().renderToBuffer(poseStack, consumer, light, overlay, (color >> 16 & 0xFF) / 255f, (color >> 8 & 0xFF) / 255f, (color & 0xFF) / 255f, 1.0F);
		^///?}
	}
	*///?}

}
