package lain.mods.cos.impl.client.gui;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.impl.network.payload.PayloadSetSkinArmor;
import lain.mods.cos.init.ModConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.CraftingRecipeBookComponent;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import org.jspecify.annotations.Nullable;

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
    private boolean buttonClicked;

    public GuiCosArmorInventory(ContainerCosArmor container, Inventory invPlayer, Component displayName) {
        super(container, new CraftingRecipeBookComponent(container), invPlayer, Component.translatable("container.crafting"));
        titleLabelX = 97;
        effects = new EffectsInInventory(this);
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
    protected void extractLabels(GuiGraphicsExtractor graphics) {
        graphics.text(font, title, titleLabelX, titleLabelY, ARGB.opaque(ModConfigs.CosArmorCraftingTextColor.get()), false);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);
        effects.extractRenderState(graphics);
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
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);

        int i = leftPos;
        int j = topPos;
        graphics.blit(GuiPipeline.TEXTURED, INVENTORY, i, j, 0, 0, imageWidth, imageHeight, 256, 256);
        for (int k = 0; k < 4; k++) {
            int slotXPosition = i + 97 + k * 18;
            int slotYPosition = j + 61;

            if (ModConfigs.CosArmorVerticalSlots.get()) {
                slotXPosition = i + 76;
                slotYPosition = j + 7 + k * 18;
            }

            graphics.blit(GuiPipeline.TEXTURED, SLOT, slotXPosition, slotYPosition, 0, 0, 18, 18, 18, 18);
        }

        if (ModConfigs.CosArmorVerticalSlots.get()) {
            graphics.blit(GuiPipeline.TEXTURED, SLOT, i + 97, j + 61, 0, 0, 18, 18, 18, 18);
        }
        EntityPortraitWidget.extractEntityInInventoryFollowsMouse(graphics, i + 26, j + 8, i + 75, j + 78, 30, 0.0625F, minecraft.player);
    }

    @Override
    protected @Nullable SlotWidget getHoveredSlot() {
        for (GuiEventListener slotWidget : this.children()) {
            if (slotWidget instanceof GuiCosArmorToggleButton toggleButton) {
                if (toggleButton.isHighlighted()) {
                    return null;
                }
            }
        }

        return super.getHoveredSlot();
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
}
