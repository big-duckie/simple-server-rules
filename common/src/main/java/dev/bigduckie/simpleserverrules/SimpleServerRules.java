package dev.bigduckie.simpleserverrules;

import dev.bigduckie.picoconfig.PicoConfig;
import dev.bigduckie.simpleserverrules.config.RulesConfig;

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
}
