package net.monarch.hailncrackers.common.tab;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.monarch.hailncrackers.HailNCrackers;
import net.monarch.hailncrackers.common.item.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HailNCrackers.MODID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.hailncrackers")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> ModItems.GLACITE.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModItems.GLACITE.get());// Add the example item to the tab. For your own tabs, this method is preferred over the event
            }).build());

    public static void addItemToCreativeModeTab(BuildCreativeModeTabContentsEvent event,
                                                ResourceKey<CreativeModeTab> tab, DeferredItem<Item> item) {
        if (event.getTabKey() == tab)
            event.accept(item);
    }

    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
