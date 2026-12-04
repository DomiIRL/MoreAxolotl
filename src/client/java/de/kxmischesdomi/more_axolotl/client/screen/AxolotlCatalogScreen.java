package de.kxmischesdomi.more_axolotl.client.screen;

import de.kxmischesdomi.more_axolotl.MoreAxolotl;
import de.kxmischesdomi.more_axolotl.common.VariantAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.PageButton;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
//? if >=26.2 {
import net.minecraft.world.entity.EntityTypes;
//?} else {
/*import net.minecraft.world.entity.EntityType;
*///?}
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
//? if >=1.21.9 {
import net.minecraft.client.input.MouseButtonEvent;
//?}
//? if >=1.21.6 {
import net.minecraft.client.renderer.RenderPipelines;
//?} else if >=1.21.2 {
/*import net.minecraft.client.renderer.RenderType;
*///?}
//? if <1.20 {
/*import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiComponent;
*///?}

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * @author KxmischesDomi | https://github.com/kxmischesdomi
 * @since 1.0
 */
public class AxolotlCatalogScreen extends Screen {

	private static final Identifier CATALOG = MoreAxolotl.id("textures/gui/catalog.png");
	private static final int UI_WIDTH = 424;
	private static final int UI_HEIGHT = 182;
	private static final int BOOK_WIDTH = 264;
	private static final int FRAME_WIDTH = 103;
	private static final int FRAME_HEIGHT = 45;
	private static final int TEXT_COLOR = 0xFF000000;

	private final Level level;
	private final List<Identifier> variantIds;
	private final List<Page> pages = new ArrayList<>();
	private final int lastPage;
	private int page;

	private PageButton nextPageButton;
	private PageButton previousPageButton;
	private Identifier hoveredSummonButton;

	private record Page(Identifier variant, Axolotl axolotl, ItemStack bucket) {
	}

	public AxolotlCatalogScreen(Level level) {
		super(Component.empty());
		this.level = level;
		this.variantIds = VariantAccess.all(level.registryAccess());
		this.lastPage = Math.max(0, (variantIds.size() + 1) / 2 - 1);
		loadPage();
	}

	public List<Axolotl> visibleAxolotls() {
		return pages.stream().map(Page::axolotl).toList();
	}

