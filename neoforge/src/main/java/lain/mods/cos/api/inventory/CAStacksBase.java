package lain.mods.cos.api.inventory;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueOutput.ValueOutputList;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

/**
 * This is the actual inventory associated with the player. <br>
 * Changes made to server side CAStacks will be sync to the clients. <br>
 * Do not make changes to client side CAStacks, it is not expected, and can cause problems. <br>
 * <br>
 * This class extends {@link ItemStacksResourceHandler}. <br>
 * <br>
 * CosmeticArmorReworked uses 4 slots. <br>
 * Slot 0-3 are {@link net.minecraft.world.entity.EquipmentSlot#FEET FEET}, {@link net.minecraft.world.entity.EquipmentSlot#LEGS LEGS}, {@link net.minecraft.world.entity.EquipmentSlot#CHEST CHEST}, {@link net.minecraft.world.entity.EquipmentSlot#HEAD HEAD}. <br>
 */
public class CAStacksBase extends ItemStacksResourceHandler {
    protected boolean[] isSkinArmor;

    public CAStacksBase() {
        this(4);
    }

    public CAStacksBase(int size) {
        super(size);
        isSkinArmor = new boolean[stacks.size()];
    }

    @Override
    public void deserialize(ValueInput nbt) {
        setSize(nbt.getInt("Size").orElseGet(() -> stacks.size()));

        nbt.childrenList("Items").ifPresent(tagList -> {
            for (ValueInput itemTags : tagList) {
                itemTags.getInt("Slot").ifPresent(slot -> {
                    if (slot >= 0 && slot < stacks.size()) {
                        itemTags.read("cosmeticArmorStack", ItemStack.CODEC).ifPresent(stack -> stacks.set(slot, stack));
                        
                        isSkinArmor[slot] = itemTags.getBooleanOr("isSkinArmor", false);
                    }
                });
            }
        });

        onLoad();
    }

    protected void onLoad() {}

    protected void validateSlotIndex(int slot) {
        if (slot < 0 || slot >= stacks.size()) {
            throw new RuntimeException("Slot " + slot + " not in valid range - [0," + stacks.size() + ")");
        }
    }

    public boolean isSkinArmor(int slot) {
        validateSlotIndex(slot);
        return isSkinArmor[slot];
    }

    @Override
    public void serialize(ValueOutput provider) {
        ValueOutputList itemList = provider.childrenList("Items");
        
        for (int i = 0; i < stacks.size(); i++) {
            if (!stacks.get(i).isEmpty() || isSkinArmor[i]) {
                ValueOutput itemTag = itemList.addChild();
                itemTag.putInt("Slot", i);

                if (!stacks.get(i).isEmpty()) {
                    itemTag.store("cosmeticArmorStack", ItemStack.CODEC, stacks.get(i));
                }
                    
                if (isSkinArmor[i]) {
                    itemTag.putBoolean("isSkinArmor", true);
                }
            }
        }

        provider.putInt("Size", stacks.size());
    }

    public void setSize(int size) {
        setStacks(NonNullList.withSize(size, ItemStack.EMPTY));
        isSkinArmor = new boolean[stacks.size()];
    }

    public void setSkinArmor(int slot, boolean enabled) {
        validateSlotIndex(slot);
        if (isSkinArmor[slot] == enabled) {
            return;
        }
        isSkinArmor[slot] = enabled;
        onContentsChanged(slot, stacks.get(slot));
    }
}
