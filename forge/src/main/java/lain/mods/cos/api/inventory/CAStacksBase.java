package lain.mods.cos.api.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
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
 * Slot 0-3 are {@link net.minecraft.inventory.EntityEquipmentSlot#FEET FEET}, {@link net.minecraft.inventory.EntityEquipmentSlot#LEGS LEGS}, {@link net.minecraft.inventory.EntityEquipmentSlot#CHEST CHEST}, {@link net.minecraft.inventory.EntityEquipmentSlot#HEAD HEAD}. <br>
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
    public void deserializeNBT(NBTTagCompound nbt) {
        setSize(nbt.hasKey("Size", Constants.NBT.TAG_INT) ? nbt.getInteger("Size") : stacks.size());

        NBTTagList tagList = nbt.getTagList("Items", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < tagList.tagCount(); ++i) {
            NBTTagCompound itemTags = tagList.getCompoundTagAt(i);
            int slot = itemTags.getInteger("Slot");

            if (slot >= 0 && slot < stacks.size()) {
                if (itemTags.hasKey("cosmeticArmorStack")) {
                    stacks.set(slot, new ItemStack(itemTags.getCompoundTag("cosmeticArmorStack")));
                }

                if (itemTags.hasKey("isSkinArmor")) {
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
    public NBTTagCompound serializeNBT() {
        NBTTagList tagList = new NBTTagList();
        for (int i = 0; i < stacks.size(); ++i) {
            if (!stacks.get(i).isEmpty() || isSkinArmor(i)) {
                NBTTagCompound tag = new NBTTagCompound();
                tag.setInteger("Slot", i);

                if (!stacks.get(i).isEmpty()) {
                    tag.setTag("cosmeticArmorStack", stacks.get(i).writeToNBT(new NBTTagCompound()));
                }

                if (isSkinArmor(i)) {
                    tag.setBoolean("isSkinArmor", true);
                }

                tagList.appendTag(tag);
            }
        }

        NBTTagCompound provider = new NBTTagCompound();
        provider.setTag("Items", tagList);
        provider.setInteger("Size", stacks.size());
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