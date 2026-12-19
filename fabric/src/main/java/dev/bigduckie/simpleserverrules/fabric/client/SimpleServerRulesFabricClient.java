package dev.bigduckie.simpleserverrules.fabric.client;

import dev.bigduckie.simpleserverrules.client.screen.RulesScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.gui.screens.TitleScreen;

public final class SimpleServerRulesFabricClient implements ClientModInitializer {
    // TODO: Remove this temporary preview hook after the networking port is complete.
    private boolean previewOpened;
    private static final String SAMPLE_RULES = """
            Welcome to the server.

            Please read all of the rules before joining. You must agree to these rules to continue.

            1. Be respectful to other players. Harassment, hate speech, and personal attacks are not allowed.
            2. Do not grief or steal from other players. Ask before building near someone else's base.
            3. Do not use cheats, macros, or exploit bugs. Report any bugs you find to staff.
            4. Keep chat clean and friendly. No spam, advertising, or sharing personal information.
            5. Do not impersonate staff members or other players.
            6. Follow the instructions of staff members. If you disagree with a decision, contact an administrator privately.

            Breaking the rules may result in a warning, mute, kick, or ban depending on how serious the offense is.

            Thank you for playing with us. We hope you have a great time!
            """;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!previewOpened && client.screen instanceof TitleScreen) {
                previewOpened = true;
                client.setScreen(new RulesScreen(
                        client.screen,
                        "Server Rules",
                        SAMPLE_RULES,
                        "I Agree",
                        "Decline",
                        "I have read and agree to the rules",
                        agreed -> {}
                ));
            }
        });
    }
}
