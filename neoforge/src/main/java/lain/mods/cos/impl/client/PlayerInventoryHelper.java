package lain.mods.cos.impl.client;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;

import java.util.EnumMap;
import java.util.OptionalInt;

public class PlayerInventoryHelper {
    static {
        for (EquipmentSlot s : EquipmentSlot.values())
            getPlayerEquipmentSlotIndex(s);
    }

    public static Inventory getPlayerInventory(Player player) {
        return player.getInventory();
    }

    public static OptionalInt getPlayerEquipmentSlotIndex(EquipmentSlot equipmentSlot) {
        return switch (equipmentSlot.getType()) {
            case EquipmentSlot.Type.HUMANOID_ARMOR -> OptionalInt.of(Inventory.INVENTORY_SIZE + equipmentSlot.getIndex());
            case EquipmentSlot.Type.HAND -> OptionalInt.of(Inventory.SLOT_OFFHAND);
            default -> OptionalInt.empty();
        };
    }
}
