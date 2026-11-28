package lain.mods.cos.impl.network.packet;

import io.netty.buffer.ByteBuf;
import lain.mods.cos.impl.InventoryManager;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.impl.network.NetworkManager.NetworkPacket;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.UUID;

public class PacketSyncHiddenFlags implements NetworkPacket {
    UUID uuid;
    String modid;
    String identifier;
    boolean hidden;

    public PacketSyncHiddenFlags() {
    }

    public PacketSyncHiddenFlags(UUID uuid, InventoryCosArmor inventory, String modid, String identifier) {
        this.uuid = uuid;
        this.modid = modid;
        this.identifier = identifier;
        this.hidden = inventory.isHidden(modid, identifier);
    }

    @Override
    public void handlePacketClient(MessageContext context) {
        if (InventoryManager.checkIdentifier(modid, identifier)) {
            ModObjects.invMan.getCosArmorInventoryClient(uuid).setHidden(modid, identifier, hidden);
        }
    }

    @Override
    public void handlePacketServer(MessageContext context) {
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        uuid = new UUID(buffer.readLong(), buffer.readLong());
        modid = ByteBufUtils.readUTF8String(buffer);
        identifier = ByteBufUtils.readUTF8String(buffer);
        hidden = buffer.readBoolean();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeLong(uuid.getMostSignificantBits());
        buffer.writeLong(uuid.getLeastSignificantBits());
        ByteBufUtils.writeUTF8String(buffer, modid);
        ByteBufUtils.writeUTF8String(buffer, identifier);
        buffer.writeBoolean(hidden);
    }
}
