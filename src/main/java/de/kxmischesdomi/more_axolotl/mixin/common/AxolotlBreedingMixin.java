package de.kxmischesdomi.more_axolotl.mixin.common;

import de.kxmischesdomi.more_axolotl.common.AxolotlVariantManager;
import de.kxmischesdomi.more_axolotl.common.VariantAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

// The child's variant is picked by vanilla (MavAPI 1) or MavAPI 2 from the parents or the rare pool; this
// replaces a rare pick with one from MoreAxolotl's rare pool and adds the special pairs.
@Mixin(Axolotl.class)
public abstract class AxolotlBreedingMixin {

	// Set at the start of every breeding, useRareVariant only gets the RandomSource
	@Unique private static List<Identifier> rarePool = List.of();

	@Inject(method = "getBreedOffspring", at = @At("HEAD"))
	private void moreAxolotl$updateRarePool(ServerLevel level, AgeableMob otherParent, CallbackInfoReturnable<AgeableMob> cir) {
		rarePool = AxolotlVariantManager.rareBreeds(VariantAccess.rare(level.registryAccess()));
	}

	// 1 in 1200 for each rare variant a breeding can roll
	@Inject(method = "useRareVariant", at = @At("HEAD"), cancellable = true)
	private static void moreAxolotl$useRareVariant(RandomSource random, CallbackInfoReturnable<Boolean> cir) {
		if (random.nextInt(1200) < rarePool.size() - 1) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "getBreedOffspring", at = @At("RETURN"))
	private void moreAxolotl$getBreedOffspring(ServerLevel level, AgeableMob otherParent, CallbackInfoReturnable<AgeableMob> cir) {
		if (!(cir.getReturnValue() instanceof Axolotl child) || !(otherParent instanceof Axolotl other)) {
			return;
		}
		if (VariantAccess.isRare(level.registryAccess(), VariantAccess.get(child))) {
			if (!rarePool.isEmpty()) {
				VariantAccess.set(child, rarePool.get(level.getRandom().nextInt(rarePool.size())));
			}
			return;
		}
		Identifier parent1 = VariantAccess.get((Axolotl) (Object) this);
		Identifier parent2 = VariantAccess.get(other);
		if (level.getRandom().nextInt(10) < 4) {
			Identifier special = AxolotlVariantManager.getBreed(parent1, parent2, level.getRandom());
			if (special != null) {
				VariantAccess.set(child, special);
			}
		}
	}

}
