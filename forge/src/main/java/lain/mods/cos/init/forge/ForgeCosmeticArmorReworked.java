package lain.mods.cos.init.forge;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.client.GuiHandler;
import lain.mods.cos.impl.client.KeyHandler;
import lain.mods.cos.impl.client.PlayerRenderHandler;
import lain.mods.cos.impl.network.packet.*;
import lain.mods.cos.init.ModConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraftforge.common.ForgeVersion;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;

import java.net.URI;

@Mod(modid = ModConstants.MODID, useMetadata = true, acceptedMinecraftVersions = "[1.12, 1.13)", updateJSON = "https://raw.githubusercontent.com/colduw/CosmeticArmorNext/refs/heads/master-neoforge/update-forge.json")
public class ForgeCosmeticArmorReworked {
    @Mod.Instance(ModConstants.MODID)
    public static ForgeCosmeticArmorReworked INSTANCE;

    private boolean pInit;
    public static final String SLOT_PLACEBACK = "cosarmor_slot_index";

    @SubscribeEvent
    public void checkClientUpdate(EntityJoinWorldEvent event) {
        if (!event.getWorld().isRemote || event.getEntity() != Minecraft.getMinecraft().player) {
            return;
        }

        if (pInit || ModConfigs.CosArmorDisableUpdateChecks) {
            return;
        }

        pInit = true;

        ModContainer container = Loader.instance().getIndexedModList().get(ModConstants.MODID);
        if (container == null) {
            return;
        }

        ForgeVersion.CheckResult result = ForgeVersion.getResult(container);
        if (result == null) {
            return;
        }

        EntityPlayer entityPlayer = (EntityPlayer) event.getEntity();
        switch (result.status) {
            case AHEAD: entityPlayer.sendStatusMessage(
                    new TextComponentTranslation("cos.init.update.ahead",
                            new TextComponentString(container.getVersion()).setStyle(new Style().setColor(TextFormatting.LIGHT_PURPLE).setBold(true))
                    ), false);
            break;
            case UP_TO_DATE: entityPlayer.sendStatusMessage(
                    new TextComponentTranslation("cos.init.update.latest",
                            new TextComponentString(container.getVersion()).setStyle(new Style().setColor(TextFormatting.LIGHT_PURPLE).setBold(true))
                    ), false);
            break;
            case BETA_OUTDATED:
            case OUTDATED:
                entityPlayer.sendStatusMessage(
                    new TextComponentTranslation("cos.init.update.behind",
                            new TextComponentString(container.getVersion()).setStyle(new Style().setColor(TextFormatting.LIGHT_PURPLE).setBold(true)),
                            new TextComponentString(result.target.toString()).setStyle(new Style().setColor(TextFormatting.LIGHT_PURPLE).setBold(true)),
                            new TextComponentString("Click here to open the CurseForge page").setStyle(new Style().setColor(TextFormatting.LIGHT_PURPLE).setBold(true).setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, URI.create("https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-next").toString()))
                    )).setStyle(new Style().setColor(TextFormatting.GOLD)), false);
            break;
            case FAILED: entityPlayer.sendStatusMessage(
                    new TextComponentTranslation("cos.init.update.error",
                            new TextComponentString("check latest.log"), // does NOT store the ex message, only in logs.
                            new TextComponentString("Click here to open the CurseForge page").setStyle(new Style().setColor(TextFormatting.LIGHT_PURPLE).setBold(true).setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, URI.create("https://www.curseforge.com/minecraft/mc-mods/cosmetic-armor-next").toString())))
                    ).setStyle(new Style().setColor(TextFormatting.RED)), false);
            break;
        }
    }

    @SubscribeEvent
    public void bye(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        pInit = false;
    }

    @Mod.EventHandler
    private void setup(FMLPreInitializationEvent event) {
        ModObjects.invMan.registerEvents();
        setupNetworkPackets();
        NetworkRegistry.INSTANCE.registerGuiHandler(this, ModObjects.invMan);
        if (event.getSide().isClient()) {
            setupClient();
        }
    }

    private void setupClient() {
        MinecraftForge.EVENT_BUS.register(this);
        GuiHandler.INSTANCE.registerEvents();
        KeyHandler.INSTANCE.registerKeyMappings(ClientRegistry::registerKeyBinding);
        KeyHandler.INSTANCE.registerEvents();
        PlayerRenderHandler.INSTANCE.registerEvents();
    }

    @Mod.EventHandler
    public void ServerStarting(FMLServerStartingEvent event) {
        ModObjects.invMan.handleRegisterCommands(event);
    }

    @Mod.EventHandler
    public void ServerStopping(FMLServerStoppingEvent event) {
        ModObjects.invMan.handleServerStopping(event);
    }

    private void setupNetworkPackets() {
        ModObjects.network.registerPacket(1, PacketSyncCosArmor.class);
        ModObjects.network.registerPacket(2, PacketSetSkinArmor.class);
        ModObjects.network.registerPacket(3, PacketOpenCosArmorInventory.class);
        ModObjects.network.registerPacket(4, PacketOpenNormalInventory.class);
        ModObjects.network.registerPacket(5, PacketSyncHiddenFlags.class);
        ModObjects.network.registerPacket(6, PacketSetHiddenFlags.class);
    }
}
