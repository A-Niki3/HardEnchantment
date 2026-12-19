package org.niki.hardenchantment;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLED =
            BUILDER
                    .comment("エンチャント消費レベルを必要レベルと同じにする")
                    .translation("hardenchantment.configuration.enabled")
                    .define("enabled", true);

    public static final ModConfigSpec.IntValue XP_CORRECTION =
            BUILDER
                    .comment("取得経験値補正")
                    .translation("hardenchantment.configuration.xp_correction")
                    .defineInRange("correction", 100, 0, 100);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
