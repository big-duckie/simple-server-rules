package dev.bigduckie.simple_server_rules;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*? if fabric {*/
import net.fabricmc.api.ModInitializer;
/*?}*/

/*? if forge {*/
/*import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
*//*?}*/

/*? if neoforge {*/
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
*//*?}*/

/*? if neoforge {*/
/*@Mod(SimpleServerRules.MOD_ID)
*//*?}*/
/*? if forge {*/
/*@Mod(SimpleServerRules.MOD_ID)
*//*?}*/
public class SimpleServerRules /*? if fabric {*/ implements ModInitializer /*?}*/ {
    public static final String MOD_ID = "simple_server_rules";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    /*? if forge {*/
    /*public SimpleServerRules(FMLJavaModLoadingContext context) {
        LOGGER.info("Hello Forge world!");
    }
    *//*?}*/

    /*? if neoforge {*/
    /*public SimpleServerRules(IEventBus modEventBus) {
        LOGGER.info("Hello NeoForge world!");
    }
    *//*?}*/

    /*? if fabric {*/
    @Override
    public void onInitialize() {
        LOGGER.info("Hello Fabric world!");
    }
    /*?}*/
}
