package net.monarch.hailncrackers.common.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.monarch.hailncrackers.HailNCrackers;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(HailNCrackers.MODID);

    public static final DeferredBlock<Block> GLACITE_BLOCK;

    static {
        GLACITE_BLOCK = BLOCKS.registerSimpleBlock("glacite_block",
                _ -> BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_ICE));
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
