package lain.mods.cos.init.fabric;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.network.ModPayloads;
import lain.mods.cos.init.ModConstants;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.screenhandler.v1.ScreenHandlerRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;

public class FabricCosmeticArmorReworked implements ModInitializer {
    public static final MenuType<ContainerCosArmor> typeContainerCosArmor = ScreenHandlerRegistry.registerSimple(new ResourceLocation(ModConstants.MODID, "inventorycosarmor"), ModObjects.invMan::createContainerClient);

    @Override
    public void onInitialize() {
        ModObjects.invMan.registerEvents();
        ModPayloads.setupServer();
        ModConfigs.registerConfigs();
    }
}
