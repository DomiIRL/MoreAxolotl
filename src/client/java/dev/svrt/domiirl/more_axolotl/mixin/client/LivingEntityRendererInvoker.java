package dev.svrt.domiirl.more_axolotl.mixin.client;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntityRenderer.class)
public interface LivingEntityRendererInvoker {

	@Invoker("addLayer")
	@SuppressWarnings("rawtypes")
	boolean moreAxolotl$addLayer(RenderLayer layer);

}
