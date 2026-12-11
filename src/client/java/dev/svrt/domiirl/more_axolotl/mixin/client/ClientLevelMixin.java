package dev.svrt.domiirl.more_axolotl.mixin.client;

import dev.svrt.domiirl.more_axolotl.client.screen.AxolotlCatalogScreen;
import dev.svrt.domiirl.more_axolotl.common.AxolotlAccessor;
import dev.svrt.domiirl.more_axolotl.client.MoreAxolotlClient;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

// The catalog's axolotls are in no level and never tick, so the rainbow one ages here
@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin {

	@Inject(method = "tick", at = @At("HEAD"))
	private void moreAxolotl$tick(BooleanSupplier hasTimeLeft, CallbackInfo ci) {
		if (MoreAxolotlClient.currentScreen() instanceof AxolotlCatalogScreen catalog) {
			for (Axolotl axolotl : catalog.visibleAxolotls()) {
				AxolotlAccessor accessor = (AxolotlAccessor) axolotl;
				accessor.setGuiAge(accessor.getGuiAge() + 1);
			}
		}
	}

}
