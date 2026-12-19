package dev.bigduckie.simpleserverrules.config;

import com.google.common.hash.Hashing;
import dev.bigduckie.picoconfig.api.Comment;
import dev.bigduckie.picoconfig.api.Config;
import dev.bigduckie.picoconfig.api.ConfigType;
import dev.bigduckie.simpleserverrules.SimpleServerRules;

import java.nio.charset.StandardCharsets;

/**
 * Stores the server rules screen settings and display text.
 */
public final class RulesConfig implements Config {
    @Comment("Enables the rules screen.")
    public boolean enabled = false;

    @Comment("Requires players to have the mod installed.")
    public boolean force = true;

    @Comment("Text shown in the screen title.")
    public String title = "Server Rules";

    @Comment("Text shown in the main content area.")
    public String content = """
            By playing on this server, you agree to the following rules:
            
            1. Respect other players.
            2. No griefing, stealing, or intentional destruction.
            3. No offensive language or harassment.
            4. No cheating.
            
            Breaking these rules may result in a warning, temporary ban, or permanent ban.""";

    @Comment("Text shown next to the checkbox.")
    public String checkboxText = "I understand and accept these rules";

    @Comment("Text shown on the accept button.")
    public String agreeButton = "I Accept";

    @Comment("Text shown on the decline button.")
    public String declineButton = "I Decline";

    @Comment("Message shown to players who decline the rules.")
    public String declineMessage = "You cannot join this server unless you agree to the rules.";

    @Comment("Message shown when the mod is required but missing.")
    public String noMod = "This server requires you to have the Simple Server Rules mod installed.";

    public RulesConfig() {
    }

    /**
     * Returns an SHA-256 hash of the rules content.
     */
    public String getHashedContent() {
        return Hashing.sha256().hashString(content, StandardCharsets.UTF_8).toString();
    }

    @Override
    public String getName() {
        return "simple_server_rules";
    }

    @Override
    public String getModid() {
        return SimpleServerRules.MOD_ID;
    }

    @Override
    public ConfigType getType() {
        return ConfigType.SERVER;
    }
}
