package lain.mods.cos.impl;

import lain.mods.cos.impl.client.InventoryManagerClient;
import lain.mods.cos.impl.network.NetworkManager;
import lain.mods.cos.init.ModConstants;
import lain.mods.cos.init.forge.ForgeCosmeticArmorReworked;
import net.minecraftforge.fml.common.FMLCommonHandler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModObjects {
    public static final Logger logger = LogManager.getLogger(ForgeCosmeticArmorReworked.class);
    public static final InventoryManager invMan = FMLCommonHandler.instance().getSide().isClient() ? new InventoryManagerClient() : new InventoryManager();
    public static final NetworkManager network = new NetworkManager("lain|nm|cos");
}
