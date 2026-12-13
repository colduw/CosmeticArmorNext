package lain.mods.cos.impl.client;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;

import java.util.ArrayDeque;
import java.util.Deque;

public enum PlayerRenderHandler {
    INSTANCE;
    private static final EntityEquipmentSlot[] SLOTS = new EntityEquipmentSlot[]{EntityEquipmentSlot.FEET, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.HEAD};
    public static boolean Disabled = false;
    private final LoadingCache<Object, Deque<Runnable>> cache = CacheBuilder.newBuilder().weakKeys().build(new CacheLoader<Object, Deque<Runnable>>() {
        @Override
        public Deque<Runnable> load(Object key) {
            return new ArrayDeque<>();
        }
    });

    public void onExtractPlayerRenderState(EntityPlayer player) {
        Deque<Runnable> queue = cache.getUnchecked(player);
        restoreItems(queue);
        InventoryPlayer invPlayer = PlayerInventoryHelper.getPlayerInventory(player);

        for (EntityEquipmentSlot slot : SLOTS) {
            PlayerInventoryHelper.getPlayerEquipmentSlotIndex(slot).ifPresent(index -> {
                ItemStack stack = invPlayer.getStackInSlot(index);
                queue.add(() -> invPlayer.setInventorySlotContents(index, stack));
            });
        }

        if (Disabled) {
            return;
        }

        InventoryCosArmor invCosArmor = ModObjects.invMan.getCosArmorInventoryClient(player.getUniqueID());
        for (int i = 0; i < SLOTS.length; i++) {
            if (invCosArmor.isSkinArmor(i)) {
                PlayerInventoryHelper.getPlayerEquipmentSlotIndex(SLOTS[i]).ifPresent(index -> invPlayer.setInventorySlotContents(index, ItemStack.EMPTY));
            } else {
                ItemStack stack = invCosArmor.getStackInSlot(i);
                if (!stack.isEmpty()) {
                    PlayerInventoryHelper.getPlayerEquipmentSlotIndex(SLOTS[i]).ifPresent(index -> invPlayer.setInventorySlotContents(index, stack));
                }
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public void RenderPlayerEventCanceled(RenderPlayerEvent.Pre event) {
        if (event.isCanceled()) {
            onFinishPlayerRenderState(event.getEntityPlayer());
        }
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public void RenderPlayerEventPost(RenderPlayerEvent.Post event) {
        onFinishPlayerRenderState(event.getEntityPlayer());
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public void RenderPlayerEventPre(RenderPlayerEvent.Pre event) {
        onExtractPlayerRenderState(event.getEntityPlayer());
    }

    public void onFinishPlayerRenderState(EntityPlayer player) {
        restoreItems(cache.getUnchecked(player));
    }

    @SubscribeEvent
    public void handleLoggedOut(FMLNetworkEvent.ClientConnectedToServerEvent event) {
        Disabled = false;
    }

    public void registerEvents() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void restoreItems(Deque<Runnable> queue) {
        for (Runnable runnable = queue.poll(); runnable != null; runnable = queue.poll()) {
            try {
                runnable.run();
            } catch (Throwable e) {
                ModObjects.logger.error("Failed in restoring client player items", e);
            }
        }
    }
}
