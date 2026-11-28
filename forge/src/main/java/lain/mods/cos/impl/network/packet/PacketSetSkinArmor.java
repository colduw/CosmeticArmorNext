package lain.mods.cos.impl.network.packet;

import io.netty.buffer.ByteBuf;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.network.NetworkManager.NetworkPacket;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketSetSkinArmor implements NetworkPacket {
    int slot;
    boolean isSkinArmor;

    public PacketSetSkinArmor() {
    }

    public PacketSetSkinArmor(int slot, boolean isSkinArmor) {
        this.slot = slot;
        this.isSkinArmor = isSkinArmor;
    }

    @Override
    public void handlePacketClient(MessageContext context) {
    }

    @Override
    public void handlePacketServer(MessageContext context) {
        ModObjects.invMan.getCosArmorInventory(context.getServerHandler().player.getUniqueID()).setSkinArmor(slot, isSkinArmor);
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        slot = buffer.readByte();
        isSkinArmor = buffer.readBoolean();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeByte(slot);
        buffer.writeBoolean(isSkinArmor);
    }
}
