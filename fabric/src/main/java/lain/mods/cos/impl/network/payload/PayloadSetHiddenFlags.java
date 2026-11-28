package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record PayloadSetHiddenFlags(String modid, String identifier, boolean hidden) implements FabricPacket {
    public static final PacketType<PayloadSetHiddenFlags> TYPE = PacketType.create(new ResourceLocation(ModConstants.MODID, "set_flag"), PayloadSetHiddenFlags::decode);

    private static PayloadSetHiddenFlags decode(FriendlyByteBuf buffer) {
        return new PayloadSetHiddenFlags(
                buffer.readUtf(),
                buffer.readUtf(),
                buffer.readBoolean()
        );
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeUtf(this.modid(), Short.MAX_VALUE);
        buf.writeUtf(this.identifier(), Short.MAX_VALUE);
        buf.writeBoolean(this.hidden());
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}
