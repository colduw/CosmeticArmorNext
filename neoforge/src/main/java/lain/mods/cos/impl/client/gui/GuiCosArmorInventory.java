package lain.mods.cos.impl.client.gui;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.impl.network.payload.PayloadSetSkinArmor;
import lain.mods.cos.init.ModConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.CraftingRecipeBookComponent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

public class GuiCosArmorInventory extends AbstractRecipeBookScreen<ContainerCosArmor> {
    public static final Identifier INVENTORY = Identifier.fromNamespaceAndPath("minecraft", "textures/gui/container/inventory.png");
    public static final Identifier SLOT = Identifier.fromNamespaceAndPath("minecraft", "textures/gui/sprites/container/slot.png");

    public static final Identifier COSARMOR_BUTTON = Identifier.fromNamespaceAndPath(ModConstants.MODID, "textures/gui/cosarmor_button.png");
    public static final Identifier COSARMOR_BUTTON_BLANK = Identifier.fromNamespaceAndPath(ModConstants.MODID, "textures/gui/cosarmor_button_blank.png");
    public static final Identifier COSARMOR_BUTTON_MASK = Identifier.fromNamespaceAndPath(ModConstants.MODID, "textures/gui/cosarmor_button_blank_mask.png");
    
    public static final Identifier COSARMOR_TOGGLE_BUTTON = Identifier.fromNamespaceAndPath(ModConstants.MODID, "textures/gui/cosarmor_toggle_button.png");
    public static final Identifier COSARMOR_TOGGLE_BUTTON_BLANK = Identifier.fromNamespaceAndPath(ModConstants.MODID, "textures/gui/cosarmor_toggle_button_blank.png");
    public static final Identifier COSARMOR_TOGGLE_BUTTON_MASK = Identifier.fromNamespaceAndPath(ModConstants.MODID, "textures/gui/cosarmor_toggle_button_blank_mask.png");

    private final EffectsInInventory effects;
    public float oldMouseX;
    public float oldMouseY;
    private boolean useMousePos;
    private boolean buttonClicked;

    public GuiCosArmorInventory(ContainerCosArmor container, Inventory invPlayer, Component displayName) {
        super(container, new CraftingRecipeBookComponent(container), invPlayer, Component.translatable("container.crafting"));
        titleLabelX = 97;
        effects = new EffectsInInventory(this);
        smoothTransition();
    }

    @Override
    protected void init() {
        super.init();

        if (ModConfigs.CosArmorDisableRecipeBook.get()) {
            for (GuiEventListener i : children()) {
                if (i instanceof ImageButton) {
                    removeWidget(i);
                    break;
                }
            }
        }

        InventoryCosArmor invCosArmor = ModObjects.invMan.getCosArmorInventoryClient(minecraft.player.getUUID());
        for (int i = 0; i < 4; i++) {
            int j = 3 - i;

            int togglePosX = leftPos + 97 + 18 * i;
            int togglePosY = topPos + 61;

            if (ModConfigs.CosArmorVerticalSlots.get()) {
                togglePosX = leftPos + 76;
                togglePosY = topPos + 7 + i * 18;
            }

            addRenderableWidget(new GuiCosArmorToggleButton(togglePosX, togglePosY, 5, 5, Component.empty(), invCosArmor.isSkinArmor(j) ? 1 : 0, button -> {
                InventoryCosArmor inv = ModObjects.invMan.getCosArmorInventoryClient(minecraft.player.getUUID());
                inv.setSkinArmor(j, !inv.isSkinArmor(j));
                ((GuiCosArmorToggleButton) button).state = inv.isSkinArmor(j) ? 1 : 0;
                ClientPacketDistributor.sendToServer(new PayloadSetSkinArmor(j, inv.isSkinArmor(j)));
            }));
        }
    }

    @Override
    protected ScreenPosition getRecipeBookButtonPosition() {
        int recipeBookX = ModConfigs.CosArmorRecipeBook_Left.get();
        int recipeBookY = ModConfigs.CosArmorRecipeBook_Top.get();

        if (ModConfigs.CosArmorVerticalSlots.get() && ModConfigs.CosArmorRecipeBook_Left.get() == 76 && ModConfigs.CosArmorRecipeBook_Top.get() == 27) {
            recipeBookX = 123;
            recipeBookY = 61;
        }

        return new ScreenPosition(leftPos + recipeBookX, topPos + recipeBookY);
    }

    @Override
    protected void onRecipeBookButtonClick() {
        buttonClicked = true;
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        graphics.text(font, title, titleLabelX, titleLabelY, ARGB.opaque(ModConfigs.CosArmorCraftingTextColor.get()), false);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTicks);
        effects.extractRenderState(graphics, mouseX, mouseY);
        oldMouseX = (float) mouseX;
        oldMouseY = (float) mouseY;
    }

    @Override
    public boolean showsActiveEffects() {
        return effects.canSeeEffects();
    }

    @Override
    protected boolean isBiggerResultSlot() {
        return false;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
        super.extractBackground(graphics, mouseX, mouseY, partialTicks);

        int i = leftPos;
        int j = topPos;
        graphics.blit(RenderPipelines.GUI_TEXTURED, INVENTORY, i, j, 0, 0, imageWidth, imageHeight, 256, 256);
        for (int k = 0; k < 4; k++) {
            int slotXPosition = i + 97 + k * 18;
            int slotYPosition = j + 61;

            if (ModConfigs.CosArmorVerticalSlots.get()) {
                slotXPosition = i + 76;
                slotYPosition = j + 7 + k * 18;
            }

            graphics.blit(RenderPipelines.GUI_TEXTURED, SLOT, slotXPosition, slotYPosition, 0, 0, 18, 18, 18, 18);
        }

        if (ModConfigs.CosArmorVerticalSlots.get()) {
            graphics.blit(RenderPipelines.GUI_TEXTURED, SLOT, i + 97, j + 61, 0, 0, 18, 18, 18, 18);
        }

        if (useMousePos) {
            oldMouseX = (float) mouseX;
            oldMouseY = (float) mouseY;
            useMousePos = false;
        }
        InventoryScreen.extractEntityInInventoryFollowsMouse(graphics, i + 26, j + 8, i + 75, j + 78, 30, 0.0625F, oldMouseX, oldMouseY, minecraft.player);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (buttonClicked) {
            buttonClicked = false;
            return true;
        } else {
            return super.mouseReleased(event);
        }
    }

    private void smoothTransition() {
        Minecraft mc = Minecraft.getInstance(); // "minecraft" is null before init(), so get one for now.
        if (mc.gui.screen() instanceof InventoryScreen) {
            oldMouseX = InventoryScreenAccess.getXMouse((InventoryScreen) mc.gui.screen());
            oldMouseY = InventoryScreenAccess.getYMouse((InventoryScreen) mc.gui.screen());
        } else if (mc.gui.screen() instanceof CreativeModeInventoryScreen) {
            useMousePos = true;
        }
    }

}
