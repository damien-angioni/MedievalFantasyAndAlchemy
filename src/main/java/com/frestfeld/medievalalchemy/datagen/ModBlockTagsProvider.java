package com.frestfeld.medievalalchemy.datagen;


import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {


    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MedievalFantasyAndAlchemy.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.RAW_TIN_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.TIN_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.TIN_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_TIN_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get()))
                .add(ModBlocks.getRK(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.LAPIS_LAZULI_BRICKS.get()))
                .add(ModBlocks.getRK(ModBlocks.LAPIS_LAZULI_BRICKS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.LAPIS_LAZULI_BRICKS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.LAPIS_LAZULI_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.QUARTZ_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_QUARTZ_ORE.get()));
        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.getRK(ModBlocks.RAW_TIN_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.TIN_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.TIN_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_TIN_ORE.get()));
        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.getRK(ModBlocks.BRONZE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.RUBY_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_RUBY_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.RUBY_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.SILVER_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_SILVER_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.RAW_SILVER_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.SILVER_BLOCK.get()));
        tag(BlockTags.CROPS)
                .add(ModBlocks.getRK(ModBlocks.TEA_CROP.get()));
        tag(BlockTags.WALLS)
                .add(ModBlocks.getRK(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.LAPIS_LAZULI_BRICKS_WALL.get()));
    }
}
