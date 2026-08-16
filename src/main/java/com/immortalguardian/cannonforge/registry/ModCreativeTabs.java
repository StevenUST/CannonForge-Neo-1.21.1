package com.immortalguardian.cannonforge.registry;

import com.immortalguardian.cannonforge.CannonForgeMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs
{
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CannonForgeMod.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CANNONFORGE_TAB =
            CREATIVE_MODE_TABS.register("cannonforge_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.cannonforge"))
                    .icon(() -> new ItemStack(ModBlocks.TITANIUM_ORE.get()))
                    .displayItems((parameters, output) -> {
                        // 矿石
                        output.accept(ModBlocks.BAUXITE.get());
                        output.accept(ModBlocks.MOLYBDENUM_ORE.get());
                        output.accept(ModBlocks.TITANIUM_ORE.get());
                        output.accept(ModBlocks.SILVER_ORE.get());
                        output.accept(ModBlocks.LEAD_ORE.get());
                        output.accept(ModBlocks.PLATINUM_ORE.get());
                        output.accept(ModBlocks.IRIDIUM_ORE.get());
                        output.accept(ModBlocks.SALTPETER_ORE.get());
                        output.accept(ModBlocks.SULFUR_ORE.get());
                        output.accept(ModBlocks.NETHER_SULFUR_ORE.get());
                        output.accept(ModBlocks.RARE_EARTH_ORE.get());

                        // 深层矿石
                        output.accept(ModBlocks.DEEPSLATE_BAUXITE.get());
                        output.accept(ModBlocks.DEEPSLATE_MOLYBDENUM_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_TITANIUM_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_SILVER_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_LEAD_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_PLATINUM_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_IRIDIUM_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_RARE_EARTH_ORE.get());

                        // 粗矿块
                        output.accept(ModBlocks.RAW_ALUMINUM_BLOCK.get());
                        output.accept(ModBlocks.RAW_MOLYBDENUM_BLOCK.get());
                        output.accept(ModBlocks.RAW_TITANIUM_BLOCK.get());
                        output.accept(ModBlocks.RAW_SILVER_BLOCK.get());
                        output.accept(ModBlocks.RAW_LEAD_BLOCK.get());
                        output.accept(ModBlocks.RAW_PLATINUM_BLOCK.get());
                        output.accept(ModBlocks.RAW_IRIDIUM_BLOCK.get());

                        // 矿脉口
                        output.accept(ModBlocks.ORE_VEIN_MOUTH_T1.get());
                        output.accept(ModBlocks.ORE_VEIN_MOUTH_T2.get());
                        output.accept(ModBlocks.ORE_VEIN_MOUTH_T3.get());
                        output.accept(ModBlocks.NETHER_ORE_VEIN_MOUTH.get());
                        output.accept(ModBlocks.END_ORE_VEIN_MOUTH.get());

                        // 粗矿物
                        output.accept(ModItems.RAW_ALUMINUM.get());
                        output.accept(ModItems.RAW_MOLYBDENUM.get());
                        output.accept(ModItems.RAW_TITANIUM.get());
                        output.accept(ModItems.RAW_SILVER.get());
                        output.accept(ModItems.RAW_LEAD.get());
                        output.accept(ModItems.RAW_PLATINUM.get());
                        output.accept(ModItems.RAW_IRIDIUM.get());
                    })
                    .build());
}
