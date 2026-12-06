package de.kxmischesdomi.more_axolotl.common;

import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static de.kxmischesdomi.more_axolotl.common.CustomAxolotlVariant.*;

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
public final class AxolotlVariantManager {

	public static final Identifier LUCY = Identifier.fromNamespaceAndPath("minecraft", "lucy");
	public static final Identifier WILD = Identifier.fromNamespaceAndPath("minecraft", "wild");
	public static final Identifier GOLD = Identifier.fromNamespaceAndPath("minecraft", "gold");
	public static final Identifier CYAN = Identifier.fromNamespaceAndPath("minecraft", "cyan");
	public static final Identifier BLUE = Identifier.fromNamespaceAndPath("minecraft", "blue");
	public static final List<Identifier> VANILLA = List.of(LUCY, WILD, GOLD, CYAN, BLUE);

	// Variants obtainable by breeding a specific pair with each other
	private static final Map<Set<Identifier>, List<Identifier>> BREEDS = Map.of(
		Set.of(GOLD, BLACK.id()), List.of(ENIGMA.id()),
		Set.of(LUCY, WILD), List.of(CHIMERA.id()),
		Set.of(ALBINO.id(), BLACK.id()), List.of(FIREFLY.id(), PIEBALD.id(), FIREFLY_INVERTED.id()),
		Set.of(LAPIS.id(), LUCY), List.of(MOSAIC_WILD.id(), MOSAIC_BLACK.id())
	);

	// Variants obtainable by renaming an axolotl
	private static final Map<String, Identifier> NAME_VARIANTS = Map.of(
		"skelotl", SKELETON.id(),
		"drownelotl", DROWNED.id()
	);

	private static final Set<Identifier> SPECIAL = special();

	private AxolotlVariantManager() {
	}

	private static Set<Identifier> special() {
		Set<Identifier> special = new HashSet<>(NAME_VARIANTS.values());
		BREEDS.values().forEach(special::addAll);
		return special;
	}

	public static Identifier getBreed(Identifier parent1, Identifier parent2, RandomSource random) {
		if (parent1.equals(parent2)) {
			return null;
		}
		List<Identifier> children = BREEDS.get(Set.of(parent1, parent2));
		if (children == null) {
			return null;
		}
		return children.get(random.nextInt(children.size()));
	}

	public static Identifier nameVariant(String name) {
		return NAME_VARIANTS.get(name.toLowerCase(Locale.ROOT));
	}

	// The rare variants a breeding can roll; the ones with their own way to get them are left out
	public static List<Identifier> rareBreeds(Collection<Identifier> rareVariants) {
		return rareVariants.stream().filter(id -> !SPECIAL.contains(id)).sorted().collect(Collectors.toList());
	}

	public static boolean isMoreAxolotl(Identifier id, CustomAxolotlVariant... variants) {
		for (CustomAxolotlVariant variant : variants) {
			if (variant.id().equals(id)) {
				return true;
			}
		}
		return false;
	}

}
