package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record PayloadSetSkinArmor(int slot, boolean isSkinArmor) implements FabricPacket {
    public static final PacketType<PayloadSetSkinArmor> TYPE = PacketType.create(new ResourceLocation(ModConstants.MODID, "set_skin_toggle"), PayloadSetSkinArmor::decode);

    private static PayloadSetSkinArmor decode(FriendlyByteBuf buffer) {
        return new PayloadSetSkinArmor(
                buffer.readByte(),
                buffer.readBoolean()
        );
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeByte(this.slot());
        buf.writeBoolean(this.isSkinArmor());
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}
