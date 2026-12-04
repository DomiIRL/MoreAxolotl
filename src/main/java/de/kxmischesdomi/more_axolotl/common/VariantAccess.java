package de.kxmischesdomi.more_axolotl.common;

import de.kxmischesdomi.more_axolotl.util.Ids;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.axolotl.Axolotl;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//? if mav2 {
import io.github.akashiikun.mavapi.api.v2.AxolotlVariant;
import io.github.akashiikun.mavapi.api.v2.AxolotlVariants;
import io.github.akashiikun.mavapi.api.v2.MavApiRegistries;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
//?} else {
/*import de.kxmischesdomi.more_axolotl.mixin.common.AxolotlInvoker;
import de.kxmischesdomi.more_axolotl.mixin.common.AxolotlVariantAccessor;
*///?}

// MoreAxolotl works on variant ids; this is the one place that knows how MavAPI stores them.
// MavAPI 1 extends the vanilla Axolotl.Variant enum, MavAPI 2 keeps a datapack registry of its own.
public final class VariantAccess {

	private VariantAccess() {
	}

	public static Identifier get(Axolotl axolotl) {
		//? if mav2 {
		return id(AxolotlVariants.getVariant(axolotl));
		//?} else {
		/*return id(axolotl.getVariant());
		*///?}
	}

	public static void set(Axolotl axolotl, Identifier id) {
		//? if mav2 {
		holder(axolotl.registryAccess(), id).ifPresent(holder -> AxolotlVariants.setVariant(axolotl, holder));
		//?} else {
		/*Axolotl.Variant variant = variant(id);
		if (variant != null) {
			((AxolotlInvoker) axolotl).moreAxolotl$setVariant(variant);
		}
		*///?}
	}

	public static boolean isRare(RegistryAccess access, Identifier id) {
		//? if mav2 {
		return holder(access, id).map(holder -> holder.value().rare()).orElse(false);
		//?} else {
		/*Axolotl.Variant variant = variant(id);
		return variant != null && !((AxolotlVariantAccessor) (Object) variant).isCommon();
		*///?}
	}

	// Vanilla variants first, then MoreAxolotl's in catalog order, then those of other mods
	public static List<Identifier> all(RegistryAccess access) {
		List<CustomAxolotlVariant> own = List.of(CustomAxolotlVariant.values());
		Comparator<Identifier> order = Comparator
			.comparingInt((Identifier id) -> AxolotlVariantManager.VANILLA.contains(id) ? 0 : own.stream().anyMatch(v -> v.id().equals(id)) ? 1 : 2)
			.thenComparingInt(id -> AxolotlVariantManager.VANILLA.indexOf(id))
			.thenComparingInt(id -> own.stream().filter(v -> v.id().equals(id)).findFirst().map(Enum::ordinal).orElse(0))
			.thenComparing(Identifier::toString);
		return ids(access).sorted(order).collect(Collectors.toList());
	}

	public static List<Identifier> rare(RegistryAccess access) {
		return ids(access).filter(id -> isRare(access, id)).collect(Collectors.toList());
	}

	//? if mav2 {
	private static Stream<Identifier> ids(RegistryAccess access) {
		//? if >=1.21.2 {
		return access.lookupOrThrow(MavApiRegistries.AXOLOTL_VARIANT).listElements().map(VariantAccess::id);
		//?} else {
		/*return access.registryOrThrow(MavApiRegistries.AXOLOTL_VARIANT).holders().map(VariantAccess::id);
		*///?}
	}

	private static java.util.Optional<? extends Holder<AxolotlVariant>> holder(RegistryAccess access, Identifier id) {
		ResourceKey<AxolotlVariant> key = ResourceKey.create(MavApiRegistries.AXOLOTL_VARIANT, id);
		//? if >=1.21.2 {
		return access.lookupOrThrow(MavApiRegistries.AXOLOTL_VARIANT).get(key);
		//?} else {
		/*return access.registryOrThrow(MavApiRegistries.AXOLOTL_VARIANT).getHolder(key);
		*///?}
	}

	private static Identifier id(Holder<AxolotlVariant> holder) {
		//? if >=1.21.11 {
		return holder.unwrapKey().orElseThrow().identifier();
		//?} else {
		/*return holder.unwrapKey().orElseThrow().location();
		*///?}
	}
	//?} else {
	/*private static Stream<Identifier> ids(RegistryAccess access) {
		return variants().map(VariantAccess::id);
	}

	private static Stream<Axolotl.Variant> variants() {
		//? if <1.19 {
		/^return Stream.of(AxolotlVariantAccessor.moreAxolotl$byId()).filter(java.util.Objects::nonNull);
		^///?} else {
		return Stream.of(Axolotl.Variant.values());
		//?}
	}

	public static Axolotl.Variant variant(Identifier id) {
		return variants().filter(variant -> id(variant).equals(id)).findFirst().orElse(null);
	}

	// MavAPI 1 names its variants by their full id, vanilla ones keep their bare name
	private static Identifier id(Axolotl.Variant variant) {
		return Ids.parse(((AxolotlVariantAccessor) (Object) variant).moreAxolotl$name());
	}
	*///?}

}
