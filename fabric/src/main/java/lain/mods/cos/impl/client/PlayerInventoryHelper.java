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
        return player.getInventory();
    }

    public static OptionalInt getPlayerEquipmentSlotIndex(EquipmentSlot equipmentSlot) {
        return OptionalInt.of(switch (equipmentSlot.getType()) {
            case ARMOR -> Inventory.INVENTORY_SIZE + equipmentSlot.getIndex();
            case HAND -> Inventory.SLOT_OFFHAND;
        });
    }

}
