package lain.mods.cos.init.forge.mixins;

import de.maxhenkel.gravestone.blocks.GraveStoneBlock;
import de.maxhenkel.gravestone.corelib.death.Death;
import lain.mods.cos.impl.ModConfigs;
import lain.mods.cos.impl.ModObjects;
import lain.mods.cos.impl.inventory.InventoryCosArmor;
import lain.mods.cos.init.forge.ForgeCosmeticArmorReworked;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = GraveStoneBlock.class, remap = false)
public class MixinGraveStone {
    @Inject(method = "fillPlayerInventory", at = @At("HEAD"))
    private void CosArmor_onFillPlayerInventory(Player player, Death death, CallbackInfoReturnable<NonNullList<ItemStack>> ci) {
        if (ModConfigs.CosArmorDisableGraveStoneCorpseCompat.get()) {
            return;
        }

        InventoryCosArmor cosArmor = ModObjects.invMan.getCosArmorInventory(player.getUUID());

        for (ItemStack itemStack : death.getAdditionalItems()) {
            if (itemStack.getTag() == null) {
                continue;
            }

            if (itemStack.getTag().contains(ForgeCosmeticArmorReworked.SLOT_PLACEBACK, Tag.TAG_INT)) {
                int slot = itemStack.getTag().getInt(ForgeCosmeticArmorReworked.SLOT_PLACEBACK);

                itemStack.removeTagKey(ForgeCosmeticArmorReworked.SLOT_PLACEBACK);
                if (cosArmor.getStackInSlot(slot).isEmpty()) {
                    cosArmor.setStackInSlot(slot, itemStack.copy());
                    itemStack.setCount(0);
                }
            }
        }
    }
}
