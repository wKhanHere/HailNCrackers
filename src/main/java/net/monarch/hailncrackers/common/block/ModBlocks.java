package net.monarch.hailncrackers.common.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.monarch.hailncrackers.HailNCrackers;

public class ModBlocks {

    // Create a Deferred Register to hold Blocks which will all be registered under the "hailncrackers" namespace
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(HailNCrackers.MODID);

    // Creates a new Block with the id "hailncrackers:example_block", combining the namespace and path
    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS
            .registerSimpleBlock("example_block", p -> p.mapColor(MapColor.STONE));
}
