package lain.mods.cos.impl.client.gui;

import net.minecraft.client.gui.inventory.GuiInventory;

public class InventoryScreenAccess {
    public static float getXMouse(GuiInventory screen) {
        return screen.oldMouseX;
    }

    public static float getYMouse(GuiInventory screen) {
        return screen.oldMouseY;
    }

    public static void setXMouse(GuiInventory screen, float xMouse) {
        screen.oldMouseX = xMouse;
    }

    public static void setYMouse(GuiInventory screen, float yMouse) {
        screen.oldMouseY = yMouse;
    }
}
