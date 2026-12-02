package lain.mods.cos.impl.client.gui;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.impl.network.packet.PacketSetSkinArmor;
import lain.mods.cos.init.ModConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiButtonImage;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.recipebook.GuiRecipeBook;
import net.minecraft.client.gui.recipebook.IRecipeShownListener;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

public class GuiCosArmorInventory extends InventoryEffectRenderer implements IRecipeShownListener {
    public static final ResourceLocation INVENTORY = new ResourceLocation("minecraft", "textures/gui/container/inventory.png");
    public static final ResourceLocation SLOT = new ResourceLocation(ModConstants.MODID, "textures/gui/sprites/container/slot.png");
    public static final ResourceLocation RECIPE_BUTTON_TEXTURE = new ResourceLocation(ModConstants.MODID, "textures/gui/recipe_button.png");

    public static final ResourceLocation COSARMOR_BUTTON = new ResourceLocation(ModConstants.MODID, "textures/gui/cosarmor_button.png");
    public static final ResourceLocation COSARMOR_BUTTON_BLANK = new ResourceLocation(ModConstants.MODID, "textures/gui/cosarmor_button_blank.png");

    public static final ResourceLocation COSARMOR_TOGGLE_BUTTON = new ResourceLocation(ModConstants.MODID, "textures/gui/cosarmor_toggle_button.png");
    public static final ResourceLocation COSARMOR_TOGGLE_BUTTON_BLANK = new ResourceLocation(ModConstants.MODID, "textures/gui/cosarmor_toggle_button_blank.png");

    private final GuiRecipeBook recipeBook = new GuiRecipeBook() {
        @Override
        public boolean isVisible() {
            return super.isVisible() && !ModConfigs.CosArmorDisableRecipeBook;
        }
    };

    public float oldMouseX;
    public float oldMouseY;
    private boolean useMousePos;
    private boolean buttonClicked;
    private boolean widthTooNarrow;

