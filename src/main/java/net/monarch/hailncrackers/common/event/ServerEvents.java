package net.monarch.hailncrackers.common.event;

import net.minecraft.world.item.CreativeModeTabs;
import net.monarch.hailncrackers.HailNCrackers;
import net.monarch.hailncrackers.common.item.ModItems;
import net.monarch.hailncrackers.common.tab.ModCreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@EventBusSubscriber(modid = HailNCrackers.MODID, value = Dist.DEDICATED_SERVER)
public class ServerEvents {

    @SubscribeEvent
    public static void addItemsToCreativeModeTab(BuildCreativeModeTabContentsEvent event) {
        ModCreativeModeTabs.addItemToCreativeModeTab(event, CreativeModeTabs.COMBAT, ModItems.FROST_KATANA);
    }
}
