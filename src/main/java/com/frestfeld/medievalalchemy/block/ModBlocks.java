package com.frestfeld.medievalalchemy.block;
import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.block.crop.TeaCropBlock;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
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
    public static final DeferredBlock<Block> TEA_CROP = BLOCKS.registerBlock("tea_crop",properties ->
            new TeaCropBlock(properties.randomTicks().instabreak().mapColor(MapColor.COLOR_GREEN).noCollision().pushReaction(PushReaction.DESTROY).sound(SoundType.GRASS)));

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static <T extends Block>  DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function){
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) { ModItems.ITEMS.registerItem(name,properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));}

    // load the blocks register on Mod Event Bus.
    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}