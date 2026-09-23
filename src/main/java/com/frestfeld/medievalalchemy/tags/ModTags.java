package com.frestfeld.medievalalchemy.tags;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks{
        public static final  TagKey<Block> NEEDS_EMERALD_TOOL = createTag("needs_emerald_tool");
        public static final  TagKey<Block> INCORRECT_FOR_EMERALD_TOOL = createTag("incorrect_for_emerald_tool");

        private static TagKey<Block> createTag(String name){
            return BlockTags.create(Identifier.fromNamespaceAndPath(MedievalFantasyAndAlchemy.MODID, name));
        }
    }
    public static class Items{
        public static final TagKey<Item> EMERALD_REPAIRABLE = createTag("emerald_repairable");

        private static TagKey<Item> createTag(String name){
            return ItemTags.create(Identifier.fromNamespaceAndPath(MedievalFantasyAndAlchemy.MODID, name));
        }
    }
}
