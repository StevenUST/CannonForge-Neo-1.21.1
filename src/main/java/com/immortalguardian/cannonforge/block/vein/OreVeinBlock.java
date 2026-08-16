package com.immortalguardian.cannonforge.block.vein;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 矿脉核心方块 —— 一个普普通通的 1x1x1 方块。
 *
 * <p>它不再向外扩张成多方块。「矿脉口」的体量和纵深全部由世界生成的包裹层提供：
 * 矿脉 Structure 把它埋在同心球的正中心，由内向外是黑曜石 1 层 → 对应 tier 的矿石 3 层
 * （其中 20% 换成粗矿块）→ 玄武岩外皮 2 层，玩家得挖穿这些才能露出核心。
 *
 * <p>永久不可破坏（{@code strength(-1.0f)} + 抗爆 3600000）、{@code noLootTable()} 不掉落，
 * 资源必须靠放在它上面的挖矿机提取。
 */
public class OreVeinBlock extends Block implements EntityBlock
{
    public OreVeinBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state)
    {
        return new OreVeinBlockEntity(pos, state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state)
    {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }
}
