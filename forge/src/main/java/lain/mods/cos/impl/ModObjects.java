package lain.mods.cos.impl;

import lain.mods.cos.impl.client.InventoryManagerClient;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.network.NetworkManager;
import lain.mods.cos.init.ModConstants;
import lain.mods.cos.init.forge.ForgeCosmeticArmorReworked;
import net.minecraft.inventory.container.ContainerType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModObjects {
    public static final Logger logger = LogManager.getLogger(ForgeCosmeticArmorReworked.class);
    public static final InventoryManager invMan = FMLEnvironment.dist.isClient() ? new InventoryManagerClient() : new InventoryManager();
    public static final NetworkManager network = new NetworkManager(new ResourceLocation(ModConstants.MODID, "main"), "4");

    public static ContainerType<ContainerCosArmor> getTypeContainerCosArmor() {
        return ForgeCosmeticArmorReworked.typeContainerCosArmor.get();
    }
}
