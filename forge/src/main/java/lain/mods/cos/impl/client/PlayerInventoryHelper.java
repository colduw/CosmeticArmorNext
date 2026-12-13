package lain.mods.cos.impl.client;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.EquipmentSlotType;

import java.util.OptionalInt;

public class PlayerInventoryHelper {
    static {
        for (EquipmentSlotType s : EquipmentSlotType.values()) {
            getPlayerEquipmentSlotIndex(s);
        }
    }

    public static PlayerInventory getPlayerInventory(PlayerEntity player) {
        return player.inventory;
    }

    public static OptionalInt getPlayerEquipmentSlotIndex(EquipmentSlotType equipmentSlot) {
        switch (equipmentSlot.getType()) {
            case ARMOR:
                return OptionalInt.of(36 + equipmentSlot.getIndex());
            case HAND:
                return OptionalInt.of(40);
            default:
                return OptionalInt.empty();
        }
    }
}