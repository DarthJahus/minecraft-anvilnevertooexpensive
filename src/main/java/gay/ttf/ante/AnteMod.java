package gay.ttf.ante;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(AnteMod.MOD_ID)
public class AnteMod {
	public static final String MOD_ID = "ante";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public void AnteMod() {
		LOGGER.info("Anvil Never Too Expensive — level cap removed");
	}
}
