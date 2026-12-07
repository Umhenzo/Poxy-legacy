package io.github.jokypond;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Poxy implements ModInitializer {
    public static final String MOD_ID = "poxy";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Poxy Legacy loaded (Minecraft 1.20.1 target).");
    }
}
