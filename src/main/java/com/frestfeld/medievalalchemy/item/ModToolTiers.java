package com.frestfeld.medievalalchemy.item;

import com.frestfeld.medievalalchemy.tags.ModTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolTiers {
    public static final ToolMaterial EMERALD = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_EMERALD_TOOL,
            2031,8.0f,3.0f,22,ModTags.Items.EMERALD_REPAIRABLE);
    public static final ToolMaterial RUBY = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_RUBY_TOOL,
            4063,4.0f,1.0f,18,ModTags.Items.RUBY_REPAIRABLE);
    public static final ToolMaterial BRONZE = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_BRONZE_TOOL,
            450,6.0f,2.0f,10,ModTags.Items.BRONZE_REPAIRABLE);
}
