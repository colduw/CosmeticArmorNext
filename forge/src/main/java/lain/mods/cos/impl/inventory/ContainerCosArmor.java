package lain.mods.cos.impl.inventory;

import com.mojang.datafixers.util.Pair;
import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.inventory.CraftResultInventory;
import net.minecraft.inventory.CraftingInventory;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.container.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.*;
import net.minecraft.network.play.server.SSetSlotPacket;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import javax.annotation.Nonnull;
import java.util.Optional;

public class ContainerCosArmor extends RecipeBookContainer<CraftingInventory> {
    static final ResourceLocation[] TEXTURE_EMPTY_SLOTS = new ResourceLocation[]{PlayerContainer.EMPTY_ARMOR_SLOT_BOOTS, PlayerContainer.EMPTY_ARMOR_SLOT_LEGGINGS, PlayerContainer.EMPTY_ARMOR_SLOT_CHESTPLATE, PlayerContainer.EMPTY_ARMOR_SLOT_HELMET};
    private static final EquipmentSlotType[] SLOT_IDS = new EquipmentSlotType[]{EquipmentSlotType.HEAD, EquipmentSlotType.CHEST, EquipmentSlotType.LEGS, EquipmentSlotType.FEET};

    private final PlayerEntity player;

    private final CraftingInventory craftingInventory = new CraftingInventory(this, 2, 2);
    private final CraftResultInventory craftResultInventory = new CraftResultInventory();

