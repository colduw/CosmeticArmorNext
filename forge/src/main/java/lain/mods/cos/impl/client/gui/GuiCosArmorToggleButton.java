package lain.mods.cos.impl.client.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import lain.mods.cos.impl.ModConfigs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;

public class GuiCosArmorToggleButton extends Button implements IShiftingWidget {

    public int state;

    public GuiCosArmorToggleButton(int x, int y, int width, int height, ITextComponent message, int initialState, Button.IPressable onPress) {
        super(x, y, width, height, message, onPress);
        state = initialState;
    }

    @Override
    public void renderButton(MatrixStack graphics, int mouseX, int mouseY, float partialTicks) {
        switch (ModConfigs.CosArmorToggleStyle.get()) {
            case CUSTOM_COLOR:
                lblit(graphics, GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, x, y, 5 * state, 0, 5, 5, 10, 5);

                if (state == 0) {
                    fill(graphics, x + 1, y + 1, x + 4, y + 4, ModConfigs.CosArmorToggleStyle_Inactive.get() | 0xFF000000);
                    lblit(graphics, GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, x, y, 5 * state, 0, 5, 5, 10, 5);
                } else {
                    fill(graphics, x + 1, y + 1, x + 4, y + 4, ModConfigs.CosArmorToggleStyle_Active.get() | 0xFF000000);
                    lblit(graphics, GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, x, y, 5 * state, 0, 5, 5, 10, 5);
                }
                break;
            case GRADIENT:
                if (state == 0) {
                    fillGradient(graphics, x + 1, y + 1, x + 4, y + 4, ModConfigs.CosArmorToggleInactiveGradientStart.get() | 0xFF000000, ModConfigs.CosArmorToggleInactiveGradientEnd.get() | 0xFF000000);
                    lblit(graphics, GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, x, y, 5 * state, 0, 5, 5, 10, 5);
                } else {
                    fillGradient(graphics, x + 1, y + 1, x + 4, y + 4, ModConfigs.CosArmorToggleActiveGradientStart.get() | 0xFF000000, ModConfigs.CosArmorToggleActiveGradientEnd.get() | 0xFF000000);
                    lblit(graphics, GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, x, y, 5 * state, 0, 5, 5, 10, 5);
                }
                break;
            default:
                lblit(graphics, GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON, x, y, 5 * state, 0, 5, 5, 10, 5);
                break;
        }
    }

    private void lblit(MatrixStack poseStack, ResourceLocation texture, int x, int y, int u, int v, int width, int height, int textureWidth, int textureHeight) {
        Minecraft.getInstance().getTextureManager().bind(texture);
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        blit(poseStack, x, y, u, v, width, height, textureWidth, textureHeight);
    }

    @Override
    public void shiftLeft(int diffLeft) {
        x += diffLeft;
    }

}
