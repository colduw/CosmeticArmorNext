package lain.mods.cos.impl.network.payload;

import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.init.ModConstants;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;

public record PayloadSyncHiddenFlags(UUID uuid, String modid, String identifier, boolean hidden) implements FabricPacket {
    public static final PacketType<PayloadSyncHiddenFlags> TYPE = PacketType.create(new ResourceLocation(ModConstants.MODID, "sync_flag"), PayloadSyncHiddenFlags::decode);

    public PayloadSyncHiddenFlags(UUID uuid, InventoryCosArmor inventory, String modid, String identifier) {
        this(uuid, modid, identifier, inventory.isHidden(modid, identifier));
    }

    private static PayloadSyncHiddenFlags decode(FriendlyByteBuf buffer) {
        return new PayloadSyncHiddenFlags(
                new UUID(buffer.readLong(), buffer.readLong()),
                buffer.readUtf(),
                buffer.readUtf(),
                buffer.readBoolean()
        );
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeLong(this.uuid().getMostSignificantBits());
        buf.writeLong(this.uuid().getLeastSignificantBits());
        buf.writeUtf(this.modid());
        buf.writeUtf(this.identifier());
        buf.writeBoolean(this.hidden());
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}
