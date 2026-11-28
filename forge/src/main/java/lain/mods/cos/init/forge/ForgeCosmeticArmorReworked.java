package lain.mods.cos.init.forge;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.client.GuiHandler;
import lain.mods.cos.impl.client.KeyHandler;
import lain.mods.cos.impl.client.PlayerRenderHandler;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.network.packet.*;
import lain.mods.cos.init.ModConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.client.ClientRegistry;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.VersionChecker;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.net.URI;

@Mod(ModConstants.MODID)
public class ForgeCosmeticArmorReworked {
    private static final DeferredRegister<MenuType<?>> MENU = DeferredRegister.create(ForgeRegistries.CONTAINERS, ModConstants.MODID);
    public static final RegistryObject<MenuType<ContainerCosArmor>> typeContainerCosArmor = MENU.register("inventorycosarmor", () -> IForgeMenuType.create(ModObjects.invMan::createContainerClient));

    public static final String SLOT_PLACEBACK = "cosarmor_slot_index";
    protected void checkClientUpdate(ClientPlayerNetworkEvent.LoggedInEvent event) {
        if (ModConfigs.CosArmorDisableUpdateChecks.get()) {
            return;
        }

        var tempContainer = ModList.get().getModContainerById(ModConstants.MODID);
        if (tempContainer.isEmpty()) {
            return;
        }

        ModContainer container = tempContainer.get();
        VersionChecker.CheckResult result = VersionChecker.getResult(container.getModInfo());
        if (result == null) {
            return;
        }

        switch (result.status()) {
            case AHEAD -> event.getPlayer().displayClientMessage(
                    new TranslatableComponent("cos.init.update.ahead",
                            new TextComponent(container.getModInfo().getVersion().toString()).withStyle(ChatFormatting.LIGHT_PURPLE).withStyle(ChatFormatting.BOLD)
                    ), false
            );
            case UP_TO_DATE -> event.getPlayer().displayClientMessage(
                    new TranslatableComponent("cos.init.update.latest",
                            new TextComponent(container.getModInfo().getVersion().toString()).withStyle(ChatFormatting.LIGHT_PURPLE).withStyle(ChatFormatting.BOLD)
                    ), false
            );
            case BETA_OUTDATED, OUTDATED -> event.getPlayer().displayClientMessage(
                    new TranslatableComponent("cos.init.update.behind",
                            new TextComponent(container.getModInfo().getVersion().toString()).withStyle(ChatFormatting.LIGHT_PURPLE).withStyle(ChatFormatting.BOLD),
                            new TextComponent(result.target().toString()).withStyle(ChatFormatting.LIGHT_PURPLE).withStyle(ChatFormatting.BOLD),
                            new TextComponent("Click here to open the CurseForge page").withStyle(ChatFormatting.LIGHT_PURPLE).withStyle(ChatFormatting.BOLD)
                                            .withStyle(c->c.withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, URI.create("https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-next").toString())))
                            )
                            .withStyle(ChatFormatting.GOLD), false
            );
            case FAILED -> event.getPlayer().displayClientMessage(
                    new TranslatableComponent("cos.init.update.error",
                            new TextComponent("check latest.log"), // does NOT store the ex message, only in logs.
                            new TextComponent("Click here to open the CurseForge page").withStyle(ChatFormatting.LIGHT_PURPLE).withStyle(ChatFormatting.BOLD)
                                    .withStyle(c->c.withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, URI.create("https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-next").toString())))
                    ).withStyle(ChatFormatting.RED), false
            );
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
