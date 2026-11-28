package lain.mods.cos.impl.network.packet;

import io.netty.buffer.ByteBuf;
import lain.mods.cos.impl.network.NetworkManager.NetworkPacket;
import lain.mods.cos.init.forge.ForgeCosmeticArmorReworked;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketOpenCosArmorInventory implements NetworkPacket {
    public PacketOpenCosArmorInventory() {
    }

    @Override
    public void handlePacketClient(MessageContext context) {
    }

    @Override
    public void handlePacketServer(MessageContext context) {
        EntityPlayerMP playerMP = context.getServerHandler().player;
        playerMP.openGui(ForgeCosmeticArmorReworked.INSTANCE, 1, playerMP.world, (int) playerMP.posX, (int) playerMP.posY, (int) playerMP.posZ);
    }

    @Override
    public void fromBytes(ByteBuf buf) {
    }

    @Override
    public void toBytes(ByteBuf buf) {
    }
}
