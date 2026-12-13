package lain.mods.cos.impl.network;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class NetworkManager {
    protected final SimpleNetworkWrapper channel;

    public NetworkManager(String name) {
        if (name == null) {
            throw new IllegalArgumentException();
        }

        channel = NetworkRegistry.INSTANCE.newSimpleChannel(name);
    }

    protected final IMessageHandler<NetworkPacket, IMessage> handler = (packet, ctx) -> {
        FMLCommonHandler.instance().getWorldThread(ctx.netHandler).addScheduledTask(() -> {
            if (ctx.side == Side.CLIENT) {
                packet.handlePacketClient(ctx);
            } else {
                packet.handlePacketServer(ctx);
            }
        });

        return null;
    };

    public <T extends NetworkPacket> void registerPacket(int discriminator, Class<T> tClass) {
        if (discriminator < 0 || discriminator > 255 || tClass == null) {
            throw new IllegalArgumentException("Invalid discriminator, or tClass is invalid");
        }

        channel.registerMessage(handler, tClass, discriminator, Side.CLIENT);
        channel.registerMessage(handler, tClass, discriminator, Side.SERVER);
    }

    public <T extends NetworkPacket> void sendTo(T packet, EntityPlayerMP player) {
        if (packet == null || player == null) {
            throw new IllegalArgumentException();
        }
        channel.sendTo(packet, player);
    }

    public <T extends NetworkPacket> void sendToAll(T packet) {
        if (packet == null) {
            throw new IllegalArgumentException();
        }
        channel.sendToAll(packet);
    }

    public <T extends NetworkPacket> void sendToAllAround(T packet, NetworkRegistry.TargetPoint point) {
        if (packet == null || point == null) {
            throw new IllegalArgumentException();
        }
        channel.sendToAllAround(packet, point);
    }

    public <T extends NetworkPacket> void sendToDimension(T packet, int dimension) {
        if (packet == null) {
            throw new IllegalArgumentException();
        }
        channel.sendToDimension(packet, dimension);
    }

    public <T extends NetworkPacket> void sendToServer(T packet) {
        if (packet == null) {
            throw new IllegalArgumentException();
        }
        channel.sendToServer(packet);
    }

    public interface NetworkPacket extends IMessage {
        void handlePacketClient(MessageContext context);

        void handlePacketServer(MessageContext context);
    }
}
