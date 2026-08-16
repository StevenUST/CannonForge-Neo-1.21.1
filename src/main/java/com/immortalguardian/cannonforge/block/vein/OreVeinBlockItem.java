package com.immortalguardian.cannonforge.block.vein;

import com.immortalguardian.cannonforge.client.renderer.OreVeinItemRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

/**
 * 矿脉核心的 BlockItem，只是为了让 GeckoLib 模型能在物品栏里渲染。
 *
 * <p>矿脉核心只由 Structure 天然生成，这个 item <b>仅在创造模式标签页里可得</b>，
 * 没有任何配方或生存获取途径。
 *
 * <p>1.21.1 起不再用 Forge 专有的 {@code IClientItemExtensions}，改用 GeckoLib 自己的
 * {@link GeoRenderProvider}（{@code createGeoRenderer} 是 SingletonGeoAnimatable 上的
 * default 方法）—— 这条路径与加载器无关。
 */
public class OreVeinBlockItem extends BlockItem implements GeoItem
{
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public OreVeinBlockItem(Block block, Properties properties)
    {
        super(block, properties);
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer)
    {
        consumer.accept(new GeoRenderProvider()
        {
            private OreVeinItemRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer()
            {
                if (renderer == null)
                {
                    renderer = new OreVeinItemRenderer();
                }
                return renderer;
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers)
    {
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache()
    {
        return cache;
    }
}
