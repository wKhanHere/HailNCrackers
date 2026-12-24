package net.monarch.hailncrackers.common.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.monarch.hailncrackers.common.block.ModBlocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.monarch.hailncrackers.HailNCrackers;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HailNCrackers.MODID);

    public static final DeferredItem<Item> GLACITE;
    public static final DeferredItem<BlockItem> GLACITE_BLOCK;
    public static final DeferredItem<Item> FROST_KATANA;

    static {
        GLACITE = ITEMS.registerSimpleItem("glacite");
        GLACITE_BLOCK = ITEMS.registerSimpleBlockItem("glacite_block", ModBlocks.GLACITE_BLOCK);
        FROST_KATANA = ITEMS.registerItem("frost_katana", FrostKatana::new,
                p -> p.food(new FoodProperties.Builder().alwaysEdible().nutrition(1).saturationModifier(2f).build()));
    }

//    private static DeferredItem<Item> registerFoodItem() {
//
//    }

    public static void registerRegistry(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
