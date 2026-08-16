package com.immortalguardian.cannonforge.client.model;

import com.immortalguardian.cannonforge.CannonForgeMod;
import com.immortalguardian.cannonforge.block.vein.OreVeinBlockItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class OreVeinItemModel extends GeoModel<OreVeinBlockItem>
{
    @Override
    public ResourceLocation getModelResource(OreVeinBlockItem animatable)
    {
        return ResourceLocation.fromNamespaceAndPath(CannonForgeMod.MODID, "geo/ore_vein_mouth.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(OreVeinBlockItem animatable)
    {
        return ResourceLocation.fromNamespaceAndPath(CannonForgeMod.MODID, "textures/block/ore_vein_mouth_t1.png");
    }

    @Override
    public ResourceLocation getAnimationResource(OreVeinBlockItem animatable)
    {
        return ResourceLocation.fromNamespaceAndPath(CannonForgeMod.MODID, "animations/ore_vein_mouth.animation.json");
    }
}
