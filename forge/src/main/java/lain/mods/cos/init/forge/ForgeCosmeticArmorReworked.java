package lain.mods.cos.init.forge;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.client.GuiHandler;
import lain.mods.cos.impl.client.KeyHandler;
import lain.mods.cos.impl.client.PlayerRenderHandler;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.network.packet.*;
import lain.mods.cos.init.ModConstants;
import net.minecraft.inventory.container.ContainerType;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.extensions.IForgeContainerType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.fml.VersionChecker;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.net.URI;
import java.util.Optional;

@Mod(ModConstants.MODID)
public class ForgeCosmeticArmorReworked {
    private static final DeferredRegister<ContainerType<?>> MENU = DeferredRegister.create(ForgeRegistries.CONTAINERS, ModConstants.MODID);
    public static final RegistryObject<ContainerType<ContainerCosArmor>> typeContainerCosArmor = MENU.register("inventorycosarmor", () -> IForgeContainerType.create(ModObjects.invMan::createContainerClient));

    public static final String SLOT_PLACEBACK = "cosarmor_slot_index";
    protected void checkClientUpdate(ClientPlayerNetworkEvent.LoggedInEvent event) {
        if (ModConfigs.CosArmorDisableUpdateChecks.get()) {
            return;
        }

        Optional<? extends ModContainer> tempContainer = ModList.get().getModContainerById(ModConstants.MODID);
        if (!tempContainer.isPresent()) {
            return;
        }

        ModContainer container = tempContainer.get();
        VersionChecker.CheckResult result = VersionChecker.getResult(container.getModInfo());
        if (result == null) {
            return;
        }

        switch (result.status) {
            case AHEAD: event.getPlayer().displayClientMessage(
                    new TranslationTextComponent("cos.init.update.ahead",
                            new StringTextComponent(container.getModInfo().getVersion().toString()).withStyle(TextFormatting.LIGHT_PURPLE).withStyle(TextFormatting.BOLD)
                    ), false);
            break;
            case UP_TO_DATE: event.getPlayer().displayClientMessage(
                    new TranslationTextComponent("cos.init.update.latest",
                            new StringTextComponent(container.getModInfo().getVersion().toString()).withStyle(TextFormatting.LIGHT_PURPLE).withStyle(TextFormatting.BOLD)
                    ), false);
            break;
            case BETA_OUTDATED:
            case OUTDATED:
                event.getPlayer().displayClientMessage(
                    new TranslationTextComponent("cos.init.update.behind",
                            new StringTextComponent(container.getModInfo().getVersion().toString()).withStyle(TextFormatting.LIGHT_PURPLE).withStyle(TextFormatting.BOLD),
                            new StringTextComponent(result.target.toString()).withStyle(TextFormatting.LIGHT_PURPLE).withStyle(TextFormatting.BOLD),
                            new StringTextComponent("Click here to open the CurseForge page").withStyle(TextFormatting.LIGHT_PURPLE).withStyle(TextFormatting.BOLD)
                                            .withStyle(c->c.withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, URI.create("https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-next").toString())))
                            )
                            .withStyle(TextFormatting.GOLD), false);
            break;
            case FAILED: event.getPlayer().displayClientMessage(
                    new TranslationTextComponent("cos.init.update.error",
                            new StringTextComponent("check latest.log"), // does NOT store the ex message, only in logs.
                            new StringTextComponent("Click here to open the CurseForge page").withStyle(TextFormatting.LIGHT_PURPLE).withStyle(TextFormatting.BOLD)
                                    .withStyle(c->c.withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, URI.create("https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-next").toString())))
                    ).withStyle(TextFormatting.RED), false);
            break;
        }
    }

    public ForgeCosmeticArmorReworked() {
        IEventBus busGroup = FMLJavaModLoadingContext.get().getModEventBus();
        MENU.register(busGroup);
        busGroup.addListener(this::setup);
        busGroup.addListener(this::setupClient);
        if (FMLEnvironment.dist.isClient()) {
            MinecraftForge.EVENT_BUS.addListener(this::checkClientUpdate);
        }
        
        ModConfigs.registerConfigs();
    }

    private void setup(FMLCommonSetupEvent event) {
        ModObjects.invMan.registerEvents();
        setupNetworkPackets();
    }

    private void setupClient(FMLClientSetupEvent event) {
        ModObjects.invMan.registerEventsClient();
        event.enqueueWork(GuiHandler.INSTANCE::registerEvents);
        KeyHandler.INSTANCE.registerKeyMappings(ClientRegistry::registerKeyBinding);
        KeyHandler.INSTANCE.registerEvents();
        PlayerRenderHandler.INSTANCE.registerEvents();
    }

    private void setupNetworkPackets() {
        ModObjects.network.registerPacket(1, PacketSyncCosArmor.class, PacketSyncCosArmor::new);
        ModObjects.network.registerPacket(2, PacketSetSkinArmor.class, PacketSetSkinArmor::new);
        ModObjects.network.registerPacket(3, PacketOpenCosArmorInventory.class, PacketOpenCosArmorInventory::new);
        ModObjects.network.registerPacket(4, PacketOpenNormalInventory.class, PacketOpenNormalInventory::new);
        ModObjects.network.registerPacket(5, PacketSyncHiddenFlags.class, PacketSyncHiddenFlags::new);
        ModObjects.network.registerPacket(6, PacketSetHiddenFlags.class, PacketSetHiddenFlags::new);
    }
}
