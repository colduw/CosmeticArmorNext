package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record PayloadOpenNormalInventory() {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "open_normal_inv");

    public static PayloadOpenNormalInventory decode(FriendlyByteBuf buffer) {
        return new PayloadOpenNormalInventory();
    }

    public void write(FriendlyByteBuf buf) {}
}
