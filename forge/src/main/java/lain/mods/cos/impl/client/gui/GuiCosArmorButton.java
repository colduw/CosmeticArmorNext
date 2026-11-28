package lain.mods.cos.impl.client.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import lain.mods.cos.impl.ModConfigs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.AbstractGui;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;

import java.util.function.BiConsumer;

public class GuiCosArmorButton extends Button implements IShiftingWidget, ICreativeInvWidget {

    private final BiConsumer<GuiCosArmorButton, Boolean> onCreativeTabChanged;

    public GuiCosArmorButton(int x, int y, int width, int height, ITextComponent message, Button.IPressable onPress, BiConsumer<GuiCosArmorButton, Boolean> onCreativeTabChanged) {
        super(x, y, width, height, message, onPress);
        this.onCreativeTabChanged = onCreativeTabChanged;
    }

    @Override
    public void renderButton(MatrixStack graphics, int mouseX, int mouseY, float partialTicks) {
        boolean state = isHovered();
        if (state) {
            drawCenteredString(graphics, Minecraft.getInstance().font, getMessage(), getX() + 4, getY() + height, ModConfigs.CosArmorTextColor.get() | 0xFF000000);
        }

        switch (ModConfigs.CosArmorButtonStyle.get()) {
            case CUSTOM_COLOR: {
                lblit(graphics, GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), state ? 10 : 0, 0, 8, 7, 18, 7);

                if (state) {
                    fill(graphics, getX() + 1, getY() + 1, getX() + 7, getY() + 6, ModConfigs.CosArmorButtonStyle_Active.get() | 0xFF000000);
                    lblit(graphics, GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), 10, 0, 8, 7, 18, 7);
                } else {
                    fill(graphics, getX() + 1, getY() + 1, getX() + 7, getY() + 6, ModConfigs.CosArmorButtonStyle_Inactive.get() | 0xFF000000);
                    lblit(graphics, GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), 0, 0, 8, 7, 18, 7);
                }

                break;
            }

            case GRADIENT: {
                if (state) {
                    fillGradient(graphics, getX() + 1, getY() + 1, getX() + 7, getY() + 6, ModConfigs.CosArmorButtonActiveGradientStart.get() | 0xFF000000, ModConfigs.CosArmorButtonActiveGradientEnd.get() | 0xFF000000);
                    lblit(graphics, GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), 10, 0, 8, 7, 18, 7);
                } else {
                    fillGradient(graphics, getX() + 1, getY() + 1, getX() + 7, getY() + 6, ModConfigs.CosArmorButtonInactiveGradientStart.get() | 0xFF000000, ModConfigs.CosArmorButtonInactiveGradientEnd.get() | 0xFF000000);
                    lblit(graphics, GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), 0, 0, 8, 7, 18, 7);
                }

                break;
            }

            default:
                lblit(graphics, GuiCosArmorInventory.COSARMOR_BUTTON, getX(), getY(), state ? 10 : 0, 0, 8, 7, 18, 7);
                break;
        }
    }

    private int getX() {
        return x;
    }

    private int getY() {
        return y;
    }

    private void lblit(MatrixStack poseStack, ResourceLocation texture, int x, int y, int u, int v, int width, int height, int textureWidth, int textureHeight) {
        Minecraft.getInstance().getTextureManager().bind(texture);
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        AbstractGui.blit(poseStack, x, y, u, v, width, height, textureWidth, textureHeight);
    }

    @Override
    public void shiftLeft(int diffLeft) {
        x += diffLeft;
    }

    @Override
    public void onSelectedTabChanged(boolean isInventoryOpen) {
        if (onCreativeTabChanged != null)
            onCreativeTabChanged.accept(this, isInventoryOpen);
    }
}
