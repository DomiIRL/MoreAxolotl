package de.kxmischesdomi.more_axolotl.common;

import io.github.akashiikun.mavapi.api.v2.AxolotlVariant;
import io.github.akashiikun.mavapi.api.v2.AxolotlVariants;
import io.github.akashiikun.mavapi.api.v2.MavApiRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.animal.axolotl.Axolotl;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class VariantAccess {

	private VariantAccess() {
	}

	public static Identifier get(Axolotl axolotl) {
		return id(AxolotlVariants.getVariant(axolotl));
	}

	public static void set(Axolotl axolotl, Identifier id) {
		holder(axolotl.registryAccess(), id).ifPresent(holder -> AxolotlVariants.setVariant(axolotl, holder));
	}

	public static boolean isRare(RegistryAccess access, Identifier id) {
		return holder(access, id).map(holder -> holder.value().rare()).orElse(false);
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

	private static Stream<Identifier> ids(RegistryAccess access) {
		//? if >=1.21.2 {
		return access.lookupOrThrow(MavApiRegistries.AXOLOTL_VARIANT).listElements().map(VariantAccess::id);
		//?} else {
		/*return access.registryOrThrow(MavApiRegistries.AXOLOTL_VARIANT).holders().map(VariantAccess::id);
		*///?}
	}

	private static Optional<? extends Holder<AxolotlVariant>> holder(RegistryAccess access, Identifier id) {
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

}
