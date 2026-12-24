package net.monarch.hailncrackers;

import net.monarch.hailncrackers.common.block.ModBlocks;
import net.monarch.hailncrackers.common.item.ModItems;
import net.monarch.hailncrackers.common.tab.ModCreativeModeTabs;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

@Mod(HailNCrackers.MODID)
public class HailNCrackers {
    public static final String MODID = "hailncrackers";
    public static final Logger LOGGER = LogUtils.getLogger();

    public HailNCrackers(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.register(modEventBus);
        ModItems.registerRegistry(modEventBus);
        ModCreativeModeTabs.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.SYNCED, Config.SPEC, "hailncrackers-common");
    }
}
