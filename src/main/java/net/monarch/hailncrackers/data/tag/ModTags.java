package net.monarch.hailncrackers.data.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.monarch.hailncrackers.HailNCrackers;

public class ModTags {
    public static class Items {
        public static TagKey<Item> GLACITE_TOOL_MATERIALS = create("glacite_tool_materials");

        private static TagKey<Item> create(String id) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(HailNCrackers.MODID, id));
        }
    }
}
