package com.immortalguardian.cannonforge.registry;

import com.immortalguardian.cannonforge.CannonForgeMod;
import com.immortalguardian.cannonforge.block.vein.OreVeinBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities
{
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, CannonForgeMod.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<OreVeinBlockEntity>> ORE_VEIN =
            BLOCK_ENTITIES.register("ore_vein",
                    () -> BlockEntityType.Builder.of(OreVeinBlockEntity::new,
                            ModBlocks.ORE_VEIN_MOUTH_T1.get(),
                            ModBlocks.ORE_VEIN_MOUTH_T2.get(),
                            ModBlocks.ORE_VEIN_MOUTH_T3.get(),
                            ModBlocks.NETHER_ORE_VEIN_MOUTH.get(),
                            ModBlocks.END_ORE_VEIN_MOUTH.get()
                    ).build(null));
}
