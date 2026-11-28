package lain.mods.cos.impl.network.packet;

import io.netty.buffer.ByteBuf;
import lain.mods.cos.impl.network.NetworkManager.NetworkPacket;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketOpenNormalInventory implements NetworkPacket {
    public PacketOpenNormalInventory() {
    }

    @Override
    public void handlePacketClient(MessageContext context) {
    }

    @Override
    public void handlePacketServer(MessageContext context) {
        context.getServerHandler().player.closeContainer();
    }

    @Override
    public void fromBytes(ByteBuf buf) {
    }

    @Override
    public void toBytes(ByteBuf buf) {
    }
}
