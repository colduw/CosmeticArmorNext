package lain.mods.cos.impl.client;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import java.util.OptionalInt;

public class PlayerInventoryHelper {
    static {
        for (EquipmentSlot s : EquipmentSlot.values()) {
            getPlayerEquipmentSlotIndex(s);
        }
    }

    public static Inventory getPlayerInventory(Player player) {
        return player.inventory;
    }

    public static OptionalInt getPlayerEquipmentSlotIndex(EquipmentSlot equipmentSlot) {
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
