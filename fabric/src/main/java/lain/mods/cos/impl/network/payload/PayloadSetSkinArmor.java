package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record PayloadSetSkinArmor(int slot, boolean isSkinArmor) {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "set_skin_toggle");

    public static PayloadSetSkinArmor decode(FriendlyByteBuf buffer) {
        return new PayloadSetSkinArmor(
                buffer.readByte(),
                buffer.readBoolean()
        );
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeByte(this.slot());
        buf.writeBoolean(this.isSkinArmor());
    }
}
