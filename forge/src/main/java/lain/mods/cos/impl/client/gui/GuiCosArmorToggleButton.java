package lain.mods.cos.impl.client.gui;

import lain.mods.cos.impl.ModConfigs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

import java.util.function.Consumer;

public class GuiCosArmorToggleButton extends GuiButton implements IShiftingWidget {
    public int state;
    private final Consumer<GuiButton> onPress;

    public GuiCosArmorToggleButton(int id, int x, int y, int width, int height, String message, int initialState, Consumer<GuiButton> onPress) {
        super(id, x, y, width, height, message);
        state = initialState;
        this.onPress = onPress;
    }

    @Override
    public boolean mousePressed(Minecraft p_146116_1_, int p_146116_2_, int p_146116_3_) {
        if (!super.mousePressed(p_146116_1_, p_146116_2_, p_146116_3_)) {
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

        switch (ModConfigs.CosArmorToggleStyle) {
            case CUSTOM_COLOR: {
                lblit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);

                if (state == 0) {
                    drawRect(getX() + 1, getY() + 1, getX() + 4, getY() + 4, ModConfigs.CosArmorToggleStyle_Inactive | 0xFF000000);
                    lblit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                } else {
                    drawRect(getX() + 1, getY() + 1, getX() + 4, getY() + 4, ModConfigs.CosArmorToggleStyle_Active | 0xFF000000);
                    lblit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                }

                break;
            }

            case GRADIENT: {
                if (state == 0) {
                    drawGradientRect(getX() + 1, getY() + 1, getX() + 4, getY() + 4, ModConfigs.CosArmorToggleInactiveGradientStart | 0xFF000000, ModConfigs.CosArmorToggleInactiveGradientEnd | 0xFF000000);
                    lblit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                } else {
                    drawGradientRect(getX() + 1, getY() + 1, getX() + 4, getY() + 4, ModConfigs.CosArmorToggleActiveGradientStart | 0xFF000000, ModConfigs.CosArmorToggleActiveGradientEnd | 0xFF000000);
                    lblit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                }

                break;
            }

            default:
                lblit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                break;
        }
    }

    private int getX() {
        return x;
    }

    private int getY() {
        return y;
    }

    private void lblit(ResourceLocation texture, int x, int y, int u, int v, int width, int height, int textureWidth, int textureHeight) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        Gui.drawModalRectWithCustomSizedTexture(x, y, u, v, width, height, textureWidth, textureHeight);
    }

    @Override
    public void shiftLeft(int diffLeft) {
        x += diffLeft;
    }

}
