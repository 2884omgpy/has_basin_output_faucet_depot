package com._2884omgpy.hasbasinoutputfaucetdepot;

import com._2884omgpy.hasbasinoutputfaucetdepot.client.BindBlockEntityAndRenderer;
import com._2884omgpy.hasbasinoutputfaucetdepot.init.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@Mod(HasBasinOutputFaucetDepot.MOD_ID)
public class HasBasinOutputFaucetDepot
{
    public static final String MOD_ID = "hasbasinoutputfaucetdepot";

    public HasBasinOutputFaucetDepot(IEventBus modEventBus, ModContainer modContainer)
    {
        ModBlock.register(modEventBus);             //方块注册
        ModItem.register(modEventBus);              //物品注册
        ModBlockEntity.register(modEventBus);       //方块实体注册
        ModCreativeModeTab.register(modEventBus);   //创造模式物品栏注册

        modEventBus.addListener(this::capabilityRegister);
        modEventBus.addListener(this::clientSetup);
    }

    private void capabilityRegister(final RegisterCapabilitiesEvent event)
    {
        RegisterBlockEntityCapability.register(event);
    }

    private void clientSetup(final FMLClientSetupEvent event)
    {
        event.enqueueWork(BindBlockEntityAndRenderer::bind);
    }
}
