package dev.bigduckie.simpleserverrules.fabric.client;

import dev.bigduckie.simpleserverrules.client.screen.RulesScreen;
import dev.bigduckie.simpleserverrules.network.AgreementPayload;
import dev.bigduckie.simpleserverrules.network.RulesPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class SimpleServerRulesFabricClient implements ClientModInitializer {
    @SuppressWarnings("resource")
    @Override
    public void onInitializeClient() {
        ClientConfigurationNetworking.registerGlobalReceiver(RulesPayload.TYPE, (payload, context) ->
                context.client().execute(() -> {
                    Minecraft client = context.client();
                    Screen parent = client.screen;
                    client.setScreen(new RulesScreen(
                            parent,
                            payload.title(),
                            payload.content(),
                            payload.acceptButton(),
                            payload.declineButton(),
                            payload.checkboxText(),
                            agreed -> ClientConfigurationNetworking.send(new AgreementPayload(agreed))
                    ));
                }));
    }
}
