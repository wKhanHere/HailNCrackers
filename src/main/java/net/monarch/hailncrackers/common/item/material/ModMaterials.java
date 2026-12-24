package net.monarch.hailncrackers.common.item.material;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;
import net.monarch.hailncrackers.data.tag.ModTags;

public class ModMaterials {
    public static final ToolMaterial glaciteMaterial = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1561,
            8.5F,
            3.0F,
            22,
            ModTags.Items.GLACITE_TOOL_MATERIALS
    );
}
