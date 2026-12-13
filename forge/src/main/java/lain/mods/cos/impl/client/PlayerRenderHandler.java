package lain.mods.cos.impl.client;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import net.minecraft.client.entity.player.AbstractClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.common.MinecraftForge;

import java.util.ArrayDeque;
import java.util.Deque;

public enum PlayerRenderHandler {
    INSTANCE;
    private static final EquipmentSlotType[] SLOTS = new EquipmentSlotType[]{EquipmentSlotType.FEET, EquipmentSlotType.LEGS, EquipmentSlotType.CHEST, EquipmentSlotType.HEAD};
    public static boolean Disabled = false;
    private final LoadingCache<Object, Deque<Runnable>> cache = CacheBuilder.newBuilder().weakKeys().build(new CacheLoader<Object, Deque<Runnable>>() {
        @Override
        public Deque<Runnable> load(Object key) {
            return new ArrayDeque<>();
        }
    });

    public void onExtractPlayerRenderState(AbstractClientPlayerEntity player) {
        Deque<Runnable> queue = cache.getUnchecked(player);
        restoreItems(queue);
        PlayerInventory invPlayer = PlayerInventoryHelper.getPlayerInventory(player);

        for (EquipmentSlotType slot : SLOTS) {
            PlayerInventoryHelper.getPlayerEquipmentSlotIndex(slot).ifPresent(index -> {
                ItemStack stack = invPlayer.getItem(index);
                queue.add(() -> invPlayer.setItem(index, stack));
            });
        }

        if (Disabled) {
            return;
        }

        InventoryCosArmor invCosArmor = ModObjects.invMan.getCosArmorInventoryClient(player.getUUID());
        for (int i = 0; i < SLOTS.length; i++) {
            if (invCosArmor.isSkinArmor(i)) {
                PlayerInventoryHelper.getPlayerEquipmentSlotIndex(SLOTS[i]).ifPresent(index -> invPlayer.setItem(index, ItemStack.EMPTY));
            } else {
                ItemStack stack = invCosArmor.getStackInSlot(i);
                if (!stack.isEmpty()) {
                    PlayerInventoryHelper.getPlayerEquipmentSlotIndex(SLOTS[i]).ifPresent(index -> invPlayer.setItem(index, stack));
                }
            }
        }
    }

    public void onFinishPlayerRenderState(AbstractClientPlayerEntity player) {
        restoreItems(cache.getUnchecked(player));
    }

    private void handleLoggedOut(ClientPlayerNetworkEvent.LoggedOutEvent event) {
        Disabled = false;
    }

    public void registerEvents() {
        MinecraftForge.EVENT_BUS.addListener(this::handleLoggedOut);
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
