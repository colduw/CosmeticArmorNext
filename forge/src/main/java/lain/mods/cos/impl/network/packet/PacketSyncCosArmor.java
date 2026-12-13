package lain.mods.cos.impl.network.packet;

import io.netty.buffer.ByteBuf;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.impl.network.NetworkManager.NetworkPacket;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.UUID;

public class PacketSyncCosArmor implements NetworkPacket {
    UUID uuid;
    int slot;
    boolean isSkinArmor;
    ItemStack itemCosArmor;

    public PacketSyncCosArmor() {
    }

    public PacketSyncCosArmor(UUID uuid, InventoryCosArmor inventory, int slot) {
        if (uuid == null) {
            throw new IllegalArgumentException();
        }
        this.uuid = uuid;
        this.slot = slot;
        isSkinArmor = inventory.isSkinArmor(slot);
        itemCosArmor = inventory.getStackInSlot(slot);
    }

    @Override
    public void handlePacketClient(MessageContext context) {
        ModObjects.invMan.getCosArmorInventoryClient(uuid).setStackInSlot(slot, itemCosArmor);
        ModObjects.invMan.getCosArmorInventoryClient(uuid).setSkinArmor(slot, isSkinArmor);
    }

    @Override
    public void handlePacketServer(MessageContext context) {
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        uuid = new UUID(buffer.readLong(), buffer.readLong());
        slot = buffer.readByte();
        isSkinArmor = buffer.readBoolean();
        itemCosArmor = ByteBufUtils.readItemStack(buffer);
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeLong(uuid.getMostSignificantBits());
        buffer.writeLong(uuid.getLeastSignificantBits());
        buffer.writeByte(slot);
        buffer.writeBoolean(isSkinArmor);
        ByteBufUtils.writeItemStack(buffer, itemCosArmor);
    }
}
