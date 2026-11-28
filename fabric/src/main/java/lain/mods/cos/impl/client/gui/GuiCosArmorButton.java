package lain.mods.cos.impl.client.gui;

import lain.mods.cos.impl.ModConfigs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FastColor;

import java.util.function.BiConsumer;

public class GuiCosArmorButton extends Button implements IShiftingWidget, ICreativeInvWidget {

    private final BiConsumer<GuiCosArmorButton, Boolean> onCreativeTabChanged;

    public GuiCosArmorButton(int x, int y, int width, int height, Component message, Button.OnPress onPress, BiConsumer<GuiCosArmorButton, Boolean> onCreativeTabChanged) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION);
        this.onCreativeTabChanged = onCreativeTabChanged;
    }

    @Override
    public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        boolean state = isHoveredOrFocused();
        if (state) {
            graphics.drawCenteredString(Minecraft.getInstance().font, getMessage(), getX() + 4, getY() + height, ModConfigs.CosArmorTextColor.get() | 0xFF000000);
        }

        switch (ModConfigs.CosArmorButtonStyle.get()) {
            case CUSTOM_COLOR -> {
                graphics.blit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), state ? 10 : 0, 0, 8, 7, 18, 7);

                if (state) {
                    graphics.fill(getX() + 1, getY() + 1, getX() + 7, getY() + 6, ModConfigs.CosArmorButtonStyle_Active.get() | 0xFF000000);
                    graphics.blit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), 10, 0, 8, 7, 18, 7);
                } else {
                    graphics.fill(getX() + 1, getY() + 1, getX() + 7, getY() + 6, ModConfigs.CosArmorButtonStyle_Inactive.get() | 0xFF000000);
                    graphics.blit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), 0, 0, 8, 7, 18, 7);
                }
            }

            case GRADIENT -> {
                if (state) {
                    graphics.fillGradient(getX() + 1, getY() + 1, getX() + 7, getY() + 6, ModConfigs.CosArmorButtonActiveGradientStart.get() | 0xFF000000, ModConfigs.CosArmorButtonActiveGradientEnd.get() | 0xFF000000);
                    graphics.blit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), 10, 0, 8, 7, 18, 7);
                } else {
                    graphics.fillGradient(getX() + 1, getY() + 1, getX() + 7, getY() + 6, ModConfigs.CosArmorButtonInactiveGradientStart.get() | 0xFF000000, ModConfigs.CosArmorButtonInactiveGradientEnd.get() | 0xFF000000);
                    graphics.blit(GuiCosArmorInventory.COSARMOR_BUTTON_BLANK, getX(), getY(), 0, 0, 8, 7, 18, 7);
                }
            }

            default -> graphics.blit(GuiCosArmorInventory.COSARMOR_BUTTON, getX(), getY(), state ? 10 : 0, 0, 8, 7, 18, 7);
        }
    }

    @Override
    public void shiftLeft(int diffLeft) {
        setX(getX() + diffLeft);
    }

    @Override
    public void onSelectedTabChanged(boolean isInventoryOpen) {
        if (onCreativeTabChanged != null)
            onCreativeTabChanged.accept(this, isInventoryOpen);
    }
}
