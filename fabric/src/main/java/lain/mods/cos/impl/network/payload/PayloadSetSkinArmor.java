package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class PayloadSetSkinArmor {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "set_skin_toggle");

    private final int slot;
    private final boolean isSkinArmor;

    public PayloadSetSkinArmor(int slot, boolean isSkinArmor) {
        this.slot = slot;
        this.isSkinArmor = isSkinArmor;
    }

    public static PayloadSetSkinArmor decode(FriendlyByteBuf buffer) {
        return new PayloadSetSkinArmor(
                buffer.readByte(),
                buffer.readBoolean()
        );
    }

    public int slot() {
        return slot;
    }

    public boolean isSkinArmor() {
        return isSkinArmor;
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeByte(this.slot());
        buf.writeBoolean(this.isSkinArmor());
    }
}
