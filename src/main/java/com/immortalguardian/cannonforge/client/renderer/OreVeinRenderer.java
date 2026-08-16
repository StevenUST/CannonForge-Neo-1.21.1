package com.immortalguardian.cannonforge.client.renderer;

import com.immortalguardian.cannonforge.client.model.OreVeinModel;
import com.immortalguardian.cannonforge.block.vein.OreVeinBlockEntity;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class OreVeinRenderer extends GeoBlockRenderer<OreVeinBlockEntity>
{
    public OreVeinRenderer()
    {
        super(new OreVeinModel());
    }
}
