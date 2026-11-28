package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record PayloadOpenNormalInventory() implements FabricPacket {
    public static final PacketType<PayloadOpenNormalInventory> TYPE = PacketType.create(new ResourceLocation(ModConstants.MODID, "open_normal_inv"), PayloadOpenNormalInventory::decode);

    private static PayloadOpenNormalInventory decode(FriendlyByteBuf buffer) {
        return new PayloadOpenNormalInventory();
    }

    @Override
    public void write(FriendlyByteBuf buf) {}

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}
