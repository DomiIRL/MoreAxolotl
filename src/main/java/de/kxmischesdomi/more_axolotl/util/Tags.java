package de.kxmischesdomi.more_axolotl.util;

import net.minecraft.nbt.CompoundTag;

// CompoundTag getters return Optionals from 1.21.5
public final class Tags {

	private Tags() {
	}

	public static boolean getBoolean(CompoundTag tag, String key) {
		//? if >=1.21.5 {
		return tag.getBooleanOr(key, false);
		//?} else {
		/*return tag.getBoolean(key);
		*///?}
	}

	public static float getFloat(CompoundTag tag, String key) {
		//? if >=1.21.5 {
		return tag.getFloatOr(key, 0);
		//?} else {
		/*return tag.getFloat(key);
		*///?}
	}

}
