package bysmily.smithingtemplatedurability;

import bysmily.smithingtemplatedurability.config.SmithingTemplateDurabilityConfig;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SmithingTemplateDurability implements ModInitializer {
	public static final String MOD_ID = "smithing-template-durability";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static SmithingTemplateDurabilityConfig CONFIG;

	@Override
	public void onInitialize() {
        CONFIG = SmithingTemplateDurabilityConfig.load();
        LOGGER.info("Config loaded successfully");
	}
}