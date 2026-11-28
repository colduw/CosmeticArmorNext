package lain.mods.cos.init.forge.mixins;

import de.maxhenkel.corpse.gui.CorpseAdditionalContainer;
import de.maxhenkel.corpse.gui.CorpseInventoryContainer;
import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.init.forge.ForgeCosmeticArmorReworked;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = {CorpseInventoryContainer.class, CorpseAdditionalContainer.class}, remap = false)
public class MixinCorpse {
    @Inject(method = "transferItems", at = @At("HEAD"))
    private void CosArmor_transferItems(CallbackInfo ci) {
        if (ModConfigs.CosArmorDisableGraveStoneCorpseCompat.get()) {
            return;
        }

        if ((Object) this instanceof CorpseInventoryContainer container) {
            if (!container.isEditable()) {
                return;
            }

            InventoryCosArmor cosArmor = ModObjects.invMan.getCosArmorInventory(( (Inventory) container.getPlayerInventory() ).player.getUUID());
            NonNullList<ItemStack> additionalItems = container.getCorpse().getDeath().getAdditionalItems();

            for (ItemStack stack : additionalItems) {
                if (stack.getTag() == null) {
                    continue;
                }

                if (stack.getTag().contains(ForgeCosmeticArmorReworked.SLOT_PLACEBACK, Tag.TAG_INT)) {
                    int slot = stack.getTag().getInt(ForgeCosmeticArmorReworked.SLOT_PLACEBACK);

                    stack.removeTagKey(ForgeCosmeticArmorReworked.SLOT_PLACEBACK);
                    if (cosArmor.getStackInSlot(slot).isEmpty()) {
                        cosArmor.setStackInSlot(slot, stack.copy());
                        stack.setCount(0);
                    }
                }
            }

            additionalItems.removeIf(ItemStack::isEmpty);
        }

        if ((Object) this instanceof CorpseAdditionalContainer container) {
            if (!container.isEditable()) {
                return;
            }

            InventoryCosArmor cosArmor = ModObjects.invMan.getCosArmorInventory(( (Inventory) container.getPlayerInventory() ).player.getUUID());
            NonNullList<ItemStack> additionalItems = container.getCorpse().getDeath().getAdditionalItems();

            for (ItemStack stack : additionalItems) {
                if (stack.getTag() == null) {
                    continue;
                }

                if (stack.getTag().contains(ForgeCosmeticArmorReworked.SLOT_PLACEBACK, Tag.TAG_INT)) {
                    int slot = stack.getTag().getInt(ForgeCosmeticArmorReworked.SLOT_PLACEBACK);

                    stack.removeTagKey(ForgeCosmeticArmorReworked.SLOT_PLACEBACK);
                    if (cosArmor.getStackInSlot(slot).isEmpty()) {
                        cosArmor.setStackInSlot(slot, stack.copy());
                        stack.setCount(0);
                    }
                }
            }
        }
    }
}
