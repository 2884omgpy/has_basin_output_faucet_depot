package com._2884omgpy.hasbasinoutputfaucetdepot.init;

import com._2884omgpy.hasbasinoutputfaucetdepot.HasBasinOutputFaucetDepot;
import com._2884omgpy.hasbasinoutputfaucetdepot.block.HasBasinOutputFaucetDepotBlock;
import com._2884omgpy.hasbasinoutputfaucetdepot.block.HasHopperOutputDepotBlock;
import com.simibubi.create.AllBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlock
{
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(HasBasinOutputFaucetDepot.MOD_ID);

    public static final DeferredBlock<Block> HAS_BASIN_OUTPUT_FAUCET_DEPOT = BLOCKS.register("has_basin_output_faucet_depot", () -> new HasBasinOutputFaucetDepotBlock(BlockBehaviour.Properties.ofFullCopy(AllBlocks.DEPOT.get())));
    public static final DeferredBlock<Block> HAS_HOPPER_OUTPUT_DEPOT = BLOCKS.register("has_hopper_output_depot", () -> new HasHopperOutputDepotBlock(BlockBehaviour.Properties.ofFullCopy(AllBlocks.DEPOT.get())));

    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}
