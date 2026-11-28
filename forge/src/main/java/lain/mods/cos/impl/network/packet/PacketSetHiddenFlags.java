package lain.mods.cos.impl.network.packet;

import io.netty.buffer.ByteBuf;
import lain.mods.cos.impl.InventoryManager;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.network.NetworkManager.NetworkPacket;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketSetHiddenFlags implements NetworkPacket {
    String modid;
    String identifier;
    boolean set;

    public PacketSetHiddenFlags() {
    }

    public PacketSetHiddenFlags(String modid, String identifier, boolean set) {
        this.modid = modid;
        this.identifier = identifier;
        this.set = set;
    }

    @Override
    public void handlePacketClient(MessageContext context) {
    }

    @Override
    public void handlePacketServer(MessageContext context) {
        if (InventoryManager.checkIdentifier(modid, identifier)) {
            ModObjects.invMan.getCosArmorInventory(context.getServerHandler().player.getUniqueID()).setHidden(modid, identifier, set);
        }
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        modid = ByteBufUtils.readUTF8String(buffer);
        identifier = ByteBufUtils.readUTF8String(buffer);
        set = buffer.readBoolean();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        ByteBufUtils.writeUTF8String(buffer, modid);
        ByteBufUtils.writeUTF8String(buffer, identifier);
        buffer.writeBoolean(set);
    }
}
