package net.teahack.eclipse;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Eclipse Client entrypoint.
 *
 * This clean entrypoint intentionally avoids unstable game-rendering APIs.
 * Add client features in this source set as they are implemented and tested
 * against the exact Minecraft 26.3 mappings/API.
 */
public final class EclipseClient implements ClientModInitializer {
    public static final String MOD_ID = "eclipseclient";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Eclipse Client initialized.");
    }
}
