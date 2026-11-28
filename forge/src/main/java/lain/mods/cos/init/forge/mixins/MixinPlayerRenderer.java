package lain.mods.cos.init.forge.mixins;

import com.mojang.blaze3d.matrix.MatrixStack;
import lain.mods.cos.impl.client.PlayerRenderHandler;
import net.minecraft.client.entity.player.AbstractClientPlayerEntity;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.entity.PlayerRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerRenderer.class)
public abstract class MixinPlayerRenderer {
    @Inject(method = "render(Lnet/minecraft/client/entity/player/AbstractClientPlayerEntity;FFLcom/mojang/blaze3d/matrix/MatrixStack;Lnet/minecraft/client/renderer/IRenderTypeBuffer;I)V", at = @At("HEAD"))
    private void CosArmor_onExtractRenderState(AbstractClientPlayerEntity player, float p_117789_, float p_117790_, MatrixStack p_117791_, IRenderTypeBuffer p_117792_, int p_117793_, CallbackInfo info) {
        PlayerRenderHandler.INSTANCE.onExtractPlayerRenderState(player);
    }

    @Inject(method = "render(Lnet/minecraft/client/entity/player/AbstractClientPlayerEntity;FFLcom/mojang/blaze3d/matrix/MatrixStack;Lnet/minecraft/client/renderer/IRenderTypeBuffer;I)V", at = @At("RETURN"))
    private void CosArmor_onFinishRenderState(AbstractClientPlayerEntity player, float p_117789_, float p_117790_, MatrixStack p_117791_, IRenderTypeBuffer p_117792_, int p_117793_, CallbackInfo info) {
        PlayerRenderHandler.INSTANCE.onFinishPlayerRenderState(player);
    }

}
