package com._2884omgpy.hasbasinoutputfaucetdepot.init;

import com._2884omgpy.hasbasinoutputfaucetdepot.HasBasinOutputFaucetDepot;
import com._2884omgpy.hasbasinoutputfaucetdepot.blockentity.HasBasinOutputFaucetDepotBlockEntity;
import com._2884omgpy.hasbasinoutputfaucetdepot.blockentity.HasHopperOutputDepotBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntity
{
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, HasBasinOutputFaucetDepot.MOD_ID);

    public static final Supplier<BlockEntityType<HasBasinOutputFaucetDepotBlockEntity>> HAS_BASIN_OUTPUT_FAUCET_DEPOT = BLOCK_ENTITIES.register("has_basin_output_faucet_depot", () -> BlockEntityType.Builder.of(HasBasinOutputFaucetDepotBlockEntity::new, ModBlock.HAS_BASIN_OUTPUT_FAUCET_DEPOT.get()).build(null));
    public static final Supplier<BlockEntityType<HasHopperOutputDepotBlockEntity>> HAS_HOPPER_OUTPUT_DEPOT = BLOCK_ENTITIES.register("has_hopper_output_depot", () -> BlockEntityType.Builder.of(HasHopperOutputDepotBlockEntity::new, ModBlock.HAS_HOPPER_OUTPUT_DEPOT.get()).build(null));

    public static void register(IEventBus eventBus)
    {
        BLOCK_ENTITIES.register(eventBus);
    }
}
