package lain.mods.cos.api.inventory;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

/**
 * This is the actual inventory associated with the player. <br>
 * Changes made to server side CAStacks will be sync to the clients. <br>
 * Do not make changes to client side CAStacks, it is not expected, and can cause problems. <br>
 * <br>
 * This class extends {@link ItemStackHandler}. <br>
 * <br>
 * CosmeticArmorReworked uses 4 slots. <br>
 * Slot 0-3 are {@link net.minecraft.world.entity.EquipmentSlot#FEET FEET}, {@link net.minecraft.world.entity.EquipmentSlot#LEGS LEGS}, {@link net.minecraft.world.entity.EquipmentSlot#CHEST CHEST}, {@link net.minecraft.world.entity.EquipmentSlot#HEAD HEAD}. <br>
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
    public void deserializeNBT(HolderLookup.Provider lookup, CompoundTag nbt) {
        setSize(nbt.contains("Size", Tag.TAG_INT) ? nbt.getInt("Size") : stacks.size());

        ListTag tagList = nbt.getList("Items", Tag.TAG_COMPOUND);
        for (int i = 0; i < tagList.size(); ++i) {
            CompoundTag itemTags = tagList.getCompound(i);
            int slot = itemTags.getInt("Slot");

            if (slot >= 0 && slot < stacks.size()) {
                if (itemTags.contains("cosmeticArmorStack")) {
                    ItemStack.parse(lookup, itemTags.getCompound("cosmeticArmorStack")).ifPresent(stack -> stacks.set(slot, stack));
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
    public CompoundTag serializeNBT(HolderLookup.Provider lookup) {
        ListTag tagList = new ListTag();
        for (int i = 0; i < stacks.size(); ++i) {
            if (!stacks.get(i).isEmpty() || isSkinArmor(i)) {
                CompoundTag tag = new CompoundTag();
                tag.putInt("Slot", i);

                if (!stacks.get(i).isEmpty()) {
                    tag.put("cosmeticArmorStack", stacks.get(i).save(lookup));
                }

                if (isSkinArmor(i)) {
                    tag.putBoolean("isSkinArmor", true);
                }

                tagList.add(tag);
            }
        }

        CompoundTag provider = new CompoundTag();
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
