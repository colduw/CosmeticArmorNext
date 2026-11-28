package lain.mods.cos.impl.network.payload;

import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;

public class PayloadSyncHiddenFlags {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "sync_flag");

    private final UUID uuid;
    private final String modid;
    private final String identifier;
    private final boolean hidden;

    public PayloadSyncHiddenFlags(UUID uuid, String modid, String identifier, boolean hidden) {
        this.uuid = uuid;
        this.modid = modid;
        this.identifier = identifier;
        this.hidden = hidden;
    }

    public PayloadSyncHiddenFlags(UUID uuid, InventoryCosArmor inventoryCosArmor, String modid, String identifier) {
        this(uuid, modid, identifier, inventoryCosArmor.isHidden(modid, identifier));
    }

    public UUID uuid() {
        return this.uuid;
    }

    public String modid() {
        return this.modid;
    }

    public String identifier() {
        return this.identifier;
    }

    public boolean hidden() {
        return this.hidden;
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
