package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record PayloadOpenCosArmorInventory() implements FabricPacket {
    public static final PacketType<PayloadOpenCosArmorInventory> TYPE = PacketType.create(new ResourceLocation(ModConstants.MODID, "open_cosarmor_inv"), PayloadOpenCosArmorInventory::decode);

    private static PayloadOpenCosArmorInventory decode(FriendlyByteBuf buffer) {
        return new PayloadOpenCosArmorInventory();
    }

    @Override
    public void write(FriendlyByteBuf buf) {}

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}
