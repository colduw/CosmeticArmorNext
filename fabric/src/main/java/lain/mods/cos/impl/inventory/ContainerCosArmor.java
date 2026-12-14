package lain.mods.cos.impl.inventory;

import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ContainerCosArmor extends AbstractCraftingMenu {

    private static final Map<EquipmentSlot, Identifier> TEXTURE_EMPTY_SLOTS = Map.of(EquipmentSlot.FEET, InventoryMenu.EMPTY_ARMOR_SLOT_BOOTS, EquipmentSlot.LEGS, InventoryMenu.EMPTY_ARMOR_SLOT_LEGGINGS, EquipmentSlot.CHEST, InventoryMenu.EMPTY_ARMOR_SLOT_CHESTPLATE, EquipmentSlot.HEAD, InventoryMenu.EMPTY_ARMOR_SLOT_HELMET);
    private static final EquipmentSlot[] SLOT_IDS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    private final Player player;

    public ContainerCosArmor(Inventory invPlayer, InventoryCosArmor invCosArmor, Player player, int windowId) {
        super(ModObjects.getTypeContainerCosArmor(), windowId, 2, 2);

        this.player = player;

        // Crafting
        addResultSlot(player, 154, 28);
        addCraftingGridSlots(98, 18);

        // NormalArmor
        for (int k = 0; k < 4; ++k) {
            EquipmentSlot equipmentslottype = SLOT_IDS[k];
            addSlot(new Slot(invPlayer, 39 - k, 8, 8 + k * 18, Slot.Section.EQUIPMENT) {

                @Override
                public void setByPlayer(ItemStack pNewStack, ItemStack pOldStack) {
                    player.onEquipItem(equipmentslottype, pOldStack, pNewStack);
                    super.setByPlayer(pNewStack, pOldStack);
                }

                @Override
                public boolean mayPickup(Player playerIn) {
                    ItemStack itemstack = getItem();
                    return (itemstack.isEmpty() || playerIn.isCreative() || !EnchantmentHelper.has(itemstack, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE)) && super.mayPickup(playerIn);
                }

                @Override
                @Nullable
                @Environment(EnvType.CLIENT)
                public Identifier getNoItemIcon() {
                    return TEXTURE_EMPTY_SLOTS.get(equipmentslottype);
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return player.isEquippableInSlot(stack, equipmentslottype);
                }
            });
        }

        // PlayerInventory & HotBar
        addStandardInventorySlots(invPlayer, 8, 84);

        int offHandX = 77;
        if (player.level().isClientSide() && ModConfigs.CosArmorVerticalSlots.get()) {
            offHandX = 98;
        }

        // OffHand
        addSlot(new Slot(invPlayer, 40, offHandX, 62, Slot.Section.EQUIPMENT) {
            @Override
            public void setByPlayer(ItemStack pNewStack, ItemStack pOldStack) {
                player.onEquipItem(EquipmentSlot.OFFHAND, pOldStack, pNewStack);
                super.setByPlayer(pNewStack, pOldStack);
            }

            @Override
            @Nullable
            @Environment(EnvType.CLIENT)
            public Identifier getNoItemIcon() {
                return InventoryMenu.EMPTY_ARMOR_SLOT_SHIELD;
            }

        });

        // CosmeticArmor
        for (int i = 0; i < 4; i++) {
            EquipmentSlot equipmentslottype = SLOT_IDS[i];

            int slotXPosition = 98 + i * 18;
            int slotYPosition = 62;

            if (player.level().isClientSide() && ModConfigs.CosArmorVerticalSlots.get()) {
                slotXPosition = 77;
                slotYPosition = 8 + i * 18;
            }

            addSlot(new Slot(invCosArmor, 3 - i, slotXPosition, slotYPosition, Slot.Section.EQUIPMENT) {
                @Override
                @Nullable
                @Environment(EnvType.CLIENT)
                public Identifier getNoItemIcon() {
                    return TEXTURE_EMPTY_SLOTS.get(equipmentslottype);
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return player.isEquippableInSlot(stack, equipmentslottype);
                }
            });
        }
    }

    // net.minecraft.world.inventory.InventoryMenu.slotChangedCraftingGrid()
    private static void slotChangedCraftingGrid(AbstractContainerMenu containerMenu, ServerLevel serverLevel, Player player, CraftingContainer craftingContainer, ResultContainer resultContainer, @Nullable RecipeHolder<CraftingRecipe> recipeHolder) {
        CraftingInput craftinginput = craftingContainer.asCraftInput();
        ServerPlayer serverplayer = (ServerPlayer) player;
        ItemStack itemstack = ItemStack.EMPTY;
        Optional<RecipeHolder<CraftingRecipe>> optional = serverLevel.getServer().getRecipeManager().getRecipeFor(RecipeType.CRAFTING, craftinginput, serverLevel, recipeHolder);
        if (optional.isPresent()) {
            RecipeHolder<CraftingRecipe> recipeholder = optional.get();
            CraftingRecipe craftingrecipe = recipeholder.value();
            if (resultContainer.setRecipeUsed(serverplayer, recipeholder)) {
                ItemStack itemstack1 = craftingrecipe.assemble(craftinginput);
                if (itemstack1.isItemEnabled(serverLevel.enabledFeatures())) {
                    itemstack = itemstack1;
                }
            }
        }

        resultContainer.setItem(0, itemstack);
        containerMenu.setRemoteSlot(0, itemstack);
        serverplayer.connection.send(new ClientboundContainerSetSlotPacket(containerMenu.containerId, containerMenu.incrementStateId(), 0, itemstack));
    }

    @Override
    public void slotsChanged(Container inventoryIn) {
        if (player.level() instanceof ServerLevel level) {
            slotChangedCraftingGrid(this, level, player, craftSlots, resultSlots, null);
        }
    }

    @Override
    public void removed(Player playerIn) {
        super.removed(playerIn);

        resultSlots.clearContent();
        if (!playerIn.level().isClientSide()) {
            clearContainer(playerIn, craftSlots);
        }
    }

    @Override
    public boolean stillValid(Player playerIn) {
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        ItemStack stack = ItemStack.EMPTY;
        Slot slot = slots.get(slotIndex);

        if (slot.hasItem()) {
            ItemStack stack1 = slot.getItem();
            stack = stack1.copy();
            EquipmentSlot desiredSlot = player.getEquipmentSlotForItem(stack);

            if (slotIndex == 0) // CraftingResult
            {
                if (!moveItemStackTo(stack1, 9, 45, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onQuickCraft(stack1, stack);
            } else if (slotIndex >= 1 && slotIndex < 5) // CraftingGrid
            {
                if (!moveItemStackTo(stack1, 9, 45, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (slotIndex >= 5 && slotIndex < 9) // NormalArmor
            {
                if (!moveItemStackTo(stack1, 9, 45, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (slotIndex >= 46 && slotIndex < 50) // CosmeticArmor
            {
                if (!moveItemStackTo(stack1, 9, 45, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (desiredSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && !slots.get(8 - desiredSlot.getIndex()).hasItem()) // ItemArmor - check NormalArmor slots
            {
                int j = 8 - desiredSlot.getIndex();

                if (!moveItemStackTo(stack1, j, j + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (desiredSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR && !slots.get(49 - desiredSlot.getIndex()).hasItem()) // ItemArmor - check CosmeticArmor slots
            {
                int j = 49 - desiredSlot.getIndex();

                if (!moveItemStackTo(stack1, j, j + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (slotIndex >= 9 && slotIndex < 36) // PlayerInventory
            {
                if (!moveItemStackTo(stack1, 36, 45, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (slotIndex >= 36 && slotIndex < 45) // PlayerHotBar
            {
                if (!moveItemStackTo(stack1, 9, 36, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!moveItemStackTo(stack1, 9, 45, false)) {
                return ItemStack.EMPTY;
            }

            if (stack1.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (stack1.getCount() == stack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, stack1);
            if (slotIndex == 0) {
                player.drop(stack1, false, Prediction.SERVER_ONLY);
            }
        }

        return stack;
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slotIn) {
        return slotIn.container != resultSlots && super.canTakeItemForPickAll(stack, slotIn);
    }

    @Override
    public Slot getResultSlot() {
        return slots.getFirst();
    }

    @Override
    public List<Slot> getInputGridSlots() {
        return slots.subList(1, 5);
    }

    @Override
    public RecipeBookType getRecipeBookType() {
        return RecipeBookType.CRAFTING;
    }

    @Override
    protected Player owner() {
        return player;
    }

}
