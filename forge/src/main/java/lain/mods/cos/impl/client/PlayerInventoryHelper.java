package lain.mods.cos.impl.client;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;

import java.util.OptionalInt;

public class PlayerInventoryHelper {
    static {
        for (EntityEquipmentSlot s : EntityEquipmentSlot.values()) {
            getPlayerEquipmentSlotIndex(s);
        }
    }

    public static InventoryPlayer getPlayerInventory(EntityPlayer player) {
        return player.inventory;
    }

    public static OptionalInt getPlayerEquipmentSlotIndex(EntityEquipmentSlot equipmentSlot) {
        switch (equipmentSlot.getSlotType()) {
            case ARMOR:
                return OptionalInt.of(36 + equipmentSlot.getIndex());
            case HAND:
                return OptionalInt.of(40);
            default:
                return OptionalInt.empty();
        }
    }
}