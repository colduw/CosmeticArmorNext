package lain.mods.cos.init.fabric.mixins;

import lain.mods.cos.impl.ModObjects;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftServer.class)
public class MixinMinecraftServer {
    @Inject(method = "saveEverything", at = @At("RETURN"))
    private void CosArmor_saveEverything(boolean suppressLog, boolean flush, boolean forced, CallbackInfoReturnable<Boolean> info) {
        ModObjects.invMan.handleSaveToFile((MinecraftServer)(Object) this, flush, forced);
    }
}
