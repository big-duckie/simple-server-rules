package dev.bigduckie.simpleserverrules.network;

import dev.bigduckie.simpleserverrules.SimpleServerRules;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

/**
 * Carries the player's answer to the rules screen.
 */
public record AgreementPayload(boolean agreed) implements CustomPacketPayload {
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(SimpleServerRules.MOD_ID, "agreement");
    public static final CustomPacketPayload.Type<AgreementPayload> TYPE = new CustomPacketPayload.Type<>(ID);
    public static final StreamCodec<FriendlyByteBuf, AgreementPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.BOOL, AgreementPayload::agreed, AgreementPayload::new);

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