    public ContainerCosArmor(PlayerInventory invPlayer, InventoryCosArmor invCosArmor, PlayerEntity player, int windowId) {
        super(ModObjects.getTypeContainerCosArmor(), windowId);

        this.player = player;

        // Crafting
        addSlot(new CraftingResultSlot(player, craftingInventory, craftResultInventory, 0, 154, 28));
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                addSlot(new Slot(craftingInventory, j + i * 2, 98 + j * 18, 18 + i * 18));
            }
        }

        // NormalArmor
        for (int k = 0; k < 4; ++k) {
            EquipmentSlotType equipmentslottype = SLOT_IDS[k];
            addSlot(new Slot(invPlayer, 39 - k, 8, 8 + k * 18) {
                @Override
                public boolean mayPickup(PlayerEntity playerIn) {
                    ItemStack itemstack = getItem();
                    return (itemstack.isEmpty() || playerIn.isCreative() || !EnchantmentHelper.hasBindingCurse(itemstack)) && super.mayPickup(playerIn);
                }

                @Nonnull
                @Override
                @OnlyIn(Dist.CLIENT)
                public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                    return Pair.of(PlayerContainer.BLOCK_ATLAS, TEXTURE_EMPTY_SLOTS[equipmentslottype.getIndex()]);
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return MobEntity.getEquipmentSlotForItem(stack) == equipmentslottype;
                }
            });
        }

        // PlayerInventory & HotBar
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                addSlot(new Slot(invPlayer, j + (i + 1) * 9, 8 + j * 18, 84 + i * 18));
            }
        }

        // HotBar
        for (int i = 0; i < 9; ++i) {
            addSlot(new Slot(invPlayer, i, 8 + i * 18, 142));
        }

        int offHandX = 77;
        if (player.level.isClientSide() && ModConfigs.CosArmorVerticalSlots.get()) {
            offHandX = 98;
        }

        // OffHand
        addSlot(new Slot(invPlayer, 40, offHandX, 62) {
            @Nonnull
            @Override
            @OnlyIn(Dist.CLIENT)
            public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                return Pair.of(PlayerContainer.BLOCK_ATLAS, PlayerContainer.EMPTY_ARMOR_SLOT_SHIELD);
            }
        });

        // CosmeticArmor
        for (int i = 0; i < 4; i++) {
            EquipmentSlotType equipmentslottype = SLOT_IDS[i];

            int slotXPosition = 98 + i * 18;
            int slotYPosition = 62;

            if (player.level.isClientSide() && ModConfigs.CosArmorVerticalSlots.get()) {
                slotXPosition = 77;
                slotYPosition = 8 + i * 18;
            }

            addSlot(new Slot(invCosArmor, 3 - i, slotXPosition, slotYPosition) {
                @Nonnull
                @Override
                @OnlyIn(Dist.CLIENT)
                public Pair<ResourceLocation, ResourceLocation> getNoItemIcon() {
                    return Pair.of(PlayerContainer.BLOCK_ATLAS, TEXTURE_EMPTY_SLOTS[equipmentslottype.getIndex()]);
                }

                @Override
                public int getMaxStackSize() {
                    return 1;
                }

                @Override
                public boolean mayPlace(ItemStack stack) {
                    return MobEntity.getEquipmentSlotForItem(stack) == equipmentslottype;
                }
            });
        }
    }

    // net.minecraft.world.inventory.InventoryMenu.slotChangedCraftingGrid()
    private static void slotChangedCraftingGrid(Container container, ServerWorld serverWorld, PlayerEntity playerEntity, CraftingInventory craftingInventory, CraftResultInventory resultInventory) {
        ServerPlayerEntity serverplayer = (ServerPlayerEntity) playerEntity;
        ItemStack itemstack = ItemStack.EMPTY;
        Optional<ICraftingRecipe> optional = serverWorld.getServer().getRecipeManager().getRecipeFor(IRecipeType.CRAFTING, craftingInventory, serverWorld);
        if (optional.isPresent()) {
            ICraftingRecipe craftingrecipe = optional.get();
            if (resultInventory.setRecipeUsed(serverWorld, serverplayer, craftingrecipe)) {
                itemstack = craftingrecipe.assemble(craftingInventory);
            }
        }

        resultInventory.setItem(0, itemstack);
        serverplayer.connection.send(new SSetSlotPacket(container.containerId, 0, itemstack));
    }

    @Override
    public void slotsChanged(IInventory inventoryIn) {
        if (player.level instanceof ServerWorld) {
            ServerWorld level = (ServerWorld) player.level;
            slotChangedCraftingGrid(this, level, player, craftingInventory, craftResultInventory);
        }
    }

    @Override
    public void removed(PlayerEntity playerIn) {
        super.removed(playerIn);

        craftResultInventory.clearContent();
        if (!playerIn.level.isClientSide) {
            clearContainer(playerIn, playerIn.level, craftingInventory);
        }
    }

    @Override
    public boolean stillValid(PlayerEntity playerIn) {
        return true;
    }

    @Override
    public ItemStack quickMoveStack(PlayerEntity player, int slotIndex) {
        ItemStack stack = ItemStack.EMPTY;
        Slot slot = slots.get(slotIndex);

        if (slot.hasItem()) {
            ItemStack stack1 = slot.getItem();
            stack = stack1.copy();
            EquipmentSlotType desiredSlot = MobEntity.getEquipmentSlotForItem(stack);

            if (slotIndex == 0) { // CraftingResult
                if (!moveItemStackTo(stack1, 9, 45, true)) {
                    return ItemStack.EMPTY;
                }

                slot.onQuickCraft(stack1, stack);
            } else if (slotIndex < 5) { // CraftingGrid
                if (!moveItemStackTo(stack1, 9, 45, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (slotIndex < 9) { // NormalArmor
                if (!moveItemStackTo(stack1, 9, 45, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (slotIndex >= 46 && slotIndex < 50) { // CosmeticArmor
                if (!moveItemStackTo(stack1, 9, 45, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (desiredSlot.getType() == EquipmentSlotType.Group.ARMOR && !slots.get(8 - desiredSlot.getIndex()).hasItem()) { // ItemArmor - check NormalArmor slots
                int j = 8 - desiredSlot.getIndex();

                if (!moveItemStackTo(stack1, j, j + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (desiredSlot.getType() == EquipmentSlotType.Group.ARMOR && !slots.get(49 - desiredSlot.getIndex()).hasItem()) { // ItemArmor - check CosmeticArmor slots
                int j = 49 - desiredSlot.getIndex();

                if (!moveItemStackTo(stack1, j, j + 1, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (slotIndex < 36) { // PlayerInventory
                if (!moveItemStackTo(stack1, 36, 45, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (slotIndex < 45) { // PlayerHotBar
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
                player.drop(stack1, false);
            }
        }

        return stack;
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slotIn) {
        return slotIn.container != craftResultInventory && super.canTakeItemForPickAll(stack, slotIn);
    }

    @Override
    public void fillCraftSlotsStackedContents(RecipeItemHelper itemHelper) {
        craftingInventory.fillStackedContents(itemHelper);
    }

    @Override
    public void clearCraftingContent() {
        craftResultInventory.clearContent();
        craftingInventory.clearContent();
    }

    @Override
    public boolean recipeMatches(IRecipe<? super CraftingInventory> recipe) {
        return recipe.matches(craftingInventory, player.level);
    }

    @Override
    public int getResultSlotIndex() {
        return 0;
    }

    @Override
    public int getGridWidth() {
        return craftingInventory.getWidth();
    }

    @Override
    public int getGridHeight() {
        return craftingInventory.getHeight();
    }

    @Override
    public int getSize() {
        return 5;
    }

    @Override
    public RecipeBookCategory getRecipeBookType() {
        return RecipeBookCategory.CRAFTING;
    }
}
