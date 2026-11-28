package com._2884omgpy.hasbasinoutputfaucetdepot.init;

import com.simibubi.create.content.logistics.depot.DepotBehaviour;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class RegisterBlockEntityCapability
{
    public static void register(RegisterCapabilitiesEvent event)
    {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntity.HAS_BASIN_OUTPUT_FAUCET_DEPOT.get(), (blockEntity, side) -> blockEntity.getBehaviour(DepotBehaviour.TYPE).itemHandler);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntity.HAS_HOPPER_OUTPUT_DEPOT.get(), (blockEntity, side) -> blockEntity.getBehaviour(DepotBehaviour.TYPE).itemHandler);
    }
}
