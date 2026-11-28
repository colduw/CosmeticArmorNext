package lain.mods.cos.impl.client.gui;

import lain.mods.cos.impl.ModConfigs;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;

public class GuiCosArmorToggleButton extends Button implements IShiftingWidget {

    public int state;

    public GuiCosArmorToggleButton(int x, int y, int width, int height, Component message, int initialState, Button.OnPress onPress) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION);
        state = initialState;
    }

    @Override
    public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        switch (ModConfigs.CosArmorToggleStyle.get()) {
            case CUSTOM_COLOR -> {
                graphics.blit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);

                if (state == 0) {
                    graphics.fill(getX() + 1, getY() + 1, getX() + 4, getY() + 4, ModConfigs.CosArmorToggleStyle_Inactive.get() | 0xFF000000);
                    graphics.blit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                } else {
                    graphics.fill(getX() + 1, getY() + 1, getX() + 4, getY() + 4, ModConfigs.CosArmorToggleStyle_Active.get() | 0xFF000000);
                    graphics.blit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                }
            }

            case GRADIENT -> {
                if (state == 0) {
                    graphics.fillGradient(getX() + 1, getY() + 1, getX() + 4, getY() + 4, ModConfigs.CosArmorToggleInactiveGradientStart.get() | 0xFF000000, ModConfigs.CosArmorToggleInactiveGradientEnd.get() | 0xFF000000);
                    graphics.blit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                } else {
                    graphics.fillGradient(getX() + 1, getY() + 1, getX() + 4, getY() + 4, ModConfigs.CosArmorToggleActiveGradientStart.get() | 0xFF000000, ModConfigs.CosArmorToggleActiveGradientEnd.get() | 0xFF000000);
                    graphics.blit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON_BLANK, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
                }
            }

            default -> graphics.blit(GuiCosArmorInventory.COSARMOR_TOGGLE_BUTTON, getX(), getY(), 5 * state, 0, 5, 5, 10, 5);
        }
    }

    @Override
    public void shiftLeft(int diffLeft) {
        setX(getX() + diffLeft);
    }

}
