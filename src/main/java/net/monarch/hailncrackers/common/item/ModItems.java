package net.monarch.hailncrackers.common.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.monarch.hailncrackers.HailNCrackers;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HailNCrackers.MODID);

    // Creates a new BlockItem with the id "hailncrackers:example_block", combining the namespace and path
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS
            .registerSimpleBlockItem("example_block", EXAMPLE_BLOCK);
    // Creates a new food item with the id "hailncrackers:example_id", nutrition 1 and saturation 2
    public static final DeferredItem<Item> EXAMPLE_ITEM = ITEMS
            .registerSimpleItem("example_item", p -> p.food(
                    new FoodProperties.Builder().alwaysEdible().nutrition(1).saturationModifier(2f).build()
            ));

}
