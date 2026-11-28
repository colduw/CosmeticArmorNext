package lain.mods.cos.impl.network.payload;

import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

public class PayloadSyncCosArmor {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "sync_slot");

    private final UUID uuid;
    private final int slot;
    private final boolean isSkinArmor;
    private final ItemStack itemCosArmor;

    public PayloadSyncCosArmor(UUID uuid, int slot, boolean isSkinArmor, ItemStack itemCosArmor) {
        this.uuid = uuid;
        this.slot = slot;
        this.isSkinArmor = isSkinArmor;
        this.itemCosArmor = itemCosArmor;
    }

    public PayloadSyncCosArmor(UUID uuid, InventoryCosArmor inventory, int slot) {
        this(uuid, slot, inventory.isSkinArmor(slot), inventory.getStackInSlot(slot));
    }

    public static PayloadSyncCosArmor decode(FriendlyByteBuf buffer) {
        return new PayloadSyncCosArmor(
                new UUID(buffer.readLong(), buffer.readLong()),
                buffer.readByte(),
                buffer.readBoolean(),
                buffer.readItem()
        );
    }

    public UUID uuid() {
        return uuid;
    }

    public int slot() {
        return slot;
    }

    public boolean isSkinArmor() {
        return isSkinArmor;
    }

    public ItemStack itemCosArmor() {
        return itemCosArmor;
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeLong(this.uuid().getMostSignificantBits());
        buf.writeLong(this.uuid().getLeastSignificantBits());
        buf.writeByte(this.slot());
        buf.writeBoolean(this.isSkinArmor());
        buf.writeItem(this.itemCosArmor());
    }
}
