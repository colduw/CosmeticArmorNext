package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record PayloadOpenCosArmorInventory() {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "open_cosarmor_inv");

    public static PayloadOpenCosArmorInventory decode(FriendlyByteBuf buffer) {
        return new PayloadOpenCosArmorInventory();
    }

    public void write(FriendlyByteBuf buf) {}
}
