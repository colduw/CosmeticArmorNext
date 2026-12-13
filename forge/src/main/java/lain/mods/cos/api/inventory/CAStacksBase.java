package lain.mods.cos.api.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.ListNBT;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.items.ItemStackHandler;

/**
 * This is the actual inventory associated with the player. <br>
 * Changes made to server side CAStacks will be sync to the clients. <br>
 * Do not make changes to client side CAStacks, it is not expected, and can cause problems. <br>
 * <br>
 * This class extends {@link ItemStackHandler}. <br>
 * <br>
 * CosmeticArmorReworked uses 4 slots. <br>
 * Slot 0-3 are {@link net.minecraft.inventory.EquipmentSlotType#FEET FEET}, {@link net.minecraft.inventory.EquipmentSlotType#LEGS LEGS}, {@link net.minecraft.inventory.EquipmentSlotType#CHEST CHEST}, {@link net.minecraft.inventory.EquipmentSlotType#HEAD HEAD}. <br>
 */
public class CAStacksBase extends ItemStackHandler {
    protected boolean[] isSkinArmor;

    public CAStacksBase() {
        this(4);
    }

    public CAStacksBase(int size) {
        super(size);
        isSkinArmor = new boolean[stacks.size()];
    }

    @Override
    public void deserializeNBT(CompoundNBT nbt) {
        setSize(nbt.contains("Size", Constants.NBT.TAG_INT) ? nbt.getInt("Size") : stacks.size());

        ListNBT tagList = nbt.getList("Items", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < tagList.size(); ++i) {
            CompoundNBT itemTags = tagList.getCompound(i);
            int slot = itemTags.getInt("Slot");

            if (slot >= 0 && slot < stacks.size()) {
                if (itemTags.contains("cosmeticArmorStack")) {
                    stacks.set(slot, ItemStack.of(itemTags.getCompound("cosmeticArmorStack")));
                }

                if (itemTags.contains("isSkinArmor")) {
                    isSkinArmor[slot] = itemTags.getBoolean("isSkinArmor");
                }
            }
        }

        onLoad();
    }

    public boolean isSkinArmor(int slot) {
        validateSlotIndex(slot);
        return isSkinArmor[slot];
    }

    @Override
    public CompoundNBT serializeNBT() {
        ListNBT tagList = new ListNBT();
        for (int i = 0; i < stacks.size(); ++i) {
            if (!stacks.get(i).isEmpty() || isSkinArmor(i)) {
                CompoundNBT tag = new CompoundNBT();
                tag.putInt("Slot", i);

                if (!stacks.get(i).isEmpty()) {
                    tag.put("cosmeticArmorStack", stacks.get(i).save(new CompoundNBT()));
                }

                if (isSkinArmor(i)) {
                    tag.putBoolean("isSkinArmor", true);
                }

                tagList.add(tag);
            }
        }

        CompoundNBT provider = new CompoundNBT();
        provider.put("Items", tagList);
        provider.putInt("Size", stacks.size());
        return provider;
    }

    @Override
    public void setSize(int size) {
        super.setSize(size);
        isSkinArmor = new boolean[stacks.size()];
    }

    public void setSkinArmor(int slot, boolean enabled) {
        validateSlotIndex(slot);
        if (isSkinArmor[slot] == enabled) {
            return;
        }
        isSkinArmor[slot] = enabled;
        onContentsChanged(slot);
    }
}