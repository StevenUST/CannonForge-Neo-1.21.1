package com.immortalguardian.cannonforge.worldgen;

import com.immortalguardian.cannonforge.CannonForgeMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFeatures
{
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, CannonForgeMod.MODID);

    public static final DeferredHolder<Feature<?>, Feature<CompanionOreConfiguration>> COMPANION_ORE =
            FEATURES.register("companion_ore",
                    () -> new CompanionOreFeature(CompanionOreConfiguration.CODEC));
}
