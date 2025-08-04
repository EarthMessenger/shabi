package xyz.earthmessenger.shabi.feature.holdattack;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import xyz.earthmessenger.shabi.Shabi;
import xyz.earthmessenger.shabi.config.ShabiConfig;
import xyz.earthmessenger.shabi.feature.IFeature;

import java.util.concurrent.ThreadLocalRandom;

public class HoldAttack implements IFeature {
    private int nextAttackInterval = 0;

    /**
     * Decide the next attack interval
     */
    public void onDoAttack() {
        if (!Shabi.getConfig().autoClickerEnabled) return;

        final ShabiConfig config = Shabi.getConfig();
        final double randomTicks =
                ThreadLocalRandom.current()
                        .nextDouble(config.HoldAttackIntervalMinTick, config.HoldAttackIntervalMaxTick);
        nextAttackInterval = (int) Math.round(randomTicks);
        if (nextAttackInterval <= 0) nextAttackInterval = 1;

        Shabi.LOGGER.debug("next attack in {} ticks", nextAttackInterval);
    }

    public void initialize() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
    }

    public void onTick(MinecraftClient client) {
        if (!Shabi.getConfig().autoClickerEnabled) return;

        if (nextAttackInterval > 0) {
            this.nextAttackInterval--;
            return;
        }
        if (client.player != null && client.interactionManager != null && client.options.attackKey.isPressed()) {
            client.doAttack();
            client.interactionManager.cancelBlockBreaking();
        }
    }
}
