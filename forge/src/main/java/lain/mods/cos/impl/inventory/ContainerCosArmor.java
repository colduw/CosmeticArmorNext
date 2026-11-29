package lain.mods.cos.impl.inventory;

import lain.mods.cos.impl.ModConfigs;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.*;

import javax.annotation.Nullable;

public class ContainerCosArmor extends ContainerPlayer {
    private static final EntityEquipmentSlot[] SLOT_IDS = new EntityEquipmentSlot[]{EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET};

    public ContainerCosArmor(InventoryPlayer invPlayer, InventoryCosArmor invCosArmor, EntityPlayer player) {
        super(invPlayer, !player.world.isRemote, player);

        // OffHand
        if (player.world.isRemote && ModConfigs.CosArmorVerticalSlots) {
            inventorySlots.get(45).xPos = 98;
        }

        // CosmeticArmor
        for (int i = 0; i < 4; i++) {
            final EntityEquipmentSlot equipmentslottype = SLOT_IDS[i];
            final int j = i;

            int slotXPosition = 98 + i * 18;
            int slotYPosition = 62;

            if (player.world.isRemote && ModConfigs.CosArmorVerticalSlots) {
                slotXPosition = 77;
                slotYPosition = 8 + i * 18;
            }

            addSlotToContainer(new Slot(invCosArmor, 3 - i, slotXPosition, slotYPosition) {
                @Override
                public int getSlotStackLimit() {
                    return 1;
                }

                @Nullable
                @Override
                public String getSlotTexture() {
                    return ItemArmor.EMPTY_SLOT_NAMES[equipmentslottype.getIndex()];
                }

                @Override
                public boolean isItemValid(ItemStack itemStack) {
                    if (itemStack.isEmpty()) {
                        return false;
                    }

                    return itemStack.getItem().isValidArmor(itemStack, SLOT_IDS[j], player);
                }
            });
        }
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int slotIndex) {
        ItemStack stack = ItemStack.EMPTY;
        Slot slot = inventorySlots.get(slotIndex);

        if (slot != null && slot.getHasStack()) {
            ItemStack stack1 = slot.getStack();
            stack = stack1.copy();
            EntityEquipmentSlot desiredSlot = EntityLiving.getSlotForItemStack(stack);

            if (slotIndex == 0) // CraftingResult
            {
                if (!mergeItemStack(stack1, 9, 45, true))
                    return ItemStack.EMPTY;

                slot.onSlotChange(stack1, stack);
            } else if ((slotIndex >= 1) && (slotIndex < 5)) // CraftingGrid
            {
                if (!mergeItemStack(stack1, 9, 45, false))
                    return ItemStack.EMPTY;
            } else if ((slotIndex >= 5) && (slotIndex < 9)) // NormalArmor
            {
                if (!mergeItemStack(stack1, 9, 45, false))
                    return ItemStack.EMPTY;
            } else if ((slotIndex >= 46) && (slotIndex < 50)) // CosmeticArmor
            {
                if (!mergeItemStack(stack1, 9, 45, false))
                    return ItemStack.EMPTY;
            } else if (desiredSlot.getSlotType() == EntityEquipmentSlot.Type.ARMOR && !inventorySlots.get(8 - desiredSlot.getIndex()).getHasStack()) // ItemArmor - check NormalArmor slots
            {
                int j = 8 - desiredSlot.getIndex();

                if (!mergeItemStack(stack1, j, j + 1, false))
                    return ItemStack.EMPTY;
            } else if (desiredSlot.getSlotType() == EntityEquipmentSlot.Type.ARMOR && !inventorySlots.get(49 - desiredSlot.getIndex()).getHasStack()) // ItemArmor - check CosmeticArmor slots
            {
                int j = 49 - desiredSlot.getIndex();

                if (!mergeItemStack(stack1, j, j + 1, false))
                    return ItemStack.EMPTY;
            } else if ((slotIndex >= 9) && (slotIndex < 36)) // PlayerInventory
            {
                if (!mergeItemStack(stack1, 36, 45, false))
                    return ItemStack.EMPTY;
            } else if ((slotIndex >= 36) && (slotIndex < 45)) // PlayerHotBar
            {
                if (!mergeItemStack(stack1, 9, 36, false))
                    return ItemStack.EMPTY;
            } else if (!mergeItemStack(stack1, 9, 45, false)) {
                return ItemStack.EMPTY;
            }

            if (stack1.isEmpty())
                slot.putStack(ItemStack.EMPTY);
            else
                slot.onSlotChanged();

            if (stack1.getCount() == stack.getCount())
                return ItemStack.EMPTY;

            slot.onTake(player, stack1);
            if (slotIndex == 0)
                player.dropItem(stack1, false);
        }

        return stack;
    }
}
