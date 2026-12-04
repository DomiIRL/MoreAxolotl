package de.kxmischesdomi.more_axolotl.client.layer;

import de.kxmischesdomi.more_axolotl.client.AxolotlLook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.Identifier;
//? if >=1.21.2 {
import net.minecraft.client.renderer.entity.state.AxolotlRenderState;
//?} else {
/*import net.minecraft.world.entity.animal.axolotl.Axolotl;
*///?}

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
//? if >=1.21.2 {
public class AxolotlMouthLayer<M extends EntityModel<? super AxolotlRenderState>> extends AxolotlLayer<M> {

	public AxolotlMouthLayer(RenderLayerParent<AxolotlRenderState, M> parent) {
//?} else {
/*public class AxolotlMouthLayer<M extends EntityModel<Axolotl>> extends AxolotlLayer<M> {

	public AxolotlMouthLayer(RenderLayerParent<Axolotl, M> parent) {
*///?}
		super(parent);
	}

	@Override
	protected Identifier texture(AxolotlLook look) {
		if (!look.mouthOpen()) {
			return null;
		}
		Identifier texture = look.mouthTexture();
		return exists(texture) ? texture : null;
	}

	@Override
	protected boolean isBody() {
		return true;
	}

	private static boolean exists(Identifier texture) {
		//? if >=1.19 {
		return Minecraft.getInstance().getResourceManager().getResource(texture).isPresent();
		//?} else {
		/*return Minecraft.getInstance().getResourceManager().hasResource(texture);
		*///?}
	}

}
