package xyz.earthmessenger.shabi;

import net.fabricmc.api.ClientModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.earthmessenger.shabi.config.ShabiConfig;

public class Shabi implements ClientModInitializer {
    public static final String MOD_ID = "shabi";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final FeatureManager featureManager = new FeatureManager();

    @Override
    public void onInitializeClient() {
        ShabiConfig.INSTANCE.load();
        featureManager.initialize();

        LOGGER.info("Shabi initialization completed.");
    }

    public static ShabiConfig getConfig() {
        return ShabiConfig.INSTANCE.instance();
    }

    public static FeatureManager getFeatureManager() {
        return featureManager;
    }
}