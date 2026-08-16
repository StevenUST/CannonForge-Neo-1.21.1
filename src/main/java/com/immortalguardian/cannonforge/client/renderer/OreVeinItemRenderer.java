package com.immortalguardian.cannonforge.client.renderer;

import com.immortalguardian.cannonforge.client.model.OreVeinItemModel;
import com.immortalguardian.cannonforge.block.vein.OreVeinBlockItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class OreVeinItemRenderer extends GeoItemRenderer<OreVeinBlockItem>
{
    public OreVeinItemRenderer()
    {
        super(new OreVeinItemModel());
    }
}
