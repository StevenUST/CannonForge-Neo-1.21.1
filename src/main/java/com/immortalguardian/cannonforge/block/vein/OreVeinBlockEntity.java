package com.immortalguardian.cannonforge.block.vein;

import com.immortalguardian.cannonforge.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * 矿脉核心的 BlockEntity，负责 GeckoLib 渲染。
 *
 * <p>没有覆写 {@code getRenderBoundingBox()}：NeoForge 的默认实现会回退到方块的碰撞箱，
 * 而核心是完整方块，正好就是 1 格 —— 跟新形态一致，不需要再手动扩包围盒。
 */
public class OreVeinBlockEntity extends BlockEntity implements GeoBlockEntity
{
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public OreVeinBlockEntity(BlockPos pos, BlockState state)
    {
        super(ModBlockEntities.ORE_VEIN.get(), pos, state);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers)
    {
        // 暂无动画控制器：animations/ore_vein_mouth.animation.json 里的 idle 动画尚未接入
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache()
    {
        return cache;
    }
}
