package lain.mods.cos.impl.client;

import com.mojang.blaze3d.platform.InputConstants;
import lain.mods.cos.impl.client.gui.GuiCosArmorInventory;
import lain.mods.cos.impl.network.ModPayloads;
import lain.mods.cos.impl.network.payload.PayloadOpenCosArmorInventory;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

import java.util.function.Consumer;

public enum KeyHandler {
    INSTANCE;
    public final KeyMapping keyOpenCosArmorInventory = new KeyMapping("cos.key.opencosarmorinventory", InputConstants.UNKNOWN.getValue(), "cos.key.category");
    private void handleClientTick(Minecraft mc) {
        if (!mc.isWindowActive()) {
            return;
        }
        if (keyOpenCosArmorInventory.consumeClick() && !(mc.screen instanceof GuiCosArmorInventory)) {
            ModPayloads.sendServer(PayloadOpenCosArmorInventory.TYPE, new PayloadOpenCosArmorInventory()::write);
        }
    }

    public void registerEvents() {
        ClientTickEvents.START_CLIENT_TICK.register(this::handleClientTick);
    }

    public void registerKeyMappings(Consumer<KeyMapping> register) {
        register.accept(keyOpenCosArmorInventory);
    }
}