    public GuiCosArmorInventory(ContainerCosArmor container) {
        super(container);
        smoothTransition();
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int p_146979_1_, int p_146979_2_) {
        fontRenderer.drawString(I18n.format("container.crafting"), 97, 8, ModConfigs.CosArmorCraftingTextColor | 0xFF000000);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();

        if (recipeBook.isVisible() && widthTooNarrow) {
            drawGuiContainerBackgroundLayer(partialTicks, mouseX, mouseY);
            recipeBook.render(mouseX, mouseY, partialTicks);
        } else {
            recipeBook.render(mouseX, mouseY, partialTicks);
            super.drawScreen(mouseX, mouseY, partialTicks);
            recipeBook.renderGhostRecipe(guiLeft, guiTop, false, partialTicks);
        }

        renderHoveredToolTip(mouseX, mouseY);
        recipeBook.renderTooltip(guiLeft, guiTop, mouseX, mouseY);
        oldMouseX = (float) mouseX;
        oldMouseY = (float) mouseY;
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        int i = getGuiLeft();
        int j = getGuiTop();
        lblit(INVENTORY, i, j, 0, 0, xSize, ySize, 256, 256);
        for (int k = 0; k < 4; k++) {
            int slotXPosition = i + 97 + k * 18;
            int slotYPosition = j + 61;

            if (ModConfigs.CosArmorVerticalSlots) {
                slotXPosition = i + 76;
                slotYPosition = j + 7 + k * 18;
            }

            lblit(SLOT, slotXPosition, slotYPosition, 0, 0, 18, 18, 18, 18);
        }

        if (ModConfigs.CosArmorVerticalSlots) {
            lblit(SLOT, i + 97, j + 61, 0, 0, 18, 18, 18, 18);
        }

        if (useMousePos) {
            oldMouseX = (float) mouseX;
            oldMouseY = (float) mouseY;
            useMousePos = false;
        }

        GuiInventory.drawEntityOnScreen(i + 51, j + 75, 30, (float) (i + 51) - oldMouseX, (float) (j + 75 - 50) - oldMouseY, mc.player);
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        recipeBook.tick();
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) throws IOException {
        if (!recipeBook.mouseClicked(mouseX, mouseY, button)) {
            if (!this.widthTooNarrow || !this.recipeBook.isVisible()) {
                super.mouseClicked(mouseX, mouseY, button);
            }
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int button) {
        if (buttonClicked) {
            buttonClicked = false;
            return;
        }

        super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void initGui() {
        super.initGui();
        widthTooNarrow = width < 379;
        recipeBook.func_194303_a(width, height, mc, widthTooNarrow, ((ContainerCosArmor) inventorySlots).craftMatrix);
        guiLeft = recipeBook.updateScreenPosition(widthTooNarrow, width, xSize);

        if (!ModConfigs.CosArmorDisableRecipeBook) {
            int recipeBookX = getGuiLeft() + ModConfigs.CosArmorRecipeBook_Left;
            int recipeBookY = getGuiTop() + ModConfigs.CosArmorRecipeBook_Top;

            if (ModConfigs.CosArmorVerticalSlots && ModConfigs.CosArmorRecipeBook_Left == 76 && ModConfigs.CosArmorRecipeBook_Top == 27) {
                recipeBookX = getGuiLeft() + 123;
                recipeBookY = getGuiTop() + 61;
            }

            addButton(new GuiButtonImage(777, recipeBookX, recipeBookY, 20, 18, 0, 0, 19, RECIPE_BUTTON_TEXTURE));
        }

        InventoryCosArmor inventoryCosArmor = ModObjects.invMan.getCosArmorInventoryClient(mc.player.getUniqueID());
        for (int i = 0; i < 4; i++) {
            int j = 3 - i;

            int togglePosX = getGuiLeft() + 97 + 18 * i;
            int togglePosY = getGuiTop() + 61;

            if (ModConfigs.CosArmorVerticalSlots) {
                togglePosX = getGuiLeft() + 76;
                togglePosY = getGuiTop() + 7 + i * 18;
            }

            addButton(new GuiCosArmorToggleButton(444 + j, togglePosX, togglePosY, 5, 5, "", inventoryCosArmor.isSkinArmor(j) ? 1 : 0, button -> {
                InventoryCosArmor inv = ModObjects.invMan.getCosArmorInventoryClient(mc.player.getUniqueID());
                inv.setSkinArmor(j, !inv.isSkinArmor(j));
                ((GuiCosArmorToggleButton) button).state = inv.isSkinArmor(j) ? 1 : 0;
                ModObjects.network.sendToServer(new PacketSetSkinArmor(j, inv.isSkinArmor(j)));
                buttonClicked = true;
            }));
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 777) {
            recipeBook.initVisuals(widthTooNarrow, ((ContainerCosArmor) inventorySlots).craftMatrix);
            recipeBook.toggleVisibility();

            guiLeft = recipeBook.updateScreenPosition(widthTooNarrow, width, xSize);

            int recipeBookX = getGuiLeft() + ModConfigs.CosArmorRecipeBook_Left;
            int recipeBookY = getGuiTop() + ModConfigs.CosArmorRecipeBook_Top;

            if (ModConfigs.CosArmorVerticalSlots && ModConfigs.CosArmorRecipeBook_Left == 76 && ModConfigs.CosArmorRecipeBook_Top == 27) {
                recipeBookX = getGuiLeft() + 123;
                recipeBookY = getGuiTop() + 61;
            }

            ((GuiButtonImage) button).setPosition(recipeBookX, recipeBookY);
            buttonClicked = true;
        }
    }

    @Override
    public GuiRecipeBook func_194310_f() {
        return recipeBook;
    }

    @Override
    protected boolean hasClickedOutside(int mouseX, int mouseY, int guiLeft, int guiTop) {
        boolean bl =  mouseX < guiLeft || mouseY < guiTop || mouseX >= guiLeft + this.xSize || mouseY >= guiTop + this.ySize;
        return recipeBook.hasClickedOutside(mouseX, mouseY, guiLeft, guiTop, xSize, ySize) && bl;
    }

    @Override
    public boolean isPointInRegion(int x, int y, int width, int height, int mouseX, int mouseY) {
        return !buttonClicked && (!widthTooNarrow || !recipeBook.isVisible()) && super.isPointInRegion(x, y, width, height, mouseX, mouseY);
    }

    @Override
    public void keyTyped(char codePoint, int modifiers) throws IOException {
        if (!recipeBook.keyPressed(codePoint, modifiers)) {
            super.keyTyped(codePoint, modifiers);
        }
    }

    @Override
    protected void handleMouseClick(Slot slot, int slotId, int mouseButton, ClickType type) {
        super.handleMouseClick(slot, slotId, mouseButton, type);
        recipeBook.slotClicked(slot);
    }

    @Override
    public void onGuiClosed() {
        recipeBook.removed();
        super.onGuiClosed();
    }

    @Override
    public void recipesUpdated() {
        recipeBook.recipesUpdated();
    }

    private void smoothTransition() {
        Minecraft mc = Minecraft.getMinecraft(); // "minecraft" is null before init(), so get one for now.
        if (mc.currentScreen instanceof GuiInventory) {
            oldMouseX = InventoryScreenAccess.getXMouse((GuiInventory) mc.currentScreen);
            oldMouseY = InventoryScreenAccess.getYMouse((GuiInventory) mc.currentScreen);
        } else if (mc.currentScreen instanceof GuiContainerCreative) {
            useMousePos = true;
        }
    }

    private void lblit(ResourceLocation texture, int x, int y, int u, int v, int width, int height, int textureWidth, int textureHeight) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        Gui.drawModalRectWithCustomSizedTexture(x, y, u, v, width, height, textureWidth, textureHeight);
    }
}
