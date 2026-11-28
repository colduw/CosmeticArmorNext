package lain.mods.cos.impl.client;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.client.gui.*;
import lain.mods.cos.impl.network.packet.PacketOpenCosArmorInventory;
import lain.mods.cos.impl.network.packet.PacketOpenNormalInventory;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.resources.I18n;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public enum GuiHandler {
    INSTANCE;

    private int lastLeft;
    private boolean lastInventoryOpen;

    @SubscribeEvent
    public void handleGuiDrawPre(GuiScreenEvent.DrawScreenEvent.Pre event) {
        if (event.getGui() instanceof GuiContainer) {
            GuiContainer screen = (GuiContainer) event.getGui();
            if (lastLeft != screen.getGuiLeft()) {
                int diffLeft = screen.getGuiLeft() - lastLeft;
                lastLeft = screen.getGuiLeft();
                screen.buttonList.stream().filter(IShiftingWidget.class::isInstance).map(IShiftingWidget.class::cast).forEach(b -> b.shiftLeft(diffLeft));
            }
            if (event.getGui() instanceof GuiContainerCreative) {
                boolean isInventoryOpen = ((GuiContainerCreative) event.getGui()).getSelectedTabIndex() == CreativeTabs.INVENTORY.getIndex();
                if (lastInventoryOpen != isInventoryOpen) {
                    lastInventoryOpen = isInventoryOpen;
                    screen.buttonList.stream().filter(ICreativeInvWidget.class::isInstance).map(ICreativeInvWidget.class::cast).forEach(b -> b.onSelectedTabChanged(isInventoryOpen));
                }
            }
        }
    }

    @SubscribeEvent
    public void handleGuiInitPost(GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() != event.getGui().mc.currentScreen) {
            return;
        }

        if (event.getGui() instanceof GuiContainer) {
            GuiContainer screen = (GuiContainer) event.getGui();
            lastLeft = screen instanceof GuiContainerCreative ? 0 : screen.getGuiLeft();
            lastInventoryOpen = true;
        }

        if (event.getGui() instanceof GuiInventory || event.getGui() instanceof GuiCosArmorInventory) {
            GuiContainer screen = (GuiContainer) event.getGui();

            if (!ModConfigs.CosArmorGuiButton_Hidden) {
                event.getButtonList().add(new GuiCosArmorButton(
                        222,
                        screen.getGuiLeft() + ModConfigs.CosArmorGuiButton_Left/* 65 */,
                        screen.getGuiTop() + ModConfigs.CosArmorGuiButton_Top/* 67 */,
                        10, 10,
                        event.getGui() instanceof GuiCosArmorInventory ?
                                I18n.format("cos.gui.buttonnormal") :
                                I18n.format("cos.gui.buttoncos"),
                        button -> {
                            if (screen instanceof GuiCosArmorInventory) {
                                GuiInventory newGui = new GuiInventory(screen.mc.player);
                                screen.mc.player.openContainer = screen.mc.player.inventoryContainer;
                                InventoryScreenAccess.setXMouse(newGui, ((GuiCosArmorInventory) screen).oldMouseX);
                                InventoryScreenAccess.setYMouse(newGui, ((GuiCosArmorInventory) screen).oldMouseY);
                                screen.mc.displayGuiScreen(newGui);
                                ModObjects.network.sendToServer(new PacketOpenNormalInventory());
                            } else {
                                ModObjects.network.sendToServer(new PacketOpenCosArmorInventory());
                            }
                        },
                        null));
            }
            if (!ModConfigs.CosArmorToggleButton_Hidden) {
                event.getButtonList().add(new GuiCosArmorToggleButton(
                        223,
                        screen.getGuiLeft() + ModConfigs.CosArmorToggleButton_Left/* 59 */,
                        screen.getGuiTop() + ModConfigs.CosArmorToggleButton_Top/* 72 */,
                        5, 5,
                        "",
                        PlayerRenderHandler.Disabled ? 1 : 0,
                        button -> {
                            PlayerRenderHandler.Disabled = !PlayerRenderHandler.Disabled;
                            ((GuiCosArmorToggleButton) button).state = PlayerRenderHandler.Disabled ? 1 : 0;
                        }));
            }
        } else if (event.getGui() instanceof GuiContainerCreative) {
            GuiContainerCreative screen = (GuiContainerCreative) event.getGui();
            if (!ModConfigs.CosArmorCreativeGuiButton_Hidden) {
                event.getButtonList().add(new GuiCosArmorButton(
                        224,
                        /*screen.leftPos + */ModConfigs.CosArmorCreativeGuiButton_Left/* 95 */,
                        screen.getGuiTop() + ModConfigs.CosArmorCreativeGuiButton_Top/* 38 */,
                        10, 10,
                        I18n.format("cos.gui.buttoncos"),
                        button -> ModObjects.network.sendToServer(new PacketOpenCosArmorInventory()),
                        (button, isInventoryOpen) -> button.visible = isInventoryOpen));
            }
        }
    }

    public void registerEvents() {
        MinecraftForge.EVENT_BUS.register(this);
    }
}
