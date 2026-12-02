package lain.mods.cos.impl.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.impl.network.ModPayloads;
import lain.mods.cos.impl.network.payload.PayloadSetSkinArmor;
import lain.mods.cos.init.ModConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;

public class GuiCosArmorInventory extends EffectRenderingInventoryScreen<ContainerCosArmor> implements RecipeUpdateListener {
    public static final ResourceLocation INVENTORY = new ResourceLocation("minecraft", "textures/gui/container/inventory.png");
    public static final ResourceLocation SLOT = new ResourceLocation(ModConstants.MODID, "textures/gui/sprites/container/slot.png");
    public static final ResourceLocation RECIPE_BUTTON_TEXTURE = new ResourceLocation("minecraft", "textures/gui/recipe_button.png");

    public static final ResourceLocation COSARMOR_BUTTON = new ResourceLocation(ModConstants.MODID, "textures/gui/cosarmor_button.png");
    public static final ResourceLocation COSARMOR_BUTTON_BLANK = new ResourceLocation(ModConstants.MODID, "textures/gui/cosarmor_button_blank.png");

    public static final ResourceLocation COSARMOR_TOGGLE_BUTTON = new ResourceLocation(ModConstants.MODID, "textures/gui/cosarmor_toggle_button.png");
    public static final ResourceLocation COSARMOR_TOGGLE_BUTTON_BLANK = new ResourceLocation(ModConstants.MODID, "textures/gui/cosarmor_toggle_button_blank.png");

    private final RecipeBookComponent recipeBook = new RecipeBookComponent() {
        @Override
        public boolean isVisible() {
            return super.isVisible() && !ModConfigs.CosArmorDisableRecipeBook.get();
        }

        @Override
        public void setVisible(boolean visible) {
            super.setVisible(!super.isVisible());
        }
    };

    private final Minecraft mc = Minecraft.getInstance();
    public float oldMouseX;
    public float oldMouseY;
    private boolean useMousePos;
    private boolean buttonClicked;
    private boolean widthTooNarrow;

    public GuiCosArmorInventory(ContainerCosArmor container, Inventory invPlayer, Component displayName) {
        super(container, invPlayer, new TranslatableComponent("container.crafting"));
        titleLabelX = 97;

        smoothTransition();
    }

    @Override
    protected void renderLabels(PoseStack graphics, int mouseX, int mouseY) {
        font.draw(graphics, title, titleLabelX, titleLabelY, ModConfigs.CosArmorCraftingTextColor.get() | 0xFF000000);
    }

    @Override
    public void render(PoseStack graphics, int mouseX, int mouseY, float partialTicks) {
        renderBackground(graphics);
        if (recipeBook.isVisible() && widthTooNarrow) {
            renderBackground(graphics);
            recipeBook.render(graphics, mouseX, mouseY, partialTicks);
        } else {
            recipeBook.render(graphics, mouseX, mouseY, partialTicks);
            super.render(graphics, mouseX, mouseY, partialTicks);
            recipeBook.renderGhostRecipe(graphics, leftPos, topPos, false, partialTicks);
        }

        renderTooltip(graphics, mouseX, mouseY);
        recipeBook.renderTooltip(graphics, leftPos, topPos, mouseX, mouseY);
        oldMouseX = (float) mouseX;
        oldMouseY = (float) mouseY;
    }

    @Override
    protected void renderBg(PoseStack graphics, float partialTicks, int mouseX, int mouseY) {
        int i = leftPos;
        int j = topPos;
        blit(graphics, INVENTORY, i, j, 0, 0, imageWidth, imageHeight, 256, 256);
        for (int k = 0; k < 4; k++) {
            int slotXPosition = i + 97 + k * 18;
            int slotYPosition = j + 61;

            if (ModConfigs.CosArmorVerticalSlots.get()) {
                slotXPosition = i + 76;
                slotYPosition = j + 7 + k * 18;
            }

            blit(graphics, SLOT, slotXPosition, slotYPosition, 0, 0, 18, 18, 18, 18);
        }

        if (ModConfigs.CosArmorVerticalSlots.get()) {
            blit(graphics, SLOT, i + 97, j + 61, 0, 0, 18, 18, 18, 18);
        }

        if (useMousePos) {
            oldMouseX = (float) mouseX;
            oldMouseY = (float) mouseY;
            useMousePos = false;
        }

        InventoryScreen.renderEntityInInventory(i + 51, j + 75, 30, (float) (i + 51) - oldMouseX, (float) (j + 75 - 50) - oldMouseY, minecraft.player);
    }

