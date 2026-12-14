package lain.mods.cos.impl.network;

import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.network.payload.*;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class ModPayloads {
    public static void setupClient() {
        ClientPlayNetworking.registerGlobalReceiver(PayloadSyncCosArmor.TYPE, (p, c, s) -> {
            ModObjects.invMan.getCosArmorInventoryClient(p.uuid()).setStackInSlot(p.slot(), p.itemCosArmor());
            ModObjects.invMan.getCosArmorInventoryClient(p.uuid()).setSkinArmor(p.slot(), p.isSkinArmor());
        });
    }

    public static void setupServer() {
        ServerPlayNetworking.registerGlobalReceiver(PayloadSetSkinArmor.TYPE, (p, c, s) -> ModObjects.invMan.getCosArmorInventory(c.getUUID()).setSkinArmor(p.slot(), p.isSkinArmor()));
        ServerPlayNetworking.registerGlobalReceiver(PayloadOpenCosArmorInventory.TYPE, (p, c, s) -> c.openMenu(ModObjects.invMan.getCosArmorInventory(c.getUUID())));
        ServerPlayNetworking.registerGlobalReceiver(PayloadOpenNormalInventory.TYPE, (p, c, s) -> c.doCloseContainer());
    }
}
