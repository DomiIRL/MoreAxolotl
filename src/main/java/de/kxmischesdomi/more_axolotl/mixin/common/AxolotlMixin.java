package de.kxmischesdomi.more_axolotl.mixin.common;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import de.kxmischesdomi.more_axolotl.common.AxolotlAccessor;
import de.kxmischesdomi.more_axolotl.common.AxolotlVariantManager;
import de.kxmischesdomi.more_axolotl.common.CustomAxolotlVariant;
import de.kxmischesdomi.more_axolotl.common.VariantAccess;
import de.kxmischesdomi.more_axolotl.util.Tags;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >=1.21.6 {
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
//?}
//? if >=1.20.5 {
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
//?}
//? if >=1.21 {
import de.kxmischesdomi.more_axolotl.util.Ids;
import net.minecraft.resources.Identifier;
//?} else {
/*import java.util.UUID;
import net.minecraft.world.entity.Entity;
*///?}

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
@Mixin(Axolotl.class)
public abstract class AxolotlMixin extends Animal implements AxolotlAccessor {

	// MavAPI 2 takes over every INT entity data Axolotl defines in its static init, so the mouth ticks are a BYTE
	@Unique private static final EntityDataAccessor<Boolean> HAS_LEAF = SynchedEntityData.defineId(Axolotl.class, EntityDataSerializers.BOOLEAN);
	@Unique private static final EntityDataAccessor<Float> LEAF_DURABILITY = SynchedEntityData.defineId(Axolotl.class, EntityDataSerializers.FLOAT);
	@Unique private static final EntityDataAccessor<Byte> MOUTH_OPEN_TICKS = SynchedEntityData.defineId(Axolotl.class, EntityDataSerializers.BYTE);

	//? if >=1.21 {
	@Unique private static final Identifier LEAF_ARMOR = Ids.of(MoreAxolotl.NAMESPACE, "leaf_armor");
	//?} else {
	/*@Unique private static final UUID LEAF_ARMOR = UUID.fromString("0b66fd1e-2b86-11ec-8d3d-0242ac130003");
	*///?}

	@Unique private int guiAge = 0;

	protected AxolotlMixin(EntityType<? extends Animal> entityType, Level level) {
		super(entityType, level);
	}

	//? if >=1.20.5 {
	@Inject(method = "defineSynchedData", at = @At("TAIL"))
	private void moreAxolotl$defineSynchedData(SynchedEntityData.Builder builder, CallbackInfo ci) {
		builder.define(HAS_LEAF, false);
		builder.define(LEAF_DURABILITY, 0f);
		builder.define(MOUTH_OPEN_TICKS, (byte) 0);
	}
	//?} else {
	/*@Inject(method = "defineSynchedData", at = @At("TAIL"))
	private void moreAxolotl$defineSynchedData(CallbackInfo ci) {
		this.entityData.define(HAS_LEAF, false);
		this.entityData.define(LEAF_DURABILITY, 0f);
		this.entityData.define(MOUTH_OPEN_TICKS, (byte) 0);
	}
	*///?}

	//? if >=1.21.6 {
	@Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
	private void moreAxolotl$addAdditionalSaveData(ValueOutput output, CallbackInfo ci) {
		output.putBoolean("HasLeaf", hasLeaf());
		output.putFloat("LeafDurability", getLeafDurability());
	}

	@Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
	private void moreAxolotl$readAdditionalSaveData(ValueInput input, CallbackInfo ci) {
		readLeaf(input.getBooleanOr("HasLeaf", false), input.getFloatOr("LeafDurability", 0));
	}
	//?} else {
	/*@Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
	private void moreAxolotl$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
		writeLeaf(tag);
	}

	@Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
	private void moreAxolotl$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
		readLeaf(Tags.getBoolean(tag, "HasLeaf"), Tags.getFloat(tag, "LeafDurability"));
	}
	*///?}

	@Inject(method = "saveToBucketTag", at = @At("TAIL"))
	private void moreAxolotl$saveToBucketTag(ItemStack stack, CallbackInfo ci) {
		//? if >=1.20.5 {
		CustomData.update(DataComponents.BUCKET_ENTITY_DATA, stack, this::writeLeaf);
		//?} else {
		/*writeLeaf(stack.getOrCreateTag());
		*///?}
	}

	@Inject(method = "loadFromBucketTag", at = @At("TAIL"))
	private void moreAxolotl$loadFromBucketTag(CompoundTag tag, CallbackInfo ci) {
		readLeaf(Tags.getBoolean(tag, "HasLeaf"), Tags.getFloat(tag, "LeafDurability"));
	}

	@Unique
	private void writeLeaf(CompoundTag tag) {
		tag.putBoolean("HasLeaf", hasLeaf());
		tag.putFloat("LeafDurability", getLeafDurability());
	}

	@Unique
	private void readLeaf(boolean leaf, float durability) {
		this.entityData.set(HAS_LEAF, leaf);
		this.entityData.set(LEAF_DURABILITY, durability);
		updateLeafArmor();
	}

	@Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
	private void moreAxolotl$mobInteract(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
		ItemStack stack = player.getItemInHand(hand);
		if (stack.is(Items.BIG_DRIPLEAF) && !hasLeaf()) {
			setLeaf(true);
			if (!player.getAbilities().instabuild) {
				stack.shrink(1);
			}
			cir.setReturnValue(InteractionResult.SUCCESS);
		} else if (stack.is(Items.BONE_MEAL) && hasLeaf() && getLeafDurability() <= 10) {
			setLeafDurability(getLeafDurability() + 5);
			if (!player.getAbilities().instabuild) {
				stack.shrink(1);
			}
			cir.setReturnValue(InteractionResult.SUCCESS);
		}
	}

	@Inject(method = "baseTick", at = @At("HEAD"))
	private void moreAxolotl$baseTick(CallbackInfo ci) {
		if (!this.level().isClientSide() && getMouthOpenTicks() > 0) {
			setMouthOpenTicks(getMouthOpenTicks() - 1);
		}
		if (this.level().isClientSide() && this.random.nextInt(7) == 0
			&& AxolotlVariantManager.isMoreAxolotl(VariantAccess.get((Axolotl) (Object) this), CustomAxolotlVariant.GLOW)) {
			this.level().addParticle(ParticleTypes.GLOW, this.getRandomX(0.6), this.getRandomY(), this.getRandomZ(0.6), 0.0, 0.0, 0.0);
		}
	}

	// From 1.21 Axolotl no longer overrides doHurtTarget, Mob.doHurtTarget calls playAttackSound on a hit
	//? if >=1.21 {
	@Inject(method = "playAttackSound", at = @At("HEAD"))
	private void moreAxolotl$openMouthOnAttack(CallbackInfo ci) {
		setMouthOpenTicks(Math.max(getMouthOpenTicks(), 10));
	}
	//?} else {
	/*@Inject(method = "doHurtTarget", at = @At("HEAD"))
	private void moreAxolotl$openMouthOnAttack(Entity target, CallbackInfoReturnable<Boolean> cir) {
		setMouthOpenTicks(Math.max(getMouthOpenTicks(), 10));
	}
	*///?}

	@Inject(method = "usePlayerItem", at = @At("HEAD"), cancellable = true)
	private void moreAxolotl$usePlayerItem(Player player, InteractionHand hand, ItemStack stack, CallbackInfo ci) {
		if (stack.is(Items.TROPICAL_FISH_BUCKET) && player.getAbilities().instabuild) {
			ci.cancel();
		}
	}

	@Override
	public void setInLove(@Nullable Player player) {
		setMouthOpenTicks(10);
		super.setInLove(player);
	}

	// Public because Fabric API widens it
	@Override
	public void hurtArmor(DamageSource source, float amount) {
		if (hasLeaf()) {
			setLeafDurability(getLeafDurability() - amount);
		}
		super.hurtArmor(source, amount);
	}

	@Override
	public void setLeaf(boolean leaf) {
		this.entityData.set(HAS_LEAF, leaf);
		setLeafDurability(leaf ? 15 : 0);
		updateLeafArmor();
	}

	@Unique
	private void updateLeafArmor() {
		if (this.level().isClientSide()) {
			return;
		}
		AttributeInstance armor = this.getAttribute(Attributes.ARMOR);
		if (armor == null) {
			return;
		}
		armor.removeModifier(LEAF_ARMOR);
		if (hasLeaf()) {
			//? if >=1.21 {
			armor.addTransientModifier(new AttributeModifier(LEAF_ARMOR, 15, AttributeModifier.Operation.ADD_VALUE));
			//?} else if >=1.20.5 {
			/*armor.addTransientModifier(new AttributeModifier(LEAF_ARMOR, "Axolotl armor bonus", 15, AttributeModifier.Operation.ADD_VALUE));
			*///?} else {
			/*armor.addTransientModifier(new AttributeModifier(LEAF_ARMOR, "Axolotl armor bonus", 15, AttributeModifier.Operation.ADDITION));
			*///?}
		}
	}

	@Override
	public boolean hasLeaf() {
		return this.entityData.get(HAS_LEAF);
	}

	@Override
	public float getLeafDurability() {
		return this.entityData.get(LEAF_DURABILITY);
	}

	@Override
	public void setLeafDurability(float durability) {
		this.entityData.set(LEAF_DURABILITY, durability);
		if (hasLeaf() && durability < 0) {
			setLeaf(false);
			this.playSound(SoundEvents.ITEM_BREAK/*? if >=1.21.5 {*/.value()/*?}*/, 0.5F, 1F);
		}
	}

	@Override
	public int getMouthOpenTicks() {
		return this.entityData.get(MOUTH_OPEN_TICKS);
	}

	@Override
	public void setMouthOpenTicks(int ticks) {
		this.entityData.set(MOUTH_OPEN_TICKS, (byte) ticks);
	}

	@Override
	public int getGuiAge() {
		return guiAge;
	}

	@Override
	public void setGuiAge(int guiAge) {
		this.guiAge = guiAge;
	}

}
