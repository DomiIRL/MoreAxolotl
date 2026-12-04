package de.kxmischesdomi.more_axolotl.client;

import net.minecraft.world.item.DyeColor;

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
public final class RainbowRendering {

	private static final int TICKS_PER_COLOR = 25;

	private RainbowRendering() {
	}

	// Fades through the dye colors like a jeb_ sheep, as opaque ARGB
	public static int color(int age) {
		int step = age / TICKS_PER_COLOR;
		int colors = DyeColor.values().length;
		int from = diffuse(DyeColor.byId(step % colors));
		int to = diffuse(DyeColor.byId((step + 1) % colors));
		float progress = (float) (age % TICKS_PER_COLOR) / TICKS_PER_COLOR;
		int red = lerp(progress, from >> 16 & 0xFF, to >> 16 & 0xFF);
		int green = lerp(progress, from >> 8 & 0xFF, to >> 8 & 0xFF);
		int blue = lerp(progress, from & 0xFF, to & 0xFF);
		return 0xFF000000 | red << 16 | green << 8 | blue;
	}

	private static int lerp(float progress, int from, int to) {
		return Math.round(from * (1 - progress) + to * progress);
	}

	private static int diffuse(DyeColor color) {
		//? if >=1.21 {
		return color.getTextureDiffuseColor();
		//?} else {
		/*float[] rgb = color.getTextureDiffuseColors();
		return (int) (rgb[0] * 255) << 16 | (int) (rgb[1] * 255) << 8 | (int) (rgb[2] * 255);
		*///?}
	}

}
