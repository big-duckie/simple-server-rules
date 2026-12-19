package dev.bigduckie.simpleserverrules;

import dev.bigduckie.simpleserverrules.config.RulesConfig;
import dev.bigduckie.simpleserverrules.network.RulesPayload;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.server.network.ConfigurationTask;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

/**
 * Sends the rules screen data during the configuration phase.
 */
public final class RulesConfigTask implements ConfigurationTask {
    public static final ConfigurationTask.Type TYPE =
            new ConfigurationTask.Type(SimpleServerRules.MOD_ID + ":rules");

    @Override
    public void start(Consumer<Packet<?>> sender) {
        RulesConfig config = SimpleServerRules.getConfig();
        RulesPayload payload = new RulesPayload(
                config.title,
                config.content,
                config.agreeButton,
                config.declineButton,
                config.checkboxText
        );
        sender.accept(new ClientboundCustomPayloadPacket(payload));
    }

    @Override
    public @NotNull Type type() {
        return TYPE;
    }
}
