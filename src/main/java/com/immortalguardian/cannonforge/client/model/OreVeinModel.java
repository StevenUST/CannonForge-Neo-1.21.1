package com.immortalguardian.cannonforge.client.model;

import com.immortalguardian.cannonforge.CannonForgeMod;
import com.immortalguardian.cannonforge.block.vein.OreVeinBlockEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.model.GeoModel;

public class OreVeinModel extends GeoModel<OreVeinBlockEntity>
{
    @Override
    public ResourceLocation getModelResource(OreVeinBlockEntity animatable)
    {
        return ResourceLocation.fromNamespaceAndPath(CannonForgeMod.MODID, "geo/ore_vein_mouth.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(OreVeinBlockEntity animatable)
    {
        if (animatable.getLevel() != null)
        {
            BlockState state = animatable.getBlockState();
            String blockId = state.getBlock().builtInRegistryHolder().key().location().getPath();
            return ResourceLocation.fromNamespaceAndPath(CannonForgeMod.MODID, "textures/block/" + blockId + ".png");
        }
        return ResourceLocation.fromNamespaceAndPath(CannonForgeMod.MODID, "textures/block/ore_vein_mouth_t1.png");
    }

    @Override
    public ResourceLocation getAnimationResource(OreVeinBlockEntity animatable)
    {
        return ResourceLocation.fromNamespaceAndPath(CannonForgeMod.MODID, "animations/ore_vein_mouth.animation.json");
    }
}
