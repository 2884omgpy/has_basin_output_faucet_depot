package com._2884omgpy.hasbasinoutputfaucetdepot.client;

import com._2884omgpy.hasbasinoutputfaucetdepot.HasBasinOutputFaucetDepot;
import com._2884omgpy.hasbasinoutputfaucetdepot.init.ModBlockEntity;
import com.simibubi.create.content.logistics.depot.DepotRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = HasBasinOutputFaucetDepot.MOD_ID, value = Dist.CLIENT)
public class ItemRender
{
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
        event.registerBlockEntityRenderer(ModBlockEntity.HAS_BASIN_OUTPUT_FAUCET_DEPOT.get(), DepotRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntity.HAS_HOPPER_OUTPUT_DEPOT.get(), DepotRenderer::new);
    }
}
