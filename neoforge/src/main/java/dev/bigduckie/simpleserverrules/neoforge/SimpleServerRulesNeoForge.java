package dev.bigduckie.simpleserverrules.neoforge;

import dev.bigduckie.simpleserverrules.RulesConfigTask;
import dev.bigduckie.simpleserverrules.SimpleServerRules;
import dev.bigduckie.simpleserverrules.neoforge.client.SimpleServerRulesNeoForgeClient;
import dev.bigduckie.simpleserverrules.network.AgreementPayload;
import dev.bigduckie.simpleserverrules.network.RulesPayload;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerConfigurationPacketListenerImpl;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.event.RegisterConfigurationTasksEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

@Mod(SimpleServerRules.MOD_ID)
public final class SimpleServerRulesNeoForge {
    public SimpleServerRulesNeoForge(IEventBus modEventBus) {
        SimpleServerRules.init();

        modEventBus.addListener(RegisterPayloadHandlersEvent.class, SimpleServerRulesNeoForge::registerPayloads);
        modEventBus.addListener(RegisterConfigurationTasksEvent.class,
                SimpleServerRulesNeoForge::registerConfigurationTasks);
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1")
                .optional()
                .configurationToClient(RulesPayload.TYPE, RulesPayload.CODEC, (payload, context) -> {
                    if (FMLEnvironment.dist == Dist.CLIENT) {
                        SimpleServerRulesNeoForgeClient.openRulesScreen(payload, context);
                    }
                })
                .configurationToServer(AgreementPayload.TYPE, AgreementPayload.CODEC, (payload, context) -> {
                    if (!(context.listener() instanceof ServerConfigurationPacketListenerImpl handler)) {
                        return;
                    }

                    MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
                    if (server != null) {
                        SimpleServerRules.handleAgreement(payload.agreed(), server, handler,
                                () -> context.finishCurrentTask(RulesConfigTask.TYPE));
                    }
                });
    }

    private static void registerConfigurationTasks(RegisterConfigurationTasksEvent event) {
        if (!(event.getListener() instanceof ServerConfigurationPacketListenerImpl handler)) {
            return;
        }

        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            return;
        }

        boolean canReceiveRules = handler.hasChannel(RulesPayload.TYPE);
        if (SimpleServerRules.shouldSendRules(handler, server, canReceiveRules)) {
            event.register(new RulesConfigTask());
        }
    }
}
