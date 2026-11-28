package lain.mods.cos.impl.network.payload;

import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.init.ModConstants;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

public record PayloadSyncCosArmor(UUID uuid, int slot, boolean isSkinArmor, ItemStack itemCosArmor) implements FabricPacket {
    public static final PacketType<PayloadSyncCosArmor> TYPE = PacketType.create(new ResourceLocation(ModConstants.MODID, "sync_slot"), PayloadSyncCosArmor::decode);

    public PayloadSyncCosArmor(UUID uuid, InventoryCosArmor inventory, int slot) {
        this(uuid, slot, inventory.isSkinArmor(slot), inventory.getStackInSlot(slot));
    }

    private static PayloadSyncCosArmor decode(FriendlyByteBuf buffer) {
        return new PayloadSyncCosArmor(
                new UUID(buffer.readLong(), buffer.readLong()),
                buffer.readByte(),
                buffer.readBoolean(),
                buffer.readItem()
        );
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeLong(this.uuid().getMostSignificantBits());
        buf.writeLong(this.uuid().getLeastSignificantBits());
        buf.writeByte(this.slot());
        buf.writeBoolean(this.isSkinArmor());
        buf.writeItem(this.itemCosArmor());
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}
