package dev.bigduckie.simpleserverrules.neoforge;

import net.neoforged.fml.common.Mod;

import dev.bigduckie.simpleserverrules.SimpleServerRules;

@Mod(SimpleServerRules.MOD_ID)
public final class SimpleServerRulesNeoForge {
    public SimpleServerRulesNeoForge() {
        // Run our common setup.
        SimpleServerRules.init();
    }
}
