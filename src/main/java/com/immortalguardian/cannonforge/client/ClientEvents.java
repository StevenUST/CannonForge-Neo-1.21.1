package com.immortalguardian.cannonforge.client;

import com.immortalguardian.cannonforge.CannonForgeMod;
import com.immortalguardian.cannonforge.client.renderer.OreVeinRenderer;
import com.immortalguardian.cannonforge.registry.ModBlockEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/**
 * ⚠️ {@code bus = Bus.MOD} 会报「已过时且标记为待删除」的警告，<b>但绝对不能删</b>。
 *
 * <p>{@code EventBusSubscriber.bus()} 的默认值是 {@code Bus.GAME}（读字节码 AnnotationDefault
 * 核实），而 {@link EntityRenderersEvent} 实现了 {@code IModBusEvent}，只在 MOD 总线上派发。
 * 删掉这个参数编译照样通过，但渲染器再也不会注册 —— 矿脉口会变成紫黑方块，
 * 且没有任何编译期或启动期报错，只有进游戏才看得见。
 *
 * <p>NeoForge 弃用它是为了将来按事件类型自动路由，等那套落地（且默认值改掉）再删。
 */
@SuppressWarnings("removal")
@EventBusSubscriber(modid = CannonForgeMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents
{
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(ModBlockEntities.ORE_VEIN.get(),
                context -> new OreVeinRenderer());
    }
}
