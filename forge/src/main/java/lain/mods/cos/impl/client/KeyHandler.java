package lain.mods.cos.impl.client;

import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.client.gui.GuiCosArmorInventory;
import lain.mods.cos.impl.network.packet.PacketOpenCosArmorInventory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.Display;

import java.util.function.Consumer;

public enum KeyHandler {
    INSTANCE;
    public final KeyBinding keyOpenCosArmorInventory = new KeyBinding("cos.key.opencosarmorinventory", Keyboard.KEY_NONE, "cos.key.category");

    @SubscribeEvent
    public void handleClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            Minecraft mc = Minecraft.getMinecraft();
            if (!Display.isActive()) {
                return;
            }
            if (keyOpenCosArmorInventory.isPressed() && !(mc.currentScreen instanceof GuiCosArmorInventory)) {
                ModObjects.network.sendToServer(new PacketOpenCosArmorInventory());
            }
        }
    }

    public void registerEvents() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    public void registerKeyMappings(Consumer<KeyBinding> register) {
        register.accept(keyOpenCosArmorInventory);
    }
}
