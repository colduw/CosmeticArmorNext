package lain.mods.cos.impl.network;

import lain.mods.cos.impl.InventoryManager;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.network.payload.*;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Consumer;

public class ModPayloads {
    public static void setupClient() {
        ClientPlayNetworking.registerGlobalReceiver(PayloadSyncCosArmor.TYPE, (m, l, b, s) -> {
            PayloadSyncCosArmor p = PayloadSyncCosArmor.decode(b);
            m.execute(() -> {
                ModObjects.invMan.getCosArmorInventoryClient(p.uuid()).setStackInSlot(p.slot(), p.itemCosArmor());
                ModObjects.invMan.getCosArmorInventoryClient(p.uuid()).setSkinArmor(p.slot(), p.isSkinArmor());
            });
        });

        ClientPlayNetworking.registerGlobalReceiver(PayloadSyncHiddenFlags.TYPE, (m, l, b, s) -> {
            PayloadSyncHiddenFlags p = PayloadSyncHiddenFlags.decode(b);
            m.execute(() -> {
                if (InventoryManager.checkIdentifier(p.modid(), p.identifier())) {
                    ModObjects.invMan.getCosArmorInventoryClient(p.uuid()).setHidden(p.modid(), p.identifier(), p.hidden());
                }
            });
        });
    }

    public static void setupServer() {
        ServerPlayNetworking.registerGlobalReceiver(PayloadSetSkinArmor.TYPE, (m, sp, l, b, s) -> {
            PayloadSetSkinArmor p = PayloadSetSkinArmor.decode(b);
            m.execute(() -> ModObjects.invMan.getCosArmorInventory(sp.getUUID()).setSkinArmor(p.slot(), p.isSkinArmor()));
        });
        ServerPlayNetworking.registerGlobalReceiver(PayloadOpenCosArmorInventory.TYPE, (m, sp, l, b, s) -> m.execute(() -> sp.openMenu(ModObjects.invMan.getCosArmorInventory(sp.getUUID()))));
        ServerPlayNetworking.registerGlobalReceiver(PayloadOpenNormalInventory.TYPE, (m, sp, l, b, s) -> m.execute(sp::doCloseContainer));
        ServerPlayNetworking.registerGlobalReceiver(PayloadSetHiddenFlags.TYPE, (m, sp, l, b, s) -> {
            PayloadSetHiddenFlags p = PayloadSetHiddenFlags.decode(b);
            m.execute(() -> {
                if (InventoryManager.checkIdentifier(p.modid(), p.identifier())) {
                    ModObjects.invMan.getCosArmorInventory(sp.getUUID()).setHidden(p.modid(), p.identifier(), p.hidden());
                }
            });
        });
    }

    public static void send(ServerPlayer player, ResourceLocation id, Consumer<FriendlyByteBuf> consumer) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        consumer.accept(buf);
        ServerPlayNetworking.send(player, id, buf);
    }

    public static void sendServer(ResourceLocation id, Consumer<FriendlyByteBuf> consumer) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        consumer.accept(buf);
        ClientPlayNetworking.send(id, buf);
    }
}
