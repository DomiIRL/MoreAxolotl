package de.kxmischesdomi.more_axolotl.client.layer;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import de.kxmischesdomi.more_axolotl.client.AxolotlLook;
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
public class AxolotlLeafLayer<M extends EntityModel<? super AxolotlRenderState>> extends AxolotlLayer<M> {

	public AxolotlLeafLayer(RenderLayerParent<AxolotlRenderState, M> parent) {
//?} else {
/*public class AxolotlLeafLayer<M extends EntityModel<Axolotl>> extends AxolotlLayer<M> {

	public AxolotlLeafLayer(RenderLayerParent<Axolotl, M> parent) {
*///?}
		super(parent);
	}

	@Override
	protected Identifier texture(AxolotlLook look) {
		if (!look.leaf()) {
			return null;
		}
		String state = look.leafDurability() <= 5 ? "damaged" : look.leafDurability() <= 10 ? "damaging" : "repaired";
		return MoreAxolotl.id("textures/entity/axolotl/utilities/axolotl_leaf_armor_" + state + ".png");
	}

}
