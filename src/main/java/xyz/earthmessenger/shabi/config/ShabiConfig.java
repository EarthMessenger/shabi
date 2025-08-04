package xyz.earthmessenger.shabi.config;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ShabiConfig {
    public static final ConfigClassHandler<ShabiConfig> INSTANCE = ConfigClassHandler.createBuilder(ShabiConfig.class)
            .serializer(config ->
                    GsonConfigSerializerBuilder.create(config).setPath(FabricLoader.getInstance().getConfigDir().resolve("shabi.json")).build())
            .build();

    @SerialEntry
    public boolean autoClickerEnabled = false;
    @SerialEntry
    public double HoldAttackIntervalMinTick = 2.3;
    @SerialEntry
    public double HoldAttackIntervalMaxTick = 3.5;

    public static Screen makeScreen(Screen parent) {
        return YetAnotherConfigLib.create(INSTANCE, (defaults, config, builder) -> builder
                        .title(Text.literal("Shabi"))
                        .category(ConfigCategory.createBuilder()
                                .name(Text.literal("AutoClicker"))
                                .option(Option.<Boolean>createBuilder()
                                        .name(Text.literal("Enable"))
                                        .binding(
                                                false,
                                                () -> config.autoClickerEnabled,
                                                value -> config.autoClickerEnabled = value)
                                        .controller(TickBoxControllerBuilder::create)
                                        .build())
                                .build())
                )
                .generateScreen(parent);
    }
}