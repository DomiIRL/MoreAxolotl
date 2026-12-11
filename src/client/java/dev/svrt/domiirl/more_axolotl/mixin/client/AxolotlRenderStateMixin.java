//? if >=1.21.2 {
package dev.svrt.domiirl.more_axolotl.mixin.client;

import dev.svrt.domiirl.more_axolotl.client.AxolotlLook;
import dev.svrt.domiirl.more_axolotl.client.AxolotlLookHolder;
import net.minecraft.client.renderer.entity.state.AxolotlRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AxolotlRenderState.class)
public abstract class AxolotlRenderStateMixin implements AxolotlLookHolder {

	@Unique private AxolotlLook look;

	@Override
	public AxolotlLook moreAxolotl$look() {
		return look;
	}

	@Override
	public void moreAxolotl$setLook(AxolotlLook look) {
		this.look = look;
	}

}
//?}
