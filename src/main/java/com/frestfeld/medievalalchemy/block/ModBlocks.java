package com.frestfeld.medievalalchemy.block;
import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.block.crop.TeaCropBlock;
import com.frestfeld.medievalalchemy.block.custom.KettleBlock;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;


public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MedievalFantasyAndAlchemy.MODID);
    //Blocks are down there:
    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock("tin_block",properties -> new Block(properties
            .strength(3.0F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.IRON)
                    .mapColor(MapColor.COLOR_CYAN)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
            ));
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block",properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.COLOR_CYAN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> TIN_ORE = registerBlock("tin_ore",properties -> new Block(properties
            .strength(3.0F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DEEPSLATE_TIN_ORE = registerBlock("deepslate_tin_ore",properties -> new Block(properties
            .strength(4.5F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)
            .mapColor(MapColor.DEEPSLATE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> BRONZE_BLOCK = registerBlock("bronze_block",properties -> new Block(properties
            .strength(4.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.IRON)
            .mapColor(MapColor.COLOR_ORANGE)
            .instrument(NoteBlockInstrument.TRUMPET)
    ));
    public static final DeferredBlock<Block> RUBY_ORE = registerBlock("ruby_ore", properties -> new Block(properties
            .strength(3.0F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DEEPSLATE_RUBY_ORE = registerBlock("deepslate_ruby_ore", properties -> new Block(properties
            .strength(4.5F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)
            .mapColor(MapColor.DEEPSLATE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> RUBY_BLOCK = registerBlock("ruby_block", properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_RED)
            .instrument(NoteBlockInstrument.BIT)
    ));
    public static final DeferredBlock<Block> SILVER_ORE = registerBlock("silver_ore", properties -> new Block(properties
            .strength(3.0F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DEEPSLATE_SILVER_ORE = registerBlock("deepslate_silver_ore", properties -> new Block(properties
            .strength(4.5F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)
            .mapColor(MapColor.DEEPSLATE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> RAW_SILVER_BLOCK = registerBlock("raw_silver_block", properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_GRAY)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> SILVER_BLOCK = registerBlock("silver_block", properties -> new Block(properties
            .strength(3.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> SMALL_LAPIS_LAZULI_BRICKS = registerBlock("small_lapis_lazuli_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.LAPIS)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> SMALL_LAPIS_LAZULI_BRICKS_STAIRS = registerBlock("small_lapis_lazuli_bricks_stairs", properties -> new StairBlock(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.LAPIS)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> SMALL_LAPIS_LAZULI_BRICKS_SLAB = registerBlock("small_lapis_lazuli_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.LAPIS)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> SMALL_LAPIS_LAZULI_BRICKS_WALL = registerBlock("small_lapis_lazuli_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.LAPIS)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> LAPIS_LAZULI_BRICKS = registerBlock("lapis_lazuli_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.LAPIS)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> LAPIS_LAZULI_BRICKS_STAIRS = registerBlock("lapis_lazuli_bricks_stairs", properties -> new StairBlock(ModBlocks.LAPIS_LAZULI_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.LAPIS)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> LAPIS_LAZULI_BRICKS_SLAB = registerBlock("lapis_lazuli_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.LAPIS)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> LAPIS_LAZULI_BRICKS_WALL = registerBlock("lapis_lazuli_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.LAPIS)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> QUARTZ_ORE = registerBlock("quartz_ore", properties -> new Block(properties
            .strength(3.0F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DEEPSLATE_QUARTZ_ORE = registerBlock("deepslate_quartz_ore", properties -> new Block(properties
            .strength(4.5F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)
            .mapColor(MapColor.DEEPSLATE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> ANDESITE_BRICKS = registerBlock("andesite_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> ANDESITE_BRICKS_STAIRS = registerBlock("andesite_bricks_stairs", properties -> new StairBlock(ModBlocks.ANDESITE_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> ANDESITE_BRICKS_SLAB = registerBlock("andesite_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> ANDESITE_BRICKS_WALL = registerBlock("andesite_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DIORITE_BRICKS = registerBlock("diorite_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DIORITE_BRICKS_STAIRS = registerBlock("diorite_bricks_stairs", properties -> new StairBlock(ModBlocks.DIORITE_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DIORITE_BRICKS_SLAB = registerBlock("diorite_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DIORITE_BRICKS_WALL = registerBlock("diorite_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> GRANITE_BRICKS = registerBlock("granite_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.DIRT)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> GRANITE_BRICKS_STAIRS = registerBlock("granite_bricks_stairs", properties -> new StairBlock(ModBlocks.GRANITE_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.DIRT)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> GRANITE_BRICKS_SLAB = registerBlock("granite_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.DIRT)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> GRANITE_BRICKS_WALL = registerBlock("granite_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.DIRT)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_DRIPSTONE = registerBlock("polished_dripstone", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_DRIPSTONE_STAIRS = registerBlock("polished_dripstone_stairs", properties -> new StairBlock(ModBlocks.POLISHED_DRIPSTONE.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_DRIPSTONE_SLAB = registerBlock("polished_dripstone_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_DRIPSTONE_WALL = registerBlock("polished_dripstone_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DRIPSTONE_BRICKS = registerBlock("dripstone_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DRIPSTONE_BRICKS_STAIRS = registerBlock("dripstone_bricks_stairs", properties -> new StairBlock(ModBlocks.DRIPSTONE_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DRIPSTONE_BRICKS_SLAB = registerBlock("dripstone_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DRIPSTONE_BRICKS_WALL = registerBlock("dripstone_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_CALCITE = registerBlock("polished_calcite", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_CALCITE_STAIRS = registerBlock("polished_calcite_stairs", properties -> new StairBlock(ModBlocks.POLISHED_CALCITE.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_CALCITE_SLAB = registerBlock("polished_calcite_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_CALCITE_WALL = registerBlock("polished_calcite_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> CALCITE_BRICKS = registerBlock("calcite_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> CALCITE_BRICKS_STAIRS = registerBlock("calcite_bricks_stairs", properties -> new StairBlock(ModBlocks.CALCITE_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> CALCITE_BRICKS_SLAB = registerBlock("calcite_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> CALCITE_BRICKS_WALL = registerBlock("calcite_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> PHOSPHORUS_BLOCK = registerBlock("phosphorus_block", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> PHOSPHORUS_STAIRS = registerBlock("phosphorus_stairs", properties -> new StairBlock(ModBlocks.PHOSPHORUS_BLOCK.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> PHOSPHORUS_SLAB = registerBlock("phosphorus_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> PHOSPHORUS_WALL = registerBlock("phosphorus_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> CHISELED_PHOSPHORUS = registerBlock("chiseled_phosphorus", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_PHOSPHORUS = registerBlock("polished_phosphorus", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_PHOSPHORUS_STAIRS = registerBlock("polished_phosphorus_stairs", properties -> new StairBlock(ModBlocks.POLISHED_PHOSPHORUS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_PHOSPHORUS_SLAB = registerBlock("polished_phosphorus_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_PHOSPHORUS_WALL = registerBlock("polished_phosphorus_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> PHOSPHORUS_BRICKS = registerBlock("phosphorus_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> PHOSPHORUS_BRICKS_STAIRS = registerBlock("phosphorus_bricks_stairs", properties -> new StairBlock(ModBlocks.PHOSPHORUS_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> PHOSPHORUS_BRICKS_SLAB = registerBlock("phosphorus_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> PHOSPHORUS_BRICKS_WALL = registerBlock("phosphorus_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_PURPLE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> NITER_BLOCK = registerBlock("niter_block", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> NITER_STAIRS = registerBlock("niter_stairs", properties -> new StairBlock(ModBlocks.NITER_BLOCK.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> NITER_SLAB = registerBlock("niter_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> NITER_WALL = registerBlock("niter_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> CHISELED_NITER = registerBlock("chiseled_niter", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_NITER = registerBlock("polished_niter", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_NITER_STAIRS = registerBlock("polished_niter_stairs", properties -> new StairBlock(ModBlocks.POLISHED_NITER.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_NITER_SLAB = registerBlock("polished_niter_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> POLISHED_NITER_WALL = registerBlock("polished_niter_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> NITER_BRICKS = registerBlock("niter_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> NITER_BRICKS_STAIRS = registerBlock("niter_bricks_stairs", properties -> new StairBlock(ModBlocks.NITER_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> NITER_BRICKS_SLAB = registerBlock("niter_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> NITER_BRICKS_WALL = registerBlock("niter_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.TERRACOTTA_WHITE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));

    public static final DeferredBlock<Block> LEAD_ORE = registerBlock("lead_ore", properties -> new Block(properties
            .strength(3.0F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DEEPSLATE_LEAD_ORE = registerBlock("deepslate_lead_ore", properties -> new Block(properties
            .strength(4.5F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)
            .mapColor(MapColor.DEEPSLATE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> RAW_LEAD_BLOCK = registerBlock("raw_lead_block", properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.TERRACOTTA_BLACK)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> LEAD_BLOCK = registerBlock("lead_block", properties -> new Block(properties
            .strength(3.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.TERRACOTTA_BLACK)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> STEEL_BLOCK = registerBlock("steel_block", properties -> new Block(properties
            .strength(3.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_GRAY)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> WOOTZ_BLOCK = registerBlock("wootz_block", properties -> new Block(properties
            .strength(3.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_GRAY)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> CITRINE_ORE = registerBlock("citrine_ore", properties -> new Block(properties
            .strength(3.0F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DEEPSLATE_CITRINE_ORE = registerBlock("deepslate_citrine_ore", properties -> new Block(properties
            .strength(4.5F, 3.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)
            .mapColor(MapColor.DEEPSLATE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> CITRINE_BLOCK = registerBlock("citrine_block", properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_YELLOW)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> SMALL_GEODE = registerBlock("small_geode", properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.DEEPSLATE)
            .mapColor(MapColor.DEEPSLATE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> OPAL_BLOCK = registerBlock("opal_block", properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .noOcclusion()
    ));
    public static final DeferredBlock<Block> ONYX_BLOCK = registerBlock("onyx_block", properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_BLACK)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> AMBER_BLOCK = registerBlock("amber_block", properties -> new Block(properties
            .strength(5.0F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_ORANGE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DRIED_MUD_BRICKS = registerBlock("dried_mud_bricks", properties -> new Block(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.SAND)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DRIED_MUD_BRICKS_STAIRS = registerBlock("dried_mud_bricks_stairs", properties -> new StairBlock(ModBlocks.GRANITE_BRICKS.get().defaultBlockState(), properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.SAND)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DRIED_MUD_BRICKS_SLAB = registerBlock("dried_mud_bricks_slab", properties -> new SlabBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.SAND)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));
    public static final DeferredBlock<Block> DRIED_MUD_BRICKS_WALL = registerBlock("dried_mud_bricks_wall", properties -> new WallBlock(properties
            .strength(1.5F, 6.0F)
            .requiresCorrectToolForDrops()
            .sound(SoundType.STONE)
            .mapColor(MapColor.SAND)
            .instrument(NoteBlockInstrument.BASEDRUM)
    ));

    //crops
    public static final DeferredBlock<Block> TEA_CROP = BLOCKS.registerBlock("tea_crop", properties ->
            new TeaCropBlock(properties.randomTicks().instabreak().mapColor(MapColor.COLOR_GREEN).noCollision().pushReaction(PushReaction.POPPED).sound(SoundType.GRASS)));


    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static <T extends Block>  DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function){
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    //3d blocks
    public static final DeferredBlock<Block> KETTLE = registerBlock("kettle",
            properties -> new KettleBlock(properties
                    .strength(2.0F, 3.0F)
                    .sound(SoundType.LANTERN)
                    .noOcclusion()));
//flowers
    public static final DeferredBlock<TallFlowerBlock> ETINTROF_TALL = registerBlock("etintrof_tall",
        properties -> new TallFlowerBlock(
                properties.mapColor(MapColor.PLANT)
                        .noCollision()
                        .instabreak()
                        .sound(SoundType.GRASS)
                        .offsetType(BlockBehaviour.OffsetType.XZ)
                        .pushReaction(PushReaction.POPPED)));
    public static final DeferredBlock<FlowerBlock> COMFREY = registerBlock("comfrey",
        properties -> new FlowerBlock(MobEffects.REGENERATION, 8.0F,
                properties.mapColor(MapColor.PLANT)
                        .noCollision()
                        .instabreak()
                        .sound(SoundType.GRASS)
                        .offsetType(BlockBehaviour.OffsetType.XZ)
                        .pushReaction(PushReaction.POPPED)));
    public static final DeferredBlock<FlowerPotBlock> POTTED_COMFREY = BLOCKS.registerBlock("potted_comfrey",
            properties -> new FlowerPotBlock(COMFREY.get(),
                    properties.instabreak()
                            .noOcclusion()
                            .pushReaction(PushReaction.POPPED)));
    public static final DeferredBlock<FlowerBlock> PLANTAIN = registerBlock("plantain",
            properties -> new FlowerBlock(MobEffects.INSTANT_HEALTH, 8.0F,
                    properties.mapColor(MapColor.PLANT)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.POPPED)));
    public static final DeferredBlock<FlowerPotBlock> POTTED_PLANTAIN = BLOCKS.registerBlock("potted_plantain",
            properties -> new FlowerPotBlock(PLANTAIN.get(),
                    properties.instabreak()
                            .noOcclusion()
                            .pushReaction(PushReaction.POPPED)));
    public static final DeferredBlock<FlowerBlock> WILD_TEA = registerBlock("wild_tea",
            properties -> new FlowerBlock(MobEffects.SPEED, 8.0F,
                    properties.mapColor(MapColor.PLANT)
                            .noCollision()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .offsetType(BlockBehaviour.OffsetType.XZ)
                            .pushReaction(PushReaction.POPPED)));

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) { ModItems.ITEMS.registerItem(name,properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));}

    // load the blocks register on Mod Event Bus.
    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}