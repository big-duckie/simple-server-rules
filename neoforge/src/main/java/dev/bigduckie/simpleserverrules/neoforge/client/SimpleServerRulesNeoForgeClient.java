package dev.bigduckie.simpleserverrules.neoforge.client;

import dev.bigduckie.simpleserverrules.client.screen.RulesScreen;
import dev.bigduckie.simpleserverrules.network.AgreementPayload;
import dev.bigduckie.simpleserverrules.network.RulesPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class SimpleServerRulesNeoForgeClient {
    private SimpleServerRulesNeoForgeClient() {
    }

    public static void openRulesScreen(RulesPayload payload, IPayloadContext context) {
        Minecraft client = Minecraft.getInstance();
        Screen parent = client.screen;
        client.setScreen(new RulesScreen(
                parent,
                payload.title(),
                payload.content(),
                payload.acceptButton(),
                payload.declineButton(),
                payload.checkboxText(),
                agreed -> context.reply(new AgreementPayload(agreed))
        ));
    }
}
