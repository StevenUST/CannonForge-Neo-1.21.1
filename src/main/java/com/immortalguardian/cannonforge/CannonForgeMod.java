package com.immortalguardian.cannonforge;

import com.mojang.logging.LogUtils;
import com.immortalguardian.cannonforge.registry.ModBlocks;
import com.immortalguardian.cannonforge.registry.ModCreativeTabs;
import com.immortalguardian.cannonforge.registry.ModItems;
import com.immortalguardian.cannonforge.registry.ModBlockEntities;
import com.immortalguardian.cannonforge.worldgen.ModFeatures;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(CannonForgeMod.MODID)
public class CannonForgeMod
{
    public static final String MODID = "cannonforge";
    private static final Logger LOGGER = LogUtils.getLogger();

    // FML 会按参数类型自动注入 IEventBus / ModContainer，不再需要 FMLJavaModLoadingContext
    public CannonForgeMod(IEventBus modEventBus, ModContainer modContainer)
    {
        modEventBus.addListener(this::commonSetup);

        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        ModFeatures.FEATURES.register(modEventBus);
        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);

        // 这里原本有 MinecraftForge.EVENT_BUS.register(this)。
        // 本类没有任何 @SubscribeEvent 方法（commonSetup 走的是 addListener），
        // Forge 下这是无害的空操作，但 NeoForge 的 EventBus.register 遇到没有
        // @SubscribeEvent 方法的对象会直接抛 IllegalArgumentException，导致加载失败。
        // 等以后本类真的加了 @SubscribeEvent 方法，再补 NeoForge.EVENT_BUS.register(this)。
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        LOGGER.info("CannonForge initialized.");
    }
}
