package net.jahus.ante;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AnteMod implements ModInitializer {
	public static final String MOD_ID = "ante";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Anvil Never Too Expensive — level cap removed");
	}
}
