package lain.mods.cos.init.fabric.mixins;

import lain.mods.cos.impl.ModObjects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class MixinServerPlayer {
    @Inject(method = "die", at = @At("TAIL"))
    private void CosArmor_die(DamageSource damageSource, CallbackInfo ci) {
        ModObjects.invMan.handlePlayerDrops((LivingEntity) (Object) this, damageSource);
    }
}
