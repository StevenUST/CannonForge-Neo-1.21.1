package com.immortalguardian.cannonforge.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

import java.util.List;

public record CompanionOreConfiguration(
        List<OreConfiguration.TargetBlockState> primaryTargets,
        int primarySize,
        float primaryDiscardChance,
        List<OreConfiguration.TargetBlockState> companionTargets,
        int companionSize,
        float companionDiscardChance,
        float companionChance,
        int companionOffsetMin,
        int companionOffsetMax
) implements FeatureConfiguration
{
    public static final Codec<CompanionOreConfiguration> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.list(OreConfiguration.TargetBlockState.CODEC).fieldOf("primary_targets")
                            .forGetter(CompanionOreConfiguration::primaryTargets),
                    Codec.intRange(0, 64).fieldOf("primary_size")
                            .forGetter(CompanionOreConfiguration::primarySize),
                    Codec.floatRange(0.0f, 1.0f).fieldOf("primary_discard_chance_on_air_exposure")
                            .forGetter(CompanionOreConfiguration::primaryDiscardChance),
                    Codec.list(OreConfiguration.TargetBlockState.CODEC).fieldOf("companion_targets")
                            .forGetter(CompanionOreConfiguration::companionTargets),
                    Codec.intRange(0, 64).fieldOf("companion_size")
                            .forGetter(CompanionOreConfiguration::companionSize),
                    Codec.floatRange(0.0f, 1.0f).fieldOf("companion_discard_chance_on_air_exposure")
                            .forGetter(CompanionOreConfiguration::companionDiscardChance),
                    Codec.floatRange(0.0f, 1.0f).fieldOf("companion_chance")
                            .forGetter(CompanionOreConfiguration::companionChance),
                    Codec.intRange(0, 32).fieldOf("companion_offset_min")
                            .forGetter(CompanionOreConfiguration::companionOffsetMin),
                    Codec.intRange(0, 32).fieldOf("companion_offset_max")
                            .forGetter(CompanionOreConfiguration::companionOffsetMax)
            ).apply(instance, CompanionOreConfiguration::new)
    );
}
