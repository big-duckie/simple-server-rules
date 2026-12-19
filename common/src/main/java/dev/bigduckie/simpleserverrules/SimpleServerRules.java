package dev.bigduckie.simpleserverrules;

import dev.bigduckie.picoconfig.PicoConfig;
import dev.bigduckie.simpleserverrules.config.RulesConfig;
import dev.bigduckie.simpleserverrules.data.SavedAgreementData;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerConfigurationPacketListenerImpl;

public final class SimpleServerRules {
    public static final String MOD_ID = "simple_server_rules";

    private static RulesConfig config;

    private SimpleServerRules() {
    }

    public static void init() {
        config = PicoConfig.register(RulesConfig.class);
    }

    /**
     * Returns the registered server rules config.
     */
    public static RulesConfig getConfig() {
        return config;
    }

    /**
     * Checks whether the player must see the rules screen during configuration.
     */
    public static boolean shouldSendRules(ServerConfigurationPacketListenerImpl handler, MinecraftServer server,
                                          boolean canReceiveRules) {
        RulesConfig rulesConfig = config;
        if (!rulesConfig.enabled) {
            return false;
        }

        if (!canReceiveRules) {
            if (rulesConfig.force) {
                handler.disconnect(buildNoModMessage(rulesConfig));
            }
            return false;
        }

        SavedAgreementData savedData = SavedAgreementData.load(server.overworld());
        return !savedData.hadAgreed(handler.getOwner().getId(), rulesConfig.getHashedContent());
    }

    /**
     * Handles the player's answer and completes the configuration task on accept.
     */
    public static void handleAgreement(boolean agreed, MinecraftServer server,
                                       ServerConfigurationPacketListenerImpl handler, Runnable completeTask) {
        RulesConfig rulesConfig = config;
        if (!agreed) {
            handler.disconnect(Component.literal(rulesConfig.declineMessage));
            return;
        }

        SavedAgreementData savedData = SavedAgreementData.load(server.overworld());
        savedData.setAgreement(handler.getOwner().getId(), rulesConfig.getHashedContent());
        completeTask.run();
    }

    private static Component buildNoModMessage(RulesConfig rulesConfig) {
        MutableComponent message = Component.literal(rulesConfig.noMod)
                .append(Component.literal("\n"))
                .append(Component.literal("https://modrinth.com/simple-server-rules")
                        .withStyle(style -> style.withUnderlined(true)
                                .withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL,
                                        "https://modrinth.com/simple-server-rules"))));
        return message;
    }
}
