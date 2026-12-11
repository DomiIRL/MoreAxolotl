package dev.svrt.domiirl.more_axolotl;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.MixinEnvironment;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

// Adds the client mixins that only apply on some nodes, a mixin json can't be versioned
public final class MixinPlugin implements IMixinConfigPlugin {

	@Override
	public List<String> getMixins() {
		List<String> mixins = new ArrayList<>();
		// NeoForge loads the client config on servers too and only skips its "client" list there
		if (MixinEnvironment.getDefaultEnvironment().getSide() != MixinEnvironment.Side.CLIENT) {
			return mixins;
		}
		//? if >=1.21.2 {
		mixins.add("client.AxolotlRenderStateMixin");
		//?}
		return mixins;
	}

	@Override
	public void onLoad(String mixinPackage) {
	}

	@Override
	public String getRefMapperConfig() {
		return null;
	}

	@Override
	public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
		return true;
	}

	@Override
	public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
	}

	@Override
	public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
	}

	@Override
	public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
	}
}
