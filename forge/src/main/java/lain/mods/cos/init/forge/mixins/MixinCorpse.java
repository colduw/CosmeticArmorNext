package lain.mods.cos.init.forge.mixins;

import de.maxhenkel.corpse.gui.CorpseAdditionalContainer;
import de.maxhenkel.corpse.gui.CorpseInventoryContainer;
import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.init.forge.ForgeCosmeticArmorReworked;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.common.util.Constants;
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

        if ((Object) this instanceof CorpseInventoryContainer) {
            CorpseInventoryContainer container = (CorpseInventoryContainer)(Object) this;
            if (!container.isEditable()) {
                return;
            }

            InventoryCosArmor cosArmor = ModObjects.invMan.getCosArmorInventory(( (PlayerInventory) container.getPlayerInventory() ).player.getUUID());
            NonNullList<ItemStack> additionalItems = container.getCorpse().getDeath().getAdditionalItems();

            for (ItemStack stack : additionalItems) {
                if (stack.getTag() == null) {
                    continue;
                }

                if (stack.getTag().contains(ForgeCosmeticArmorReworked.SLOT_PLACEBACK, Constants.NBT.TAG_INT)) {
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

        if ((Object) this instanceof CorpseAdditionalContainer) {
            CorpseAdditionalContainer container = (CorpseAdditionalContainer)(Object) this;
            if (!container.isEditable()) {
                return;
            }

            InventoryCosArmor cosArmor = ModObjects.invMan.getCosArmorInventory(( (PlayerInventory) container.getPlayerInventory() ).player.getUUID());
            NonNullList<ItemStack> additionalItems = container.getCorpse().getDeath().getAdditionalItems();

            for (ItemStack stack : additionalItems) {
                if (stack.getTag() == null) {
                    continue;
                }

                if (stack.getTag().contains(ForgeCosmeticArmorReworked.SLOT_PLACEBACK, Constants.NBT.TAG_INT)) {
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
