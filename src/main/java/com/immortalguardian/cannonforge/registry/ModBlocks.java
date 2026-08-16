package com.immortalguardian.cannonforge.registry;

import com.immortalguardian.cannonforge.CannonForgeMod;
import com.immortalguardian.cannonforge.block.vein.OreVeinBlock;
import com.immortalguardian.cannonforge.block.vein.OreVeinBlockItem;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks
{
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(CannonForgeMod.MODID);

    // ======================== 金属矿石 ========================
    // 注：1.21 的 DropExperienceBlock 只剩 (IntProvider, Properties) 一个构造器，
    //     参数顺序与 1.20.1 相反，且经验值不再有默认值。
    //     无经验的矿石传 ConstantInt.of(0)，与原版铜矿/铁矿一致。

    // 铝土矿 — 挖掘等级：铁，掉落 raw item
    public static final DeferredBlock<Block> BAUXITE = registerBlock("bauxite",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(3.0f, 3.0f)
                    .sound(SoundType.STONE)));

    // 钼矿 — 挖掘等级：铁
    public static final DeferredBlock<Block> MOLYBDENUM_ORE = registerBlock("molybdenum_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(3.0f, 3.0f)
                    .sound(SoundType.STONE)));

    // 钛矿 — 挖掘等级：铁
    public static final DeferredBlock<Block> TITANIUM_ORE = registerBlock("titanium_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(4.5f, 3.0f)
                    .sound(SoundType.STONE)));

    // 银矿 — 挖掘等级：铁
    public static final DeferredBlock<Block> SILVER_ORE = registerBlock("silver_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(3.0f, 3.0f)
                    .sound(SoundType.STONE)));

    // 铅矿 — 挖掘等级：石
    public static final DeferredBlock<Block> LEAD_ORE = registerBlock("lead_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(2.0f, 3.0f)
                    .sound(SoundType.STONE)));

    // 铂矿 — 挖掘等级：铁
    public static final DeferredBlock<Block> PLATINUM_ORE = registerBlock("platinum_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(4.5f, 3.0f)
                    .sound(SoundType.STONE)));

    // 铱矿 — 挖掘等级：铁，不自然生成（矿脉专属，见记忆 project_2026_08_11）
    public static final DeferredBlock<Block> IRIDIUM_ORE = registerBlock("iridium_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.STONE)));

    // ======================== 非金属矿石 ========================

    // 硝石 — 挖掘等级：石，掉落粉末，有经验
    public static final DeferredBlock<Block> SALTPETER_ORE = registerBlock("saltpeter_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .requiresCorrectToolForDrops()
                    .strength(1.5f, 1.5f)
                    .sound(SoundType.STONE)));

    // 硫磺矿 — 挖掘等级：石，掉落粉末，有经验
    public static final DeferredBlock<Block> SULFUR_ORE = registerBlock("sulfur_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(1.5f, 1.5f)
                    .sound(SoundType.STONE)));

    // 下界硫磺矿 — 挖掘等级：石，掉落粉末，有经验，替换地狱岩
    public static final DeferredBlock<Block> NETHER_SULFUR_ORE = registerBlock("nether_sulfur_ore",
            () -> new DropExperienceBlock(UniformInt.of(0, 2), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_YELLOW)
                    .requiresCorrectToolForDrops()
                    .strength(2.0f, 2.0f)
                    .sound(SoundType.NETHER_ORE)));

    // 稀土矿 — 挖掘等级：铁，掉落粉末，有经验
    public static final DeferredBlock<Block> RARE_EARTH_ORE = registerBlock("rare_earth_ore",
            () -> new DropExperienceBlock(UniformInt.of(1, 3), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .requiresCorrectToolForDrops()
                    .strength(3.0f, 3.0f)
                    .sound(SoundType.STONE)));

    // ======================== 深层变体 ========================

    public static final DeferredBlock<Block> DEEPSLATE_BAUXITE = registerBlock("deepslate_bauxite",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(4.5f, 3.0f)
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> DEEPSLATE_MOLYBDENUM_ORE = registerBlock("deepslate_molybdenum_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(4.5f, 3.0f)
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> DEEPSLATE_TITANIUM_ORE = registerBlock("deepslate_titanium_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(6.0f, 3.0f)
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> DEEPSLATE_SILVER_ORE = registerBlock("deepslate_silver_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(4.5f, 3.0f)
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> DEEPSLATE_LEAD_ORE = registerBlock("deepslate_lead_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(3.5f, 3.0f)
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> DEEPSLATE_PLATINUM_ORE = registerBlock("deepslate_platinum_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(6.0f, 3.0f)
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> DEEPSLATE_IRIDIUM_ORE = registerBlock("deepslate_iridium_ore",
            () -> new DropExperienceBlock(ConstantInt.of(0), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(7.0f, 6.0f)
                    .sound(SoundType.DEEPSLATE)));

    public static final DeferredBlock<Block> DEEPSLATE_RARE_EARTH_ORE = registerBlock("deepslate_rare_earth_ore",
            () -> new DropExperienceBlock(UniformInt.of(1, 3), BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .requiresCorrectToolForDrops()
                    .strength(4.5f, 3.0f)
                    .sound(SoundType.DEEPSLATE)));

    // ======================== 粗矿块 (Raw Ore Blocks) ========================

    public static final DeferredBlock<Block> RAW_ALUMINUM_BLOCK = registerBlock("raw_aluminum_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.RAW_IRON)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> RAW_MOLYBDENUM_BLOCK = registerBlock("raw_molybdenum_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.RAW_IRON)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> RAW_TITANIUM_BLOCK = registerBlock("raw_titanium_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.RAW_IRON)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> RAW_SILVER_BLOCK = registerBlock("raw_silver_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> RAW_LEAD_BLOCK = registerBlock("raw_lead_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GRAY)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> RAW_PLATINUM_BLOCK = registerBlock("raw_platinum_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .requiresCorrectToolForDrops()
                    .strength(5.0f, 6.0f)
                    .sound(SoundType.STONE)));

    public static final DeferredBlock<Block> RAW_IRIDIUM_BLOCK = registerBlock("raw_iridium_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .requiresCorrectToolForDrops()
                    .strength(7.0f, 6.0f)
                    .sound(SoundType.STONE)));

    // ======================== 矿脉口 ========================

    // 一级矿脉口 — 最常见
    public static final DeferredBlock<Block> ORE_VEIN_MOUTH_T1 = registerOreVeinBlock("ore_vein_mouth_t1",
            () -> new OreVeinBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noLootTable()
                    .noOcclusion()));

    // 二级矿脉口 — 稍微罕见
    public static final DeferredBlock<Block> ORE_VEIN_MOUTH_T2 = registerOreVeinBlock("ore_vein_mouth_t2",
            () -> new OreVeinBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLUE)
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noLootTable()
                    .noOcclusion()));

    // 三级矿脉口 — 极其罕见
    public static final DeferredBlock<Block> ORE_VEIN_MOUTH_T3 = registerOreVeinBlock("ore_vein_mouth_t3",
            () -> new OreVeinBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noLootTable()
                    .noOcclusion()));

    // 下界矿脉口
    public static final DeferredBlock<Block> NETHER_ORE_VEIN_MOUTH = registerOreVeinBlock("nether_ore_vein_mouth",
            () -> new OreVeinBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NETHER)
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.NETHER_ORE)
                    .noLootTable()
                    .noOcclusion()));

    // 末地矿脉口
    public static final DeferredBlock<Block> END_ORE_VEIN_MOUTH = registerOreVeinBlock("end_ore_vein_mouth",
            () -> new OreVeinBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.STONE)
                    .noLootTable()
                    .noOcclusion()));

    // ======================== 辅助方法 ========================

    private static DeferredBlock<Block> registerBlock(String name, Supplier<Block> block)
    {
        DeferredBlock<Block> deferredBlock = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(deferredBlock.get(), new Item.Properties()));
        return deferredBlock;
    }

    private static DeferredBlock<Block> registerOreVeinBlock(String name, Supplier<Block> block)
    {
        DeferredBlock<Block> deferredBlock = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new OreVeinBlockItem(deferredBlock.get(), new Item.Properties()));
        return deferredBlock;
    }
}
