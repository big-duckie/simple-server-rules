package dev.bigduckie.simpleserverrules.fabric;

import dev.bigduckie.simpleserverrules.RulesConfigTask;
import dev.bigduckie.simpleserverrules.SimpleServerRules;
import dev.bigduckie.simpleserverrules.network.AgreementPayload;
import dev.bigduckie.simpleserverrules.network.RulesPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationNetworking;

public final class SimpleServerRulesFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        SimpleServerRules.init();

        PayloadTypeRegistry.configurationS2C().register(RulesPayload.TYPE, RulesPayload.CODEC);
        PayloadTypeRegistry.configurationC2S().register(AgreementPayload.TYPE, AgreementPayload.CODEC);

        ServerConfigurationConnectionEvents.CONFIGURE.register((handler, server) -> {
            boolean canReceiveRules = ServerConfigurationNetworking.canSend(handler, RulesPayload.TYPE);
            if (SimpleServerRules.shouldSendRules(handler, server, canReceiveRules)) {
                handler.addTask(new RulesConfigTask());
            }
        });

        ServerConfigurationNetworking.registerGlobalReceiver(AgreementPayload.TYPE, (payload, context) ->
                SimpleServerRules.handleAgreement(payload.agreed(), context.server(), context.networkHandler(),
                        () -> context.networkHandler().completeTask(RulesConfigTask.TYPE)));
    }
}
