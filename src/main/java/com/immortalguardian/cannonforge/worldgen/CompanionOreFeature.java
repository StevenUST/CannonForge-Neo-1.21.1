package com.immortalguardian.cannonforge.worldgen;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import org.slf4j.Logger;

import java.util.Optional;

/**
 * 伴生矿 Feature：先生成主矿脉，再以一定概率在同一位置生成伴生矿脉。
 * 用于硝石 + 硫磺的伴生关系。
 */
public class CompanionOreFeature extends Feature<CompanionOreConfiguration>
{
    private static final Logger LOGGER = LogUtils.getLogger();

    public CompanionOreFeature(Codec<CompanionOreConfiguration> codec)
    {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CompanionOreConfiguration> context)
    {
        CompanionOreConfiguration config = context.config();
        WorldGenLevel level = context.level();
        ChunkGenerator chunkGenerator = context.chunkGenerator();
        RandomSource random = context.random();
        BlockPos origin = context.origin();

        // 生成主矿脉
        OreConfiguration primaryConfig = new OreConfiguration(
                config.primaryTargets(), config.primarySize(), config.primaryDiscardChance());

        boolean placed = Feature.ORE.place(
                new FeaturePlaceContext<>(Optional.empty(), level, chunkGenerator, random, origin, primaryConfig));

        LOGGER.debug("[CompanionOre] Primary ore at {}: placed={}", origin, placed);

        // 以 companionChance 概率生成伴生矿脉（保证最少偏移 offset_min 格）
        if (placed && random.nextFloat() < config.companionChance())
        {
            int min = config.companionOffsetMin();
            int max = config.companionOffsetMax();
            int offsetX = randomOffset(random, min, max);
            int offsetY = randomOffset(random, 1, 4);
            int offsetZ = randomOffset(random, min, max);
            BlockPos companionOrigin = origin.offset(offsetX, offsetY, offsetZ);

            OreConfiguration companionConfig = new OreConfiguration(
                    config.companionTargets(), config.companionSize(), config.companionDiscardChance());

            boolean companionPlaced = Feature.ORE.place(
                    new FeaturePlaceContext<>(Optional.empty(), level, chunkGenerator, random, companionOrigin, companionConfig));

            LOGGER.debug("[CompanionOre] Companion ore at {} (offset from {}): placed={}", companionOrigin, origin, companionPlaced);
        }

        return placed;
    }

    /**
     * 生成一个随机偏移值，绝对值在 [min, max] 之间，方向随机正负。
     */
    private static int randomOffset(RandomSource random, int min, int max)
    {
        if (max <= 0) return 0;
        min = Math.max(min, 0);
        int value = random.nextIntBetweenInclusive(min, max);
        return random.nextBoolean() ? value : -value;
    }
}
