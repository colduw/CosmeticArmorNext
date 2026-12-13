package lain.mods.cos.api.inventory;

import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * This is the actual inventory associated with the player. <br>
 * Changes made to server side CAStacks will be sync to the clients. <br>
 * Do not make changes to client side CAStacks, it is not expected, and can cause problems. <br>
 * <br>
 * CosmeticArmorReworked uses 4 slots. <br>
 * Slot 0-3 are {@link net.minecraft.world.entity.EquipmentSlot#FEET FEET}, {@link net.minecraft.world.entity.EquipmentSlot#LEGS LEGS}, {@link net.minecraft.world.entity.EquipmentSlot#CHEST CHEST}, {@link net.minecraft.world.entity.EquipmentSlot#HEAD HEAD}. <br>
 */
public class CAStacksBase {
    protected boolean[] isSkinArmor;
    protected NonNullList<ItemStack> stacks;

    protected void validateSlotIndex(int slot) {
        if (slot < 0 || slot >= stacks.size()) {
            throw new RuntimeException("Slot " + slot + " not in valid range - [0," + stacks.size() + ")");
        }
    }

    protected void onLoad() {}

    protected void onContentsChanged(int slot) {}

    public ItemStack getStackInSlot(int slot) {
        validateSlotIndex(slot);
        return stacks.get(slot);
    }

    public int getSlots() {
        return stacks.size();
    }

    public void setStackInSlot(int slot, ItemStack stack) {
        validateSlotIndex(slot);
        stacks.set(slot, stack);
        onContentsChanged(slot);
    }

    private ItemStack copyWithCount(ItemStack itemStack, int count) {
        if (itemStack.isEmpty()) {
            return ItemStack.EMPTY;
        }

        ItemStack copy = itemStack.copy();
        copy.setCount(count);
        return copy;
    }

    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (amount == 0) {
            return ItemStack.EMPTY;
        }

        validateSlotIndex(slot);

        ItemStack existing = stacks.get(slot);

        if (existing.isEmpty()) {
            return ItemStack.EMPTY;
        }

        int toExtract = Math.min(amount, existing.getMaxStackSize());

        if (existing.getCount() <= toExtract) {
            if (simulate) {
                return existing.copy();
            }

            stacks.set(slot, ItemStack.EMPTY);
            onContentsChanged(slot);
            return existing;
        }

        if (!simulate) {
            stacks.set(slot, copyWithCount(existing, existing.getCount() - toExtract));
            onContentsChanged(slot);
        }

        return copyWithCount(existing, toExtract);
    }

    public boolean isItemValid(int slot, ItemStack stack) {
        return true;
    }

    public int getSlotLimit(int slot) {
        return Item.MAX_STACK_SIZE;
    }

    protected int getStackLimit(int slot, ItemStack stack) {
        return Math.min(getSlotLimit(slot), stack.getMaxStackSize());
    }

    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        }

        if (!isItemValid(slot, stack)) {
            return stack;
        }

        validateSlotIndex(slot);

        ItemStack existing = stacks.get(slot);

        int limit = getStackLimit(slot, stack);

        if (!existing.isEmpty()) {
            if (!ItemStack.isSameItemSameTags(stack, existing)) {
                return stack;
            }

            limit -= existing.getCount();
        }

        if (limit <= 0) {
            return stack;
        }

        boolean reachedLimit = stack.getCount() > limit;

        if (!simulate) {
            if (existing.isEmpty()) {
                stacks.set(slot, reachedLimit ? copyWithCount(stack, limit) : stack);
            } else {
                existing.grow(reachedLimit ? limit : stack.getCount());
            }
            onContentsChanged(slot);
        }

        return reachedLimit ? copyWithCount(stack,stack.getCount() - limit) : ItemStack.EMPTY;
    }

    public CAStacksBase() {
        this(4);
    }

    public CAStacksBase(int size) {
        stacks = NonNullList.withSize(size, ItemStack.EMPTY);
        isSkinArmor = new boolean[stacks.size()];
    }

    public void deserialize(CompoundTag nbt) {
        setSize(nbt.contains("Size", Tag.TAG_INT) ? nbt.getInt("Size") : stacks.size());

        ListTag tagList = nbt.getList("Items", Tag.TAG_COMPOUND);
        for (int i = 0; i < tagList.size(); ++i) {
            CompoundTag itemTags = tagList.getCompound(i);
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

    public CompoundTag serialize() {
        ListTag tagList = new ListTag();
        for (int i = 0; i < stacks.size(); ++i) {
            if (!stacks.get(i).isEmpty() || isSkinArmor(i)) {
                CompoundTag tag = new CompoundTag();
                tag.putInt("Slot", i);

                if (!stacks.get(i).isEmpty()) {
                    tag.put("cosmeticArmorStack", stacks.get(i).save(new CompoundTag()));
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

    public void setSize(int size) {
        stacks = NonNullList.withSize(size, ItemStack.EMPTY);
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