    @Override
    public void tick() {
        recipeBook.tick();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (recipeBook.mouseClicked(mouseX, mouseY, button)) {
            this.setFocused(this.recipeBook);
            return true;
        } else {
            return (!this.widthTooNarrow || !this.recipeBook.isVisible()) && super.mouseClicked(mouseX, mouseY, button);
        }
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (buttonClicked) {
            buttonClicked = false;
            return true;
        }

        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    protected void init() {
        super.init();
        widthTooNarrow = width < 379;
        recipeBook.init(width, height, mc, widthTooNarrow, menu);
        leftPos = recipeBook.updateScreenPosition(widthTooNarrow, width, imageWidth);
        addWidget(recipeBook);
        setInitialFocus(recipeBook);

        if (!ModConfigs.CosArmorDisableRecipeBook.get()) {
            int recipeBookX = ModConfigs.CosArmorRecipeBook_Left.get();
            int recipeBookY = ModConfigs.CosArmorRecipeBook_Top.get();

            if (ModConfigs.CosArmorVerticalSlots.get() && ModConfigs.CosArmorRecipeBook_Left.get() == 76 && ModConfigs.CosArmorRecipeBook_Top.get() == 27) {
                recipeBookX = 123;
                recipeBookY = 61;
            }

            int finalRecipeBookX = recipeBookX;
            int finalRecipeBookY = recipeBookY;
            addButton(new ImageButton(leftPos + finalRecipeBookX, topPos + finalRecipeBookY, 20, 18, 0, 0, 19, RECIPE_BUTTON_TEXTURE, button -> {
                recipeBook.initVisuals(widthTooNarrow);
                recipeBook.toggleVisibility();
                leftPos = recipeBook.updateScreenPosition(widthTooNarrow, width, imageWidth);
                ((ImageButton) button).setPosition(leftPos + finalRecipeBookX, topPos + finalRecipeBookY);
                buttonClicked = true;
            }));
        }

        InventoryCosArmor inventoryCosArmor = ModObjects.invMan.getCosArmorInventoryClient(mc.player.getUUID());
        for (int i = 0; i < 4; i++) {
            int j = 3 - i;

            int togglePosX = leftPos + 97 + 18 * i;
            int togglePosY = topPos + 61;

            if (ModConfigs.CosArmorVerticalSlots.get()) {
                togglePosX = leftPos + 76;
                togglePosY = topPos + 7 + i * 18;
            }

            addButton(new GuiCosArmorToggleButton(togglePosX, togglePosY, 5, 5, TextComponent.EMPTY, inventoryCosArmor.isSkinArmor(j) ? 1 : 0, button -> {
                InventoryCosArmor inv = ModObjects.invMan.getCosArmorInventoryClient(mc.player.getUUID());
                inv.setSkinArmor(j, !inv.isSkinArmor(j));
                ((GuiCosArmorToggleButton) button).state = inv.isSkinArmor(j) ? 1 : 0;
                ModPayloads.sendServer(PayloadSetSkinArmor.TYPE, new PayloadSetSkinArmor(j, inv.isSkinArmor(j))::write);
            }));
        }
    }

    @Override
    public RecipeBookComponent getRecipeBookComponent() {
        return recipeBook;
    }

    @Override
    protected boolean hasClickedOutside(double mouseX, double mouseY, int guiLeft, int guiTop, int mouseButton) {
        boolean bl = mouseX < (double)guiLeft || mouseY < (double)guiTop || mouseX >= (double)(guiLeft + this.imageWidth) || mouseY >= (double)(guiTop + this.imageHeight);
        return recipeBook.hasClickedOutside(mouseX, mouseY, this.leftPos, this.topPos, this.imageWidth, this.imageHeight, mouseButton) && bl;
    }

    @Override
    protected boolean isHovering(int x, int y, int width, int height, double mouseX, double mouseY) {
        return (!widthTooNarrow || !recipeBook.isVisible()) && super.isHovering(x, y, width, height, mouseX, mouseY);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return recipeBook.keyPressed(keyCode, scanCode, modifiers) || super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        return recipeBook.charTyped(codePoint, modifiers) || super.charTyped(codePoint, modifiers);
    }

    @Override
    protected void slotClicked(Slot slot, int slotId, int mouseButton, ClickType type) {
        super.slotClicked(slot, slotId, mouseButton, type);
        recipeBook.slotClicked(slot);
    }

    @Override
    public void recipesUpdated() {
        recipeBook.recipesUpdated();
    }

    private void smoothTransition() {
        Minecraft mc = Minecraft.getInstance(); // "minecraft" is null before init(), so get one for now.
        if (mc.screen instanceof InventoryScreen) {
            oldMouseX = InventoryScreenAccess.getXMouse((InventoryScreen) mc.screen);
            oldMouseY = InventoryScreenAccess.getYMouse((InventoryScreen) mc.screen);
        } else if (mc.screen instanceof CreativeModeInventoryScreen) {
            useMousePos = true;
        }
    }

    private void blit(PoseStack poseStack, ResourceLocation texture, int x, int y, int u, int v, int width, int height, int textureWidth, int textureHeight) {
        Minecraft.getInstance().getTextureManager().bind(texture);
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        GuiComponent.blit(poseStack, x, y, u, v, width, height, textureWidth, textureHeight);
    }
}
