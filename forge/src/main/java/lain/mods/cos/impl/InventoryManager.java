package lain.mods.cos.impl;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lain.mods.cos.api.event.CosArmorDeathDrops;
import lain.mods.cos.impl.inventory.ContainerCosArmor;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.impl.network.packet.PacketSyncCosArmor;
import lain.mods.cos.impl.network.packet.PacketSyncHiddenFlags;
import lain.mods.cos.init.forge.ForgeCosmeticArmorReworked;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.network.PacketBuffer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.File;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class InventoryManager implements IGuiHandler {
    protected static final InventoryCosArmor Dummy = new InventoryCosArmor() {

        @Override
        @Nonnull
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return ItemStack.EMPTY;
        }

        @Override
        @Nonnull
        public ItemStack getStackInSlot(int slot) {
            return ItemStack.EMPTY;
        }

        @Override
        @Nonnull
        public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
            return stack;
        }

        @Override
        public boolean isHidden(String modid, String identifier) {
            return false;
        }

        @Override
        public boolean isSkinArmor(int slot) {
            return false;
        }

        @Override
        protected void onContentsChanged(int slot) {
        }

        @Override
        protected void onLoad() {
        }

        @Override
        public boolean setHidden(String modid, String identifier, boolean set) {
            return false;
        }

        @Override
        public void setSkinArmor(int slot, boolean enabled) {
        }

        @Override
        public void setStackInSlot(int slot, @Nonnull ItemStack stack) {
        }

        @Override
        public void setUpdateListener(ContentsChangeListener listener) {
        }

        @Override
        public void setUpdateListener(HiddenFlagsChangeListener listener) {
        }

    };

    protected static final Random RANDOM = new Random();

    protected final LoadingCache<UUID, InventoryCosArmor> CommonCache = CacheBuilder.newBuilder().build(new CacheLoader<UUID, InventoryCosArmor>() {

        @Override
        public InventoryCosArmor load(UUID key) {
            InventoryCosArmor inventory = new InventoryCosArmor();
            inventory.setUpdateListener((inv, slot) -> onInventoryChanged(key, inv, slot));
            inventory.setUpdateListener((inv, modid, identifier) -> onHiddenFlagsChanged(key, inv, modid, identifier));
            loadInventory(key, inventory);
            return inventory;
        }

    });

    public static boolean checkIdentifier(String modid, String identifier) {
        if (modid == null || modid.isEmpty() || identifier == null || identifier.isEmpty() || !Loader.isModLoaded(modid))
            return false;

        return false;
    }

    public ContainerCosArmor createContainerClient(int windowId, EntityPlayer invPlayer, PacketBuffer extraData) {
        throw new UnsupportedOperationException();
    }

    @Nonnull
    public InventoryCosArmor getCosArmorInventory(UUID uuid) {
        if (uuid == null)
            return Dummy;
        return CommonCache.getUnchecked(uuid);
    }

    @Nonnull
    public InventoryCosArmor getCosArmorInventoryClient(UUID uuid) {
        throw new UnsupportedOperationException();
    }

    protected File getDataFile(UUID uuid) {
        return new File(new File(DimensionManager.getCurrentSaveRootDirectory(), "playerdata"), uuid + ".cosarmor");
    }

    @SubscribeEvent
    public void handlePlayerDrops(LivingDropsEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            if (event.getEntityLiving().isServerWorld() && !event.getEntity().world.getGameRules().getBoolean("keepInventory") && !ModConfigs.CosArmorKeepThroughDeath) {
                InventoryCosArmor inv = getCosArmorInventory(event.getEntity().getUniqueID());
                if (MinecraftForge.EVENT_BUS.post(new CosArmorDeathDrops((EntityPlayer) event.getEntity(), inv)))
                    return;
                for (int i = 0; i < inv.getSlots(); i++) {
                    ItemStack stack = inv.getStackInSlot(i).copy();
                    if (stack.isEmpty())
                        continue;

                    if ((Loader.isModLoaded("corpse") || Loader.isModLoaded("gravestone")) && !ModConfigs.CosArmorDisableGraveStoneCorpseCompat) {
                        stack.setTagInfo(ForgeCosmeticArmorReworked.SLOT_PLACEBACK, new NBTTagInt(i));
                    }

                    float fX = RANDOM.nextFloat() * 0.75F + 0.125F;
                    float fY = RANDOM.nextFloat() * 0.75F;
                    float fZ = RANDOM.nextFloat() * 0.75F + 0.125F;
                    while (!stack.isEmpty()) {
                        EntityItem entity = new EntityItem(event.getEntity().world, event.getEntity().posX + (double) fX, event.getEntity().posY + (double) fY, event.getEntity().posZ + (double) fZ, stack.splitStack(RANDOM.nextInt(21) + 10));
                        entity.motionX = RANDOM.nextGaussian() * (double) 0.05F;
                        entity.motionY = RANDOM.nextGaussian() * (double) 0.05F + (double) 0.2F;
                        entity.motionZ = RANDOM.nextGaussian() * (double) 0.05F;
                        event.getDrops().add(entity);
                    }

                    inv.setStackInSlot(i, ItemStack.EMPTY);
                }
            }
        }
    }

    @SubscribeEvent
    public void handleItemPickup(EntityItemPickupEvent event) {
        if (ModConfigs.CosArmorDisableGraveStoneCorpseCompat) {
            return;
        }

        if (refundGraveCorpse(event.getEntityPlayer(), event.getItem().getItem())) {
            event.getItem().setDead();
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void handleContainerClose(PlayerContainerEvent.Close event) {
        if (ModConfigs.CosArmorDisableGraveStoneCorpseCompat) {
            return;
        }

        for (ItemStack stack : event.getEntityPlayer().inventory.mainInventory) {
            refundGraveCorpse(event.getEntityPlayer(), stack);
        }

        if (event.getEntityPlayer() instanceof EntityPlayerMP) {
            ((EntityPlayerMP) event.getEntityPlayer()).sendContainerToPlayer(event.getEntityPlayer().inventoryContainer);
        }
    }

    protected boolean refundGraveCorpse(EntityPlayer player, ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null || !tag.hasKey(ForgeCosmeticArmorReworked.SLOT_PLACEBACK, Constants.NBT.TAG_INT)) {
            return false;
        }

        int slot = tag.getInteger(ForgeCosmeticArmorReworked.SLOT_PLACEBACK);
        tag.removeTag(ForgeCosmeticArmorReworked.SLOT_PLACEBACK);

        InventoryCosArmor inventoryCosArmor = getCosArmorInventory(player.getUniqueID());

        if (!inventoryCosArmor.getStackInSlot(slot).isEmpty()) {
            return false;
        }

        inventoryCosArmor.setStackInSlot(slot, stack.copy());
        stack.setCount(0);
        return true;
    }

    @SubscribeEvent
    public void handlePlayerLoggedIn(PlayerLoggedInEvent event) {
        CommonCache.invalidate(event.player.getUniqueID());
        getCosArmorInventory(event.player.getUniqueID());

        if (event.player instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP) event.player;
            for (EntityPlayerMP other : FMLCommonHandler.instance().getMinecraftServerInstance().getPlayerList().getPlayers()) {
                if (other == player)
                    continue;
                UUID uuid = other.getUniqueID();
                InventoryCosArmor inv = getCosArmorInventory(uuid);
                for (int i = 0; i < inv.getSlots(); i++)
                    ModObjects.network.sendTo(new PacketSyncCosArmor(uuid, inv, i), player);
                inv.forEachHidden((modid, identifier) -> ModObjects.network.sendTo(new PacketSyncHiddenFlags(uuid, inv, modid, identifier), player));
            }
        }
    }

    @SubscribeEvent
    public void handlePlayerLoggedOut(PlayerLoggedOutEvent event) {
        UUID uuid;
        InventoryCosArmor inv;
        if ((inv = CommonCache.getIfPresent(uuid = event.player.getUniqueID())) != null) {
            saveInventory(uuid, inv);
            CommonCache.invalidate(uuid);
        }
    }

    public void handleRegisterCommands(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandBase() {
            @Override
            public String getName() {
                return "clearcosarmor";
            }

            @Override
            public String getUsage(ICommandSender sender) {
                return "/clearcosarmor [player(s)]";
            }

            @Override
            public int getRequiredPermissionLevel() {
                return 2;
            }

            @Override
            public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
                if (args.length == 0) {
                    int count = 0;
                    EntityPlayerMP player = getCommandSenderAsPlayer(sender);
                    InventoryCosArmor inventoryCosArmor = getCosArmorInventory(player.getUniqueID());
                    for (int i = 0; i < inventoryCosArmor.getContainerSize(); i++) {
                        count += inventoryCosArmor.extractItem(i, Integer.MAX_VALUE, false).getCount();
                    }

                    final int result = count;
                    notifyCommandListener(sender, this, "cos.command.clearcosarmor.success.single", result, player.getDisplayName());
                    sender.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, result);
                } else {
                    int count = 0;
                    List<EntityPlayerMP> players = getPlayers(server, sender, args[0]);
                    for (EntityPlayerMP player : players) {
                        InventoryCosArmor inventoryCosArmor = getCosArmorInventory(player.getUniqueID());
                        for (int i = 0; i < inventoryCosArmor.getContainerSize(); i++) {
                            count += inventoryCosArmor.extractItem(i, Integer.MAX_VALUE, false).getCount();
                        }
                    }

                    final int result = count;
                    if (players.size() == 1) {
                        notifyCommandListener(sender, this, "cos.command.clearcosarmor.success.single", result, players.get(0).getDisplayName());
                    } else {
                        notifyCommandListener(sender, this, "cos.command.clearcosarmor.success.multiple", result, players.size());
                    }

                    sender.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, result);
                }
            }
        });

        if (!ModConfigs.CosArmorDisableCosHatCommand) {
            event.registerServerCommand(new CommandBase() {
                @Override
                public String getName() {
                    return "coshat";
                }

                @Override
                public boolean checkPermission(MinecraftServer p_184882_1_, ICommandSender p_184882_2_) {
                    return true;
                }

                @Override
                public String getUsage(ICommandSender sender) {
                    return "/coshat";
                }

                @Override
                public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
                    EntityPlayerMP player = getCommandSenderAsPlayer(sender);
                    InventoryCosArmor inv = getCosArmorInventory(player.getUniqueID());
                    ItemStack stack1 = player.getItemStackFromSlot(EntityEquipmentSlot.MAINHAND);
                    ItemStack stack2 = inv.getStackInSlot(3);
                    player.setItemStackToSlot(EntityEquipmentSlot.MAINHAND, stack2);
                    inv.setStackInSlot(3, stack1);
                }
            });
        }
    }

    @SubscribeEvent
    public void handleSaveToFile(PlayerEvent.SaveToFile event) {
        UUID uuid;
        InventoryCosArmor inv;
        if ((inv = CommonCache.getIfPresent(uuid = UUID.fromString(event.getPlayerUUID()))) != null)
            saveInventory(uuid, inv);
    }

    public void handleServerStopping(FMLServerStoppingEvent event) {
        ModObjects.logger.debug("Server is stopping... try to save all still loaded CosmeticArmor data");
        CommonCache.asMap().forEach((key, value) -> {
            ModObjects.logger.debug(key);
            saveInventory(key, value);
        });
        CommonCache.invalidateAll();
    }

    protected void loadInventory(UUID uuid, InventoryCosArmor inventory) {
        if (inventory == Dummy)
            return;
        try {
            File file = getDataFile(uuid);
            if (file.exists()) {
                NBTTagCompound fileData = CompressedStreamTools.read(file);
                if (fileData != null) {
                    inventory.deserializeNBT(fileData);
                }
            }
        } catch (Throwable t) {
            ModObjects.logger.fatal("Failed to load CosmeticArmor data", t);
        }
    }

    protected void onHiddenFlagsChanged(UUID uuid, InventoryCosArmor inventory, String modid, String identifier) {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server.isDedicatedServer())
            ModObjects.network.sendToAll(new PacketSyncHiddenFlags(uuid, inventory, modid, identifier));
        else
            server.getPlayerList().getPlayers().forEach(player -> ModObjects.network.sendTo(new PacketSyncHiddenFlags(uuid, inventory, modid, identifier), player));
    }

    protected void onInventoryChanged(UUID uuid, InventoryCosArmor inventory, int slot) {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server.isDedicatedServer())
            ModObjects.network.sendToAll(new PacketSyncCosArmor(uuid, inventory, slot));
        else
            server.getPlayerList().getPlayers().forEach(player -> ModObjects.network.sendTo(new PacketSyncCosArmor(uuid, inventory, slot), player));
    }

    public void registerEvents() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    public void registerEventsClient() {
        throw new UnsupportedOperationException();
    }

    protected void saveInventory(UUID uuid, InventoryCosArmor inventory) {
        if (inventory == Dummy)
            return;
        try {
            CompressedStreamTools.write(inventory.serializeNBT(), getDataFile(uuid));
        } catch (Throwable t) {
            ModObjects.logger.fatal("Failed to save CosmeticArmor data", t);
        }
    }

    @Nullable
    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        return new ContainerCosArmor(player.inventory, getCosArmorInventory(player.getUniqueID()), player);
    }

    @Nullable
    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        return null;
    }
}
