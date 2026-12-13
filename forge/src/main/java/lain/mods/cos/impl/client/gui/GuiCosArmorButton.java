package lain.mods.cos.impl.client.gui;

import lain.mods.cos.impl.ModConfigs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class GuiCosArmorButton extends GuiButton implements IShiftingWidget, ICreativeInvWidget {
    private final BiConsumer<GuiCosArmorButton, Boolean> onCreativeTabChanged;
    private final Consumer<GuiButton> onPress;

    public GuiCosArmorButton(int id, int x, int y, int width, int height, String message, Consumer<GuiButton> onPress, BiConsumer<GuiCosArmorButton, Boolean> onCreativeTabChanged) {
        super(id, x, y, width, height, message);
        this.onCreativeTabChanged = onCreativeTabChanged;
        this.onPress = onPress;
    }

    @Override
    public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
        if (!super.mousePressed(mc, mouseX, mouseY)) {
            return false;
        }
        onPress.accept(this);
        return true;
    }

    @Override
    public void drawButton(Minecraft mc, int mouseX, int mouseY, float partialTicks) {
        if (!visible) {
            return;
        }

        hovered = mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height;

        boolean state = hovered;
        if (state) {
            drawCenteredString(mc.fontRenderer, displayString, x + 4, y + height, ModConfigs.CosArmorTextColor | 0xFF000000);
        }

        switch (ModConfigs.CosArmorButtonStyle) {
            case CUSTOM_COLOR:
                lblit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, x, y, state ? 10 : 0, 0, 8, 7, 18, 7);

                if (state) {
                    drawRect(x + 1, y + 1, x + 7, y + 6, ModConfigs.CosArmorButtonStyle_Active | 0xFF000000);
                    lblit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, x, y, 10, 0, 8, 7, 18, 7);
                } else {
                    drawRect(x + 1, y + 1, x + 7, y + 6, ModConfigs.CosArmorButtonStyle_Inactive | 0xFF000000);
                    lblit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, x, y, 0, 0, 8, 7, 18, 7);
                }
                break;
            case GRADIENT:
                if (state) {
                    drawGradientRect(x + 1, y + 1, x + 7, y + 6, ModConfigs.CosArmorButtonActiveGradientStart | 0xFF000000, ModConfigs.CosArmorButtonActiveGradientEnd | 0xFF000000);
                    lblit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, x, y, 10, 0, 8, 7, 18, 7);
                } else {
                    drawGradientRect(x + 1, y + 1, x + 7, y + 6, ModConfigs.CosArmorButtonInactiveGradientStart | 0xFF000000, ModConfigs.CosArmorButtonInactiveGradientEnd | 0xFF000000);
                    lblit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, x, y, 0, 0, 8, 7, 18, 7);
                }
                break;
            default:
                lblit(GuiCosArmorInventory.COSARMOR_BUTTON, x, y, state ? 10 : 0, 0, 8, 7, 18, 7);
                break;
        }
    }

    private void lblit(ResourceLocation texture, int x, int y, int u, int v, int width, int height, int textureWidth, int textureHeight) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        drawModalRectWithCustomSizedTexture(x, y, u, v, width, height, textureWidth, textureHeight);
    }

    @Override
    public void shiftLeft(int diffLeft) {
        x += diffLeft;
    }

    @Override
    public void onSelectedTabChanged(boolean isInventoryOpen) {
        if (onCreativeTabChanged != null) {
            onCreativeTabChanged.accept(this, isInventoryOpen);
        }
    }
}
