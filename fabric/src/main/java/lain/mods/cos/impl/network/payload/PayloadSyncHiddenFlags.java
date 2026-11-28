package lain.mods.cos.impl.network.payload;

import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;

public record PayloadSyncHiddenFlags(UUID uuid, String modid, String identifier, boolean hidden) {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "sync_flag");

    public PayloadSyncHiddenFlags(UUID uuid, InventoryCosArmor inventory, String modid, String identifier) {
        this(uuid, modid, identifier, inventory.isHidden(modid, identifier));
    }

    public static PayloadSyncHiddenFlags decode(FriendlyByteBuf buffer) {
        return new PayloadSyncHiddenFlags(
                new UUID(buffer.readLong(), buffer.readLong()),
                buffer.readUtf(),
                buffer.readUtf(),
                buffer.readBoolean()
        );
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeLong(this.uuid().getMostSignificantBits());
        buf.writeLong(this.uuid().getLeastSignificantBits());
        buf.writeUtf(this.modid());
        buf.writeUtf(this.identifier());
        buf.writeBoolean(this.hidden());
    }
}
