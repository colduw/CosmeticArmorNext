package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public record PayloadSetHiddenFlags(String modid, String identifier, boolean hidden) {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "set_flag");

    public static PayloadSetHiddenFlags decode(FriendlyByteBuf buffer) {
        return new PayloadSetHiddenFlags(
                buffer.readUtf(),
                buffer.readUtf(),
                buffer.readBoolean()
        );
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeUtf(this.modid(), Short.MAX_VALUE);
        buf.writeUtf(this.identifier(), Short.MAX_VALUE);
        buf.writeBoolean(this.hidden());
    }
}
