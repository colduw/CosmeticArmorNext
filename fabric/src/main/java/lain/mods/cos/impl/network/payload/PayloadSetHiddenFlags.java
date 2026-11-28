package lain.mods.cos.impl.network.payload;

import lain.mods.cos.init.ModConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class PayloadSetHiddenFlags {
    public static final ResourceLocation TYPE = new ResourceLocation(ModConstants.MODID, "set_flag");

    private final String modid;
    private final String identifier;
    private final boolean hidden;

    public PayloadSetHiddenFlags(String modid, String identifier, boolean hidden) {
        this.modid = modid;
        this.identifier = identifier;
        this.hidden = hidden;
    }

    public static PayloadSetHiddenFlags decode(FriendlyByteBuf buffer) {
        return new PayloadSetHiddenFlags(
                buffer.readUtf(),
                buffer.readUtf(),
                buffer.readBoolean()
        );
    }

    public String modid() {
        return modid;
    }

    public String identifier() {
        return identifier;
    }

    public boolean hidden() {
        return hidden;
    }

    public void write(FriendlyByteBuf buf) {
        buf.writeUtf(this.modid(), Short.MAX_VALUE);
        buf.writeUtf(this.identifier(), Short.MAX_VALUE);
        buf.writeBoolean(this.hidden());
    }
}
