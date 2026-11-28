package lain.mods.cos.impl.client;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lain.mods.cos.impl.InventoryManager;
import lain.mods.cos.impl.client.gui.GuiCosArmorInventory;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.PacketBuffer;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;

import javax.annotation.Nullable;
import java.util.UUID;

public class InventoryManagerClient extends InventoryManager {
    protected final LoadingCache<UUID, InventoryCosArmor> ClientCache = CacheBuilder.newBuilder().build(new CacheLoader<UUID, InventoryCosArmor>() {
        @Override
        public InventoryCosArmor load(UUID key) {
            return new InventoryCosArmor();
        }
    });

    @Nullable
    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        return new GuiCosArmorInventory(new ContainerCosArmor(player.inventory, getCosArmorInventoryClient(player.getUniqueID()), player));
    }

    @Override
    public InventoryCosArmor getCosArmorInventoryClient(UUID uuid) {
        if (uuid == null)
            return Dummy;
        return ClientCache.getUnchecked(uuid);
    }

    @SubscribeEvent
    public void handleLoggedOut(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        ClientCache.invalidateAll();
    }
}
