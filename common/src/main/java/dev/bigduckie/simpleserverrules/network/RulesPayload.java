package dev.bigduckie.simpleserverrules.network;

import dev.bigduckie.simpleserverrules.SimpleServerRules;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

/**
 * Carries the server's rules screen text to the client.
 */
public record RulesPayload(String title, String content, String acceptButton, String declineButton,
                           String checkboxText) implements CustomPacketPayload {
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(SimpleServerRules.MOD_ID, "rules");
    public static final CustomPacketPayload.Type<RulesPayload> TYPE = new CustomPacketPayload.Type<>(ID);
    public static final StreamCodec<FriendlyByteBuf, RulesPayload> CODEC =
            StreamCodec.ofMember(RulesPayload::write, RulesPayload::new);

    public RulesPayload(FriendlyByteBuf buf) {
        this(buf.readUtf(), buf.readUtf(), buf.readUtf(), buf.readUtf(), buf.readUtf());
    }

    private void write(FriendlyByteBuf buf) {
        buf.writeUtf(title);
        buf.writeUtf(content);
        buf.writeUtf(acceptButton);
        buf.writeUtf(declineButton);
        buf.writeUtf(checkboxText);
    }

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
