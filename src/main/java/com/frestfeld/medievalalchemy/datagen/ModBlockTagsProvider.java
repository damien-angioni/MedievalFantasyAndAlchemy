package com.frestfeld.medievalalchemy.datagen;


import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.tags.ModTags;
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
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_QUARTZ_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.BRONZE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.RUBY_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_RUBY_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.RUBY_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.CITRINE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_CITRINE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.CITRINE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.SMALL_GEODE.get()))
                .add(ModBlocks.getRK(ModBlocks.OPAL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.ONYX_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.SILVER_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_SILVER_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.RAW_SILVER_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.SILVER_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.LEAD_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_LEAD_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.RAW_LEAD_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.LEAD_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.STEEL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.WOOTZ_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_BRICKS.get()))
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_BRICKS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_BRICKS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.DIORITE_BRICKS.get()))
                .add(ModBlocks.getRK(ModBlocks.DIORITE_BRICKS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.DIORITE_BRICKS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.DIORITE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.GRANITE_BRICKS.get()))
                .add(ModBlocks.getRK(ModBlocks.GRANITE_BRICKS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.GRANITE_BRICKS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.GRANITE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICKS.get()))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICKS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICKS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_BRICKS.get()))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_BRICKS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_BRICKS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.PHOSPHORUS_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.PHOSPHORUS_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.PHOSPHORUS_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.PHOSPHORUS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.CHISELED_PHOSPHORUS.get()))
                .add(ModBlocks.getRK(ModBlocks.NITER_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.NITER_STAIRS.get()))
                .add(ModBlocks.getRK(ModBlocks.NITER_SLAB.get()))
                .add(ModBlocks.getRK(ModBlocks.NITER_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.CHISELED_NITER.get()))
                .add(ModBlocks.getRK(ModBlocks.AMBER_BLOCK.get()));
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
                .add(ModBlocks.getRK(ModBlocks.SILVER_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.LEAD_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_LEAD_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.RAW_LEAD_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.LEAD_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.STEEL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.WOOTZ_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.CITRINE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.DEEPSLATE_CITRINE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.CITRINE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.SMALL_GEODE.get()))
                .add(ModBlocks.getRK(ModBlocks.OPAL_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.ONYX_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.AMBER_BLOCK.get()));
        tag(BlockTags.CROPS)
                .add(ModBlocks.getRK(ModBlocks.TEA_CROP.get()));
        tag(BlockTags.WALLS)
                .add(ModBlocks.getRK(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.LAPIS_LAZULI_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.ANDESITE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.DIORITE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.GRANITE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_CALCITE_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.CALCITE_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.PHOSPHORUS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_PHOSPHORUS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.PHOSPHORUS_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.NITER_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_NITER_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.NITER_BRICKS_WALL.get()))
                .add(ModBlocks.getRK(ModBlocks.DRIED_MUD_BRICKS_WALL.get()));
        tag(BlockTags.SMALL_FLOWERS)
                .add(ModBlocks.getRK(ModBlocks.COMFREY.get()))
                .add(ModBlocks.getRK(ModBlocks.PLANTAIN.get()))
                .add(ModBlocks.getRK(ModBlocks.WILD_TEA.get()));
        tag(ModTags.Blocks.NEEDS_EMERALD_TOOL)
                .addTags(BlockTags.NEEDS_DIAMOND_TOOL);
        tag(ModTags.Blocks.INCORRECT_FOR_EMERALD_TOOL)
                .addTags(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);
        tag(ModTags.Blocks.NEEDS_RUBY_TOOL)
                .addTags(BlockTags.NEEDS_IRON_TOOL);
        tag(ModTags.Blocks.INCORRECT_FOR_RUBY_TOOL)
                .addTags(BlockTags.INCORRECT_FOR_IRON_TOOL);
        tag(ModTags.Blocks.INCORRECT_FOR_BRONZE_TOOL)
                .addTags(BlockTags.INCORRECT_FOR_IRON_TOOL);
        // Plants
        tag(BlockTags.FLOWERS).add(ModBlocks.getRK(ModBlocks.ETINTROF_TALL.get()));
        // Potted
        tag(BlockTags.FLOWER_POTS)
                .add(ModBlocks.getRK(ModBlocks.POTTED_COMFREY.get()));
        tag(BlockTags.FLOWER_POTS)
                .add(ModBlocks.getRK(ModBlocks.POTTED_PLANTAIN.get()));
    }
}