	@Override
	protected void init() {
		//? if >=1.19.3 {
		this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
			.bounds(this.width / 2 - 100, this.height / 2 + 100, 200, 20).build());
		//?} else {
		/*this.addRenderableWidget(new Button(this.width / 2 - 100, this.height / 2 + 100, 200, 20, CommonComponents.GUI_DONE, button -> this.onClose()));
		*///?}
		int x = this.width / 2;
		int y = this.height / 2;
		this.nextPageButton = this.addRenderableWidget(new PageButton(x + 105, y + 65, true, button -> setPage(page + 1), true));
		this.previousPageButton = this.addRenderableWidget(new PageButton(x - 130, y + 65, false, button -> setPage(page - 1), true));
		updatePageButtons();
	}

	// The book goes under the widgets: from 1.20.2 Screen.render draws the background itself, before them
	//? if >=26.1 {
	@Override
	public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
		super.extractBackground(graphics, mouseX, mouseY, delta);
		blitBook(graphics);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
		super.extractRenderState(graphics, mouseX, mouseY, delta);
		renderPages(graphics, mouseX, mouseY);
	}
	//?} else if >=1.20.2 {
	/*@Override
	public void renderBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
		super.renderBackground(graphics, mouseX, mouseY, delta);
		blitBook(graphics);
	}

	@Override
	public void render(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
		super.render(graphics, mouseX, mouseY, delta);
		renderPages(graphics, mouseX, mouseY);
	}
	*///?} else if >=1.20 {
	/*@Override
	public void render(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
		this.renderBackground(graphics);
		blitBook(graphics);
		super.render(graphics, mouseX, mouseY, delta);
		renderPages(graphics, mouseX, mouseY);
	}
	*///?} else {
	/*@Override
	public void render(PoseStack poseStack, int mouseX, int mouseY, float delta) {
		GuiGraphicsExtractor graphics = new GuiGraphicsExtractor(poseStack);
		this.renderBackground(poseStack);
		blitBook(graphics);
		super.render(poseStack, mouseX, mouseY, delta);
		renderPages(graphics, mouseX, mouseY);
	}
	*///?}

	private void renderPages(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
		int frameCenterY = 46 + (this.height - UI_HEIGHT) / 2;
		int xOffset = -BOOK_WIDTH / 4;
		Component tooltip = null;
		hoveredSummonButton = null;

		for (Page entry : pages) {
			int pageCenterX = this.width / 2 + xOffset;
			xOffset = -xOffset;
			Identifier id = entry.variant();

			int size = 50;
			entity(graphics, pageCenterX - 8, frameCenterY + size / 6, size, entry.axolotl());

			int itemsX = pageCenterX + FRAME_WIDTH / 2 - 16;
			int itemsY = frameCenterY + FRAME_HEIGHT / 2 - 16;
			item(graphics, entry.bucket(), itemsX, itemsY);
			itemsY -= 18;

			LocalPlayer player = Minecraft.getInstance().player;
			if (player != null && player.isCreative()) {
				item(graphics, new ItemStack(Items.COMMAND_BLOCK), itemsX, itemsY);
				if (mouseX >= itemsX && mouseX <= itemsX + 16 && mouseY >= itemsY && mouseY <= itemsY + 16) {
					tooltip = Component.literal("Summon");
					hoveredSummonButton = id;
				}
			}

			text(graphics, title(id), pageCenterX, frameCenterY + FRAME_HEIGHT / 2 - this.font.lineHeight, 1, true);

			float scale = 0.7f;
			int y = frameCenterY + FRAME_HEIGHT / 2 + this.font.lineHeight;
			for (String line : descriptionLines(id)) {
				text(graphics, Component.literal(line), pageCenterX - FRAME_WIDTH / 2 - 5, y, scale, false);
				y += (int) (10 * scale);
			}
		}

		if (tooltip != null) {
			tooltip(graphics, tooltip, mouseX, mouseY);
		}
	}

	private static Component title(Identifier id) {
		String key = "mavapi.variant." + id.getNamespace() + "." + id.getPath();
		if (Language.getInstance().has(key)) {
			return Component.translatable(key);
		}
		String name = id.getPath().replace("_", "");
		return Component.literal(name.substring(0, 1).toUpperCase(Locale.ROOT) + name.substring(1));
	}

	private static String[] descriptionLines(Identifier id) {
		String key = "more-axolotl.desc." + id.getNamespace() + "." + id.getPath();
		if (!Language.getInstance().has(key)) {
			return new String[] {I18n.get("more-axolotl.no-desc")};
		}
		return I18n.get(key).split("\n");
	}

	//? if >=1.21.9 {
	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
		summonHovered();
		return super.mouseClicked(event, doubleClick);
	}
	//?} else {
	/*@Override
	public boolean mouseClicked(double mouseX, double mouseY, int button) {
		summonHovered();
		return super.mouseClicked(mouseX, mouseY, button);
	}
	*///?}

	private void summonHovered() {
		LocalPlayer player = Minecraft.getInstance().player;
		if (hoveredSummonButton == null || player == null || !player.isCreative()) {
			return;
		}
		//? if mav2 {
		String command = "summon minecraft:axolotl ~ ~ ~ {variant:\"" + hoveredSummonButton + "\"}";
		//?} else {
		/*String command = "summon minecraft:axolotl ~ ~ ~ {Variant:\"" + hoveredSummonButton + "\"}";
		*///?}
		//? if >=1.19.3 {
		player.connection.sendCommand(command);
		//?} else if >=1.19 {
		/*player.commandUnsigned(command);
		*///?} else {
		/*player.chat("/" + command);
		*///?}
	}

	private void updatePageButtons() {
		this.nextPageButton.visible = page < lastPage;
		this.previousPageButton.visible = page > 0;
	}

	private void setPage(int newPage) {
		page = Math.max(0, Math.min(lastPage, newPage));
		loadPage();
		updatePageButtons();
	}

	private void loadPage() {
		pages.clear();
		for (int i = page * 2; i < Math.min(page * 2 + 2, variantIds.size()); i++) {
			Identifier id = variantIds.get(i);
			//? if >=26.2 {
			Axolotl axolotl = new Axolotl(EntityTypes.AXOLOTL, level);
			//?} else {
			/*Axolotl axolotl = new Axolotl(EntityType.AXOLOTL, level);
			*///?}
			// 26.3 refuses to render an entity without an id; negative ones never clash with the level's
			axolotl.setId(-1000 - i);
			VariantAccess.set(axolotl, id);
			axolotl.setNoAi(true);
			axolotl.setOnGround(true);
			ItemStack bucket = new ItemStack(Items.AXOLOTL_BUCKET);
			axolotl.saveToBucketTag(bucket);
			pages.add(new Page(id, axolotl, bucket));
		}
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	private void blitBook(GuiGraphicsExtractor graphics) {
		int x = (this.width - UI_WIDTH) / 2;
		int y = (this.height - UI_HEIGHT) / 2;
		//? if >=1.21.6 {
		graphics.blit(RenderPipelines.GUI_TEXTURED, CATALOG, x, y, 0, 0, UI_WIDTH, UI_HEIGHT, UI_WIDTH, UI_HEIGHT);
		//?} else if >=1.21.2 {
		/*graphics.blit(RenderType::guiTextured, CATALOG, x, y, 0, 0, UI_WIDTH, UI_HEIGHT, UI_WIDTH, UI_HEIGHT);
		*///?} else if >=1.20 {
		/*graphics.blit(CATALOG, x, y, 0, 0, UI_WIDTH, UI_HEIGHT, UI_WIDTH, UI_HEIGHT);
		*///?} else {
		/*RenderSystem.setShaderTexture(0, CATALOG);
		RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
		GuiComponent.blit(graphics.pose(), x, y, 0, 0, UI_WIDTH, UI_HEIGHT, UI_WIDTH, UI_HEIGHT);
		*///?}
	}

	// Draws ignoring the scale for the position
	private void text(GuiGraphicsExtractor graphics, Component text, int x, int y, float scale, boolean centered) {
		if (centered) {
			x -= this.font.width(text) / 2;
		}
		int scaledX = (int) (x / scale);
		int scaledY = (int) (y / scale);
		//? if >=1.21.6 {
		graphics.pose().pushMatrix();
		graphics.pose().scale(scale, scale);
		//?} else {
		/*graphics.pose().pushPose();
		graphics.pose().scale(scale, scale, scale);
		*///?}
		//? if >=26.1 {
		graphics.text(this.font, text, scaledX, scaledY, TEXT_COLOR, false);
		//?} else if >=1.20 {
		/*graphics.drawString(this.font, text, scaledX, scaledY, TEXT_COLOR, false);
		*///?} else {
		/*this.font.draw(graphics.pose(), text, scaledX, scaledY, TEXT_COLOR);
		*///?}
		//? if >=1.21.6 {
		graphics.pose().popMatrix();
		//?} else {
		/*graphics.pose().popPose();
		*///?}
	}

	private void item(GuiGraphicsExtractor graphics, ItemStack stack, int x, int y) {
		//? if >=26.1 {
		graphics.fakeItem(stack, x, y);
		//?} else if >=1.20 {
		/*graphics.renderFakeItem(stack, x, y);
		*///?} else if >=1.19.4 {
		/*this.itemRenderer.renderGuiItem(graphics.pose(), stack, x, y);
		*///?} else {
		/*this.itemRenderer.renderGuiItem(stack, x, y);
		*///?}
	}

	private void tooltip(GuiGraphicsExtractor graphics, Component text, int mouseX, int mouseY) {
		//? if >=1.21.6 {
		graphics.setTooltipForNextFrame(this.font, text, mouseX, mouseY);
		//?} else if >=1.20 {
		/*graphics.renderTooltip(this.font, text, mouseX, mouseY);
		*///?} else {
		/*this.renderTooltip(graphics.pose(), text, mouseX, mouseY);
		*///?}
	}

	// Feet at x, y, looking as if the mouse were 60 px right and 40 px below its eyes, like the original catalog
	private static void entity(GuiGraphicsExtractor graphics, int x, int y, int size, LivingEntity entity) {
		//? if >=1.20.2 {
		int top = y - size;
		int bottom = y + size / 3;
		float lookX = x + 60;
		float lookY = (top + bottom) / 2f + 40;
		//?}
		//? if >=26.1 {
		InventoryScreen.extractEntityInInventoryFollowsMouse(graphics, x - size, top, x + size, bottom, size, 0.0625f, lookX, lookY, entity);
		//?} else if >=1.20.2 {
		/*InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, x - size, top, x + size, bottom, size, 0.0625f, lookX, lookY, entity);
		*///?} else if >=1.20 {
		/*InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, x, y, size, -60, -40, entity);
		*///?} else if >=1.19.4 {
		/*InventoryScreen.renderEntityInInventoryFollowsMouse(graphics.pose(), x, y, size, -60, -40, entity);
		*///?} else {
		/*InventoryScreen.renderEntityInInventory(x, y, size, -60, -40, entity);
		*///?}
	}

}
