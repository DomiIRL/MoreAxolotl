package de.kxmischesdomi.more_axolotl.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
//? if >=1.21.2 {
import net.minecraft.world.InteractionResult;
//?} else {
/*import net.minecraft.world.InteractionResultHolder;
*///?}
//? if >=1.21.5 {
import net.minecraft.world.item.component.TooltipDisplay;
import java.util.function.Consumer;
//?} else {
/*import java.util.List;
*///?}

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
public class AxolotlCatalogItem extends Item {

	// Set by the client entrypoint; the server never opens the screen
	public static java.util.function.Consumer<Player> openCatalogAction = player -> {};

	public AxolotlCatalogItem(Properties properties) {
		super(properties);
	}

	//? if >=1.21.2 {
	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (level.isClientSide()) {
			openCatalogAction.accept(player);
		}
		return InteractionResult.PASS;
	}
	//?} else {
	/*@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		if (level.isClientSide()) {
			openCatalogAction.accept(player);
		}
		return InteractionResultHolder.pass(player.getItemInHand(hand));
	}
	*///?}

	//? if >=1.21.5 {
	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
		tooltip.accept(tooltipLine());
	}
	//?} else if >=1.20.5 {
	/*@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
		tooltip.add(tooltipLine());
	}
	*///?} else {
	/*@Override
	public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
		tooltip.add(tooltipLine());
	}
	*///?}

	private static Component tooltipLine() {
		return Component.translatable("item.more-axolotl.axolotl_catalog.tooltip").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
	}

}
