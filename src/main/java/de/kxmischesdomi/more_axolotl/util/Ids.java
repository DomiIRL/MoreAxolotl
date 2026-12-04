package de.kxmischesdomi.more_axolotl.util;

import net.minecraft.resources.Identifier;

public final class Ids {

	private Ids() {
	}

	public static Identifier of(String namespace, String path) {
		//? if >=1.21 {
		return Identifier.fromNamespaceAndPath(namespace, path);
		//?} else {
		/*return new Identifier(namespace, path);
		*///?}
	}

	public static Identifier parse(String id) {
		//? if >=1.21 {
		return Identifier.parse(id);
		//?} else {
		/*return new Identifier(id);
		*///?}
	}

}
