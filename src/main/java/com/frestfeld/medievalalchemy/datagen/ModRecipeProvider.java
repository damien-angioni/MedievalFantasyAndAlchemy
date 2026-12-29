package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }
    public static void bootstrap(BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        new ModRecipeProvider(recipeContext, advancementContext).buildRecipes();
    }


    @Override
    public void buildRecipes() {
        //Tin group
        List<ItemLike> TIN_SMELTABLES = List.of(ModItems.RAW_TIN,ModBlocks.TIN_ORE,ModBlocks.DEEPSLATE_TIN_ORE);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TIN_BLOCK.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ModItems.TIN_INGOT.get())
                .unlockedBy(getHasName(ModItems.TIN_INGOT.get()), has(ModItems.TIN_INGOT))
                .group("tin")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.TIN_INGOT.get(), 9)
                .requires(ModBlocks.TIN_BLOCK)
                .unlockedBy(getHasName(ModBlocks.TIN_BLOCK.get()), has(ModBlocks.TIN_BLOCK))
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.TIN_NUGGET.get(), 9)
                .requires(ModItems.TIN_INGOT)
                .unlockedBy(getHasName(ModItems.TIN_INGOT.get()), has(ModItems.TIN_INGOT))
                .save(output);
        shaped(RecipeCategory.MISC, ModItems.TIN_INGOT.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ModItems.TIN_NUGGET.get())
                .unlockedBy(getHasName(ModItems.TIN_NUGGET.get()), has(ModItems.TIN_NUGGET))
                .group("tin")
                .save(output,"medievalalchemy:tin_ingot_from_nuggets");
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_TIN_BLOCK.get())
                .pattern("TTT")
                .pattern("TTT")
                .pattern("TTT")
                .define('T', ModItems.RAW_TIN.get())
                .unlockedBy(getHasName(ModItems.RAW_TIN.get()), has(ModItems.RAW_TIN))
                .group("tin")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.RAW_TIN.get(), 9)
                .requires(ModBlocks.RAW_TIN_BLOCK)
                .unlockedBy(getHasName(ModBlocks.RAW_TIN_BLOCK.get()), has(ModBlocks.RAW_TIN_BLOCK))
                .save(output);
        oreSmelting(TIN_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.TIN_INGOT.get(),0.25f,200,"tin");
        oreBlasting(TIN_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.TIN_INGOT.get(),0.25f,100,"tin");
        shaped(RecipeCategory.DECORATIONS, ModBlocks.KETTLE.get())
                .pattern(" T ")
                .pattern("T T")
                .pattern("TTT")
                .define('T', ModItems.TIN_INGOT.get())
                .unlockedBy(getHasName(ModItems.TIN_INGOT.get()), has(ModItems.TIN_INGOT))
                .group("tin")
                .save(output);

        //Bronze group
        List<ItemLike> BRONZE_CHARGE = List.of(ModItems.BRONZE_BLAST);
        shapeless(RecipeCategory.MISC, ModItems.BRONZE_BLAST.get())
                .requires(ModItems.TIN_NUGGET.get(), 4)
                .requires(Items.COPPER_NUGGET, 4)
                .requires(ItemTags.COALS)
                .unlockedBy(getHasName(ModItems.TIN_NUGGET.get()), has(ModItems.TIN_NUGGET.get()))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BRONZE_BLOCK.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ModItems.BRONZE_INGOT.get())
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.BRONZE_INGOT.get(), 9)
                .requires(ModBlocks.BRONZE_BLOCK)
                .unlockedBy(getHasName(ModBlocks.BRONZE_BLOCK.get()), has(ModBlocks.BRONZE_BLOCK))
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.BRONZE_NUGGET.get(), 9)
                .requires(ModItems.BRONZE_INGOT)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .save(output);
        shaped(RecipeCategory.MISC, ModItems.BRONZE_INGOT.get())
                .pattern("BBB")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ModItems.BRONZE_NUGGET.get())
                .unlockedBy(getHasName(ModItems.BRONZE_NUGGET.get()), has(ModItems.BRONZE_NUGGET))
                .group("bronze")
                .save(output,"medievalalchemy:bronze_ingot_from_nuggets");
        shaped(RecipeCategory.COMBAT, ModItems.BRONZE_SWORD.get())
                .pattern("B")
                .pattern("B")
                .pattern("S")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.BRONZE_PICKAXE.get())
                .pattern("BBB")
                .pattern(" S ")
                .pattern(" S ")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.BRONZE_AXE.get())
                .pattern("BB")
                .pattern("BS")
                .pattern(" S")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.BRONZE_AXE.get())
                .pattern("BB")
                .pattern("SB")
                .pattern("S ")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output, "reverse_bronze_axe");
        shaped(RecipeCategory.TOOLS, ModItems.BRONZE_SHOVEL.get())
                .pattern("B")
                .pattern("S")
                .pattern("S")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.BRONZE_HOE.get())
                .pattern("BB")
                .pattern(" S")
                .pattern(" S")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.BRONZE_HOE.get())
                .pattern("BB")
                .pattern("S ")
                .pattern("S ")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output, "reverse_bronze_hoe");
        shaped(RecipeCategory.COMBAT, ModItems.BRONZE_SPEAR.get())
                .pattern("  B")
                .pattern(" S ")
                .pattern("S  ")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.BRONZE_SPEAR.get())
                .pattern("B  ")
                .pattern(" S ")
                .pattern("  S")
                .define('B', ModItems.BRONZE_INGOT.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output, "reversed_bronze_spear");
        shaped(RecipeCategory.COMBAT, ModItems.BRONZE_HELMET.get())
                .pattern("BBB")
                .pattern("B B")
                .define('B', ModItems.BRONZE_INGOT.get())
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.BRONZE_CHESTPLATE.get())
                .pattern("B B")
                .pattern("BBB")
                .pattern("BBB")
                .define('B', ModItems.BRONZE_INGOT.get())
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.BRONZE_LEGGINGS.get())
                .pattern("BBB")
                .pattern("B B")
                .pattern("B B")
                .define('B', ModItems.BRONZE_INGOT.get())
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.BRONZE_BOOTS.get())
                .pattern("B B")
                .pattern("B B")
                .define('B', ModItems.BRONZE_INGOT.get())
                .unlockedBy(getHasName(ModItems.BRONZE_INGOT.get()), has(ModItems.BRONZE_INGOT))
                .group("bronze")
                .save(output);

        oreBlasting(BRONZE_CHARGE, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.BRONZE_INGOT.get(),0.25f,100,"bronze");

        //Ruby group
        List<ItemLike> RUBY_SMELTABLES = List.of(ModBlocks.RUBY_ORE,ModBlocks.DEEPSLATE_RUBY_ORE);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUBY_BLOCK.get())
                .pattern("RRR")
                .pattern("RRR")
                .pattern("RRR")
                .define('R', ModItems.RUBY.get())
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.RUBY.get(), 9)
                .requires(ModBlocks.RUBY_BLOCK)
                .unlockedBy(getHasName(ModBlocks.RUBY_BLOCK.get()), has(ModBlocks.RUBY_BLOCK))
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.RUBY_SWORD.get())
                .pattern("R")
                .pattern("R")
                .pattern("S")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.RUBY_PICKAXE.get())
                .pattern("RRR")
                .pattern(" S ")
                .pattern(" S ")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.RUBY_AXE.get())
                .pattern("RR")
                .pattern("RS")
                .pattern(" S")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.RUBY_AXE.get())
                .pattern("RR")
                .pattern("SR")
                .pattern("S ")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output, "reverse_ruby_axe");
        shaped(RecipeCategory.TOOLS, ModItems.RUBY_SHOVEL.get())
                .pattern("R")
                .pattern("S")
                .pattern("S")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.RUBY_HOE.get())
                .pattern("RR")
                .pattern(" S")
                .pattern(" S")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.RUBY_HOE.get())
                .pattern("RR")
                .pattern("S ")
                .pattern("S ")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output, "reverse_ruby_hoe");
        shaped(RecipeCategory.COMBAT, ModItems.RUBY_SPEAR.get())
                .pattern("  R")
                .pattern(" S ")
                .pattern("S  ")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.RUBY_SPEAR.get())
                .pattern("R  ")
                .pattern(" S ")
                .pattern("  S")
                .define('R', ModItems.RUBY.get())
                .define('S', Items.STICK)
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output, "reversed_ruby_spear");
        shaped(RecipeCategory.COMBAT, ModItems.RUBY_HELMET.get())
                .pattern("RRR")
                .pattern("R R")
                .define('R', ModItems.RUBY.get())
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.RUBY_CHESTPLATE.get())
                .pattern("R R")
                .pattern("RRR")
                .pattern("RRR")
                .define('R', ModItems.RUBY.get())
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.RUBY_LEGGINGS.get())
                .pattern("RRR")
                .pattern("R R")
                .pattern("R R")
                .define('R', ModItems.RUBY.get())
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.RUBY_BOOTS.get())
                .pattern("R R")
                .pattern("R R")
                .define('R', ModItems.RUBY.get())
                .unlockedBy(getHasName(ModItems.RUBY.get()), has(ModItems.RUBY))
                .group("ruby")
                .save(output);
        oreSmelting(RUBY_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.RUBY.get(),0.25f,200,"ruby");
        oreBlasting(RUBY_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.RUBY.get(),0.25f,100,"ruby");

        //Emerald Groop
        shaped(RecipeCategory.COMBAT, ModItems.EMERALD_SWORD.get())
                .pattern("E")
                .pattern("E")
                .pattern("S")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.EMERALD_PICKAXE.get())
                .pattern("EEE")
                .pattern(" S ")
                .pattern(" S ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.EMERALD_AXE.get())
                .pattern("EE")
                .pattern("ES")
                .pattern(" S")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.EMERALD_AXE.get())
                .pattern("EE")
                .pattern("SE")
                .pattern("S ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output, "reverse_emerald_axe");
        shaped(RecipeCategory.TOOLS, ModItems.EMERALD_SHOVEL.get())
                .pattern("E")
                .pattern("S")
                .pattern("S")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.EMERALD_HOE.get())
                .pattern("EE")
                .pattern(" S")
                .pattern(" S")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.TOOLS, ModItems.EMERALD_HOE.get())
                .pattern("EE")
                .pattern("S ")
                .pattern("S ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output, "reverse_emerald_hoe");
        shaped(RecipeCategory.COMBAT, ModItems.EMERALD_SPEAR.get())
                .pattern("  E")
                .pattern(" S ")
                .pattern("S  ")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.EMERALD_SPEAR.get())
                .pattern("E  ")
                .pattern(" S ")
                .pattern("  S")
                .define('E', Items.EMERALD)
                .define('S', Items.STICK)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output, "reversed_emerald_spear");
        shaped(RecipeCategory.COMBAT, ModItems.EMERALD_HELMET.get())
                .pattern("EEE")
                .pattern("E E")
                .define('E', Items.EMERALD)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.EMERALD_CHESTPLATE.get())
                .pattern("E E")
                .pattern("EEE")
                .pattern("EEE")
                .define('E', Items.EMERALD)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.EMERALD_LEGGINGS.get())
                .pattern("EEE")
                .pattern("E E")
                .pattern("E E")
                .define('E', Items.EMERALD)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);
        shaped(RecipeCategory.COMBAT, ModItems.EMERALD_BOOTS.get())
                .pattern("E E")
                .pattern("E E")
                .define('E', Items.EMERALD)
                .unlockedBy("has_emerald", has(Items.EMERALD))
                .group("emerald")
                .save(output);

        //Silver Group
        List<ItemLike> SILVER_SMELTABLES = List.of(ModItems.RAW_SILVER,ModBlocks.SILVER_ORE,ModBlocks.DEEPSLATE_SILVER_ORE);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SILVER_BLOCK.get())
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', ModItems.SILVER_INGOT.get())
                .unlockedBy(getHasName(ModItems.SILVER_INGOT.get()), has(ModItems.SILVER_INGOT))
                .group("silver")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.SILVER_INGOT.get(), 9)
                .requires(ModBlocks.SILVER_BLOCK)
                .unlockedBy(getHasName(ModBlocks.SILVER_BLOCK.get()), has(ModBlocks.SILVER_BLOCK))
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.SILVER_NUGGET.get(), 9)
                .requires(ModItems.SILVER_INGOT)
                .unlockedBy(getHasName(ModItems.SILVER_INGOT.get()), has(ModItems.SILVER_INGOT))
                .save(output);
        shaped(RecipeCategory.MISC, ModItems.SILVER_INGOT.get())
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', ModItems.SILVER_NUGGET.get())
                .unlockedBy(getHasName(ModItems.SILVER_NUGGET.get()), has(ModItems.SILVER_NUGGET))
                .group("silver")
                .save(output,"medievalalchemy:silver_ingot_from_nuggets");
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_SILVER_BLOCK.get())
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', ModItems.RAW_SILVER.get())
                .unlockedBy(getHasName(ModItems.RAW_SILVER.get()), has(ModItems.RAW_SILVER))
                .group("silver")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.RAW_SILVER.get(), 9)
                .requires(ModBlocks.RAW_SILVER_BLOCK)
                .unlockedBy(getHasName(ModBlocks.RAW_SILVER_BLOCK.get()), has(ModBlocks.RAW_SILVER_BLOCK))
                .save(output);
        oreSmelting(SILVER_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.SILVER_INGOT.get(),0.25f,200,"silver");
        oreBlasting(SILVER_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.SILVER_INGOT.get(),0.25f,100,"silver");

        //Lapis Lazuli group
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get(), 4)
                .pattern("LL")
                .pattern("LL")
                .define('L', Items.LAPIS_LAZULI)
                .unlockedBy("has_lapis_lazuli", has(Items.LAPIS_LAZULI))
                .group("lapis_lazuli")
                .save(output);
        stairBuilder(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS))
                .unlockedBy(getHasName(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get()), has(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS))
                .group("lapis_lazuli")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_SLAB.get(), ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_WALL.get(), ModBlocks.SMALL_LAPIS_LAZULI_BRICKS);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LAPIS_LAZULI_BRICKS.get(), 4)
                .pattern("SS")
                .pattern("SS")
                .define('S', ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get())
                .unlockedBy(getHasName(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get()), has(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS))
                .group("lapis_lazuli")
                .save(output);
        stairBuilder(ModBlocks.LAPIS_LAZULI_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.LAPIS_LAZULI_BRICKS))
                .unlockedBy(getHasName(ModBlocks.LAPIS_LAZULI_BRICKS.get()), has(ModBlocks.LAPIS_LAZULI_BRICKS))
                .group("lapis_lazuli")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LAPIS_LAZULI_BRICKS_SLAB.get(), ModBlocks.LAPIS_LAZULI_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LAPIS_LAZULI_BRICKS_WALL.get(), ModBlocks.LAPIS_LAZULI_BRICKS);

        //Quartz group
        List<ItemLike> QUARTZ_SMELTABLES = List.of(ModBlocks.QUARTZ_ORE,ModBlocks.DEEPSLATE_QUARTZ_ORE);
        oreSmelting(QUARTZ_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.QUARTZ,0.25f,200,"silver");
        oreBlasting(QUARTZ_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, Items.QUARTZ,0.25f,100,"silver");

        //Andesite group
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANDESITE_BRICKS.get(), 4)
                .pattern("AA")
                .pattern("AA")
            .define('A', Items.ANDESITE)
                .unlockedBy("has_andesite", has(Items.ANDESITE))
                .group("andesite")
                .save(output);
        stairBuilder(ModBlocks.ANDESITE_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.ANDESITE_BRICKS))
                .unlockedBy(getHasName(ModBlocks.ANDESITE_BRICKS.get()), has(ModBlocks.ANDESITE_BRICKS))
                .group("andesite")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANDESITE_BRICKS_SLAB.get(), ModBlocks.ANDESITE_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANDESITE_BRICKS_WALL.get(), ModBlocks.ANDESITE_BRICKS);

        //Diorite group
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DIORITE_BRICKS.get(), 4)
                .pattern("DD")
                .pattern("DD")
                .define('D', Items.DIORITE)
                .unlockedBy("has_diorite", has(Items.DIORITE))
                .group("diorite")
                .save(output);
        stairBuilder(ModBlocks.DIORITE_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.DIORITE_BRICKS))
                .unlockedBy(getHasName(ModBlocks.DIORITE_BRICKS.get()), has(ModBlocks.DIORITE_BRICKS))
                .group("diorite")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DIORITE_BRICKS_SLAB.get(), ModBlocks.DIORITE_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DIORITE_BRICKS_WALL.get(), ModBlocks.DIORITE_BRICKS);

        //Granite group
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRANITE_BRICKS.get(), 4)
                .pattern("GG")
                .pattern("GG")
                .define('G', Items.GRANITE)
                .unlockedBy("has_granite", has(Items.GRANITE))
                .group("granite")
                .save(output);
        stairBuilder(ModBlocks.GRANITE_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.GRANITE_BRICKS))
                .unlockedBy(getHasName(ModBlocks.GRANITE_BRICKS.get()), has(ModBlocks.GRANITE_BRICKS))
                .group("granite")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRANITE_BRICKS_SLAB.get(), ModBlocks.GRANITE_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRANITE_BRICKS_WALL.get(), ModBlocks.GRANITE_BRICKS);

        //Dripstone group
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE.get(), 4)
                .pattern("DD")
                .pattern("DD")
                .define('D', Items.DRIPSTONE_BLOCK)
                .unlockedBy("has_dripstone_block", has(Items.DRIPSTONE_BLOCK))
                .group("dripstone")
                .save(output);
        stairBuilder(ModBlocks.POLISHED_DRIPSTONE_STAIRS.get(), Ingredient.of(ModBlocks.POLISHED_DRIPSTONE))
                .unlockedBy(getHasName(ModBlocks.POLISHED_DRIPSTONE.get()), has(ModBlocks.POLISHED_DRIPSTONE))
                .group("dripstone")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_SLAB.get(), ModBlocks.POLISHED_DRIPSTONE.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_WALL.get(), ModBlocks.POLISHED_DRIPSTONE);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICKS.get(), 4)
                .pattern("PP")
                .pattern("PP")
                .define('P', ModBlocks.POLISHED_DRIPSTONE.get())
                .unlockedBy(getHasName(ModBlocks.DRIPSTONE_BRICKS.get()), has(ModBlocks.DRIPSTONE_BRICKS))
                .group("dripstone")
                .save(output);
        stairBuilder(ModBlocks.DRIPSTONE_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.DRIPSTONE_BRICKS))
                .unlockedBy(getHasName(ModBlocks.DRIPSTONE_BRICKS.get()), has(ModBlocks.DRIPSTONE_BRICKS))
                .group("dripstone")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICKS_SLAB.get(), ModBlocks.DRIPSTONE_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICKS_WALL.get(), ModBlocks.DRIPSTONE_BRICKS);

        //Calcite group
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE.get(), 4)
                .pattern("CC")
                .pattern("CC")
                .define('C', Items.CALCITE)
                .unlockedBy("has_calcite", has(Items.CALCITE))
                .group("calcite")
                .save(output);
        stairBuilder(ModBlocks.POLISHED_CALCITE_STAIRS.get(), Ingredient.of(ModBlocks.POLISHED_CALCITE))
                .unlockedBy(getHasName(ModBlocks.POLISHED_CALCITE.get()), has(ModBlocks.POLISHED_CALCITE))
                .group("calcite")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_SLAB.get(), ModBlocks.POLISHED_CALCITE.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_WALL.get(), ModBlocks.POLISHED_CALCITE);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_BRICKS.get(), 4)
                .pattern("PP")
                .pattern("PP")
                .define('P', ModBlocks.POLISHED_CALCITE.get())
                .unlockedBy(getHasName(ModBlocks.POLISHED_CALCITE.get()), has(ModBlocks.POLISHED_CALCITE))
                .group("calcite")
                .save(output);
        stairBuilder(ModBlocks.CALCITE_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.CALCITE_BRICKS))
                .unlockedBy(getHasName(ModBlocks.CALCITE_BRICKS.get()), has(ModBlocks.CALCITE_BRICKS))
                .group("calcite")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_BRICKS_SLAB.get(), ModBlocks.CALCITE_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_BRICKS_WALL.get(), ModBlocks.CALCITE_BRICKS);

        //Phosphorus group
        stairBuilder(ModBlocks.PHOSPHORUS_STAIRS.get(), Ingredient.of(ModBlocks.PHOSPHORUS_BLOCK))
                .unlockedBy(getHasName(ModBlocks.PHOSPHORUS_BLOCK.get()), has(ModBlocks.PHOSPHORUS_BLOCK))
                .group("phosphorus")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PHOSPHORUS_SLAB.get(), ModBlocks.PHOSPHORUS_BLOCK.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PHOSPHORUS_WALL.get(), ModBlocks.PHOSPHORUS_BLOCK);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PHOSPHORUS.get())
                .pattern("P")
                .pattern("P")
                .define('P', ModBlocks.PHOSPHORUS_SLAB.get())
                .unlockedBy(getHasName(ModBlocks.PHOSPHORUS_SLAB.get()), has(ModBlocks.PHOSPHORUS_SLAB))
                .group("phosphorus")
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PHOSPHORUS.get(), 4)
                .pattern("PP")
                .pattern("PP")
                .define('P', ModBlocks.PHOSPHORUS_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.PHOSPHORUS_BLOCK.get()), has(ModBlocks.PHOSPHORUS_BLOCK))
                .group("phosphorus")
                .save(output);
        stairBuilder(ModBlocks.POLISHED_PHOSPHORUS_STAIRS.get(), Ingredient.of(ModBlocks.POLISHED_PHOSPHORUS))
                .unlockedBy(getHasName(ModBlocks.POLISHED_PHOSPHORUS.get()), has(ModBlocks.POLISHED_PHOSPHORUS))
                .group("phosphorus")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PHOSPHORUS_SLAB.get(), ModBlocks.POLISHED_PHOSPHORUS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PHOSPHORUS_WALL.get(), ModBlocks.POLISHED_PHOSPHORUS);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PHOSPHORUS_BRICKS.get(), 4)
                .pattern("PP")
                .pattern("PP")
                .define('P', ModBlocks.POLISHED_PHOSPHORUS.get())
                .unlockedBy(getHasName(ModBlocks.POLISHED_PHOSPHORUS.get()), has(ModBlocks.POLISHED_PHOSPHORUS))
                .group("phosphorus")
                .save(output);
        stairBuilder(ModBlocks.PHOSPHORUS_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.PHOSPHORUS_BRICKS))
                .unlockedBy(getHasName(ModBlocks.PHOSPHORUS_BRICKS.get()), has(ModBlocks.PHOSPHORUS_BRICKS))
                .group("phosphorus")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PHOSPHORUS_BRICKS_SLAB.get(), ModBlocks.PHOSPHORUS_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PHOSPHORUS_BRICKS_WALL.get(), ModBlocks.PHOSPHORUS_BRICKS);

        // Dried Mudbricks group
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(Blocks.MUD_BRICKS),RecipeCategory.BUILDING_BLOCKS,CookingBookCategory.BLOCKS,ModBlocks.DRIED_MUD_BRICKS.get(),0.1f,200)
                .unlockedBy(getHasName(Blocks.MUD_BRICKS), has(Blocks.MUD_BRICKS))
                .group("dried_mud_bricks")
                .save(output);
        stairBuilder(ModBlocks.DRIED_MUD_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.DRIED_MUD_BRICKS))
                .unlockedBy(getHasName(ModBlocks.DRIED_MUD_BRICKS.get()), has(ModBlocks.DRIED_MUD_BRICKS))
                .group("dried_mud_bricks")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIED_MUD_BRICKS_SLAB.get(), ModBlocks.DRIED_MUD_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIED_MUD_BRICKS_WALL.get(), ModBlocks.DRIED_MUD_BRICKS);

        //Niter group
        stairBuilder(ModBlocks.NITER_STAIRS.get(), Ingredient.of(ModBlocks.NITER_BLOCK))
                .unlockedBy(getHasName(ModBlocks.NITER_BLOCK.get()), has(ModBlocks.NITER_BLOCK))
                .group("niter")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NITER_SLAB.get(), ModBlocks.NITER_BLOCK.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NITER_WALL.get(), ModBlocks.NITER_BLOCK);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_NITER.get())
                .pattern("N")
                .pattern("N")
                .define('N', ModBlocks.NITER_SLAB.get())
                .unlockedBy(getHasName(ModBlocks.NITER_SLAB.get()), has(ModBlocks.NITER_SLAB))
                .group("niter")
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NITER.get(), 4)
                .pattern("NN")
                .pattern("NN")
                .define('N', ModBlocks.NITER_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.NITER_BLOCK.get()), has(ModBlocks.NITER_BLOCK))
                .group("niter")
                .save(output);
        stairBuilder(ModBlocks.POLISHED_NITER_STAIRS.get(), Ingredient.of(ModBlocks.POLISHED_NITER))
                .unlockedBy(getHasName(ModBlocks.POLISHED_NITER.get()), has(ModBlocks.POLISHED_NITER))
                .group("niter")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NITER_SLAB.get(), ModBlocks.POLISHED_NITER.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NITER_WALL.get(), ModBlocks.POLISHED_NITER);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NITER_BRICKS.get(), 4)
                .pattern("PP")
                .pattern("PP")
                .define('P', ModBlocks.POLISHED_NITER.get())
                .unlockedBy(getHasName(ModBlocks.POLISHED_NITER.get()), has(ModBlocks.POLISHED_NITER))
                .group("niter")
                .save(output);
        stairBuilder(ModBlocks.NITER_BRICKS_STAIRS.get(), Ingredient.of(ModBlocks.NITER_BRICKS))
                .unlockedBy(getHasName(ModBlocks.NITER_BRICKS.get()), has(ModBlocks.NITER_BRICKS))
                .group("niter")
                .save(output);
        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NITER_BRICKS_SLAB.get(), ModBlocks.NITER_BRICKS.get());
        wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NITER_BRICKS_WALL.get(), ModBlocks.NITER_BRICKS);

        //Silver Group
        List<ItemLike> LEAD_SMELTABLES = List.of(ModItems.RAW_LEAD,ModBlocks.LEAD_ORE,ModBlocks.DEEPSLATE_LEAD_ORE);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LEAD_BLOCK.get())
                .pattern("LLL")
                .pattern("LLL")
                .pattern("LLL")
                .define('L', ModItems.LEAD_INGOT.get())
                .unlockedBy(getHasName(ModItems.LEAD_INGOT.get()), has(ModItems.LEAD_INGOT))
                .group("lead")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.LEAD_INGOT.get(), 9)
                .requires(ModBlocks.LEAD_BLOCK)
                .unlockedBy(getHasName(ModBlocks.LEAD_BLOCK.get()), has(ModBlocks.LEAD_BLOCK))
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.LEAD_NUGGET.get(), 9)
                .requires(ModItems.LEAD_INGOT)
                .unlockedBy(getHasName(ModItems.LEAD_INGOT.get()), has(ModItems.LEAD_INGOT))
                .save(output);
        shaped(RecipeCategory.MISC, ModItems.LEAD_INGOT.get())
                .pattern("LLL")
                .pattern("LLL")
                .pattern("LLL")
                .define('L', ModItems.LEAD_NUGGET.get())
                .unlockedBy(getHasName(ModItems.LEAD_NUGGET.get()), has(ModItems.LEAD_NUGGET))
                .group("lead")
                .save(output,"medievalalchemy:lead_ingot_from_nuggets");
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_LEAD_BLOCK.get())
                .pattern("LLL")
                .pattern("LLL")
                .pattern("LLL")
                .define('L', ModItems.RAW_LEAD.get())
                .unlockedBy(getHasName(ModItems.RAW_LEAD.get()), has(ModItems.RAW_LEAD))
                .group("lead")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.RAW_LEAD.get(), 9)
                .requires(ModBlocks.RAW_SILVER_BLOCK)
                .unlockedBy(getHasName(ModBlocks.RAW_LEAD_BLOCK.get()), has(ModBlocks.RAW_LEAD_BLOCK))
                .save(output);
        oreSmelting(LEAD_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.LEAD_INGOT.get(),0.25f,200,"lead");
        oreBlasting(LEAD_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.LEAD_INGOT.get(),0.25f,100,"lead");

        //Steem group
        List<ItemLike> STEEL_SMELTABLES = List.of(ModItems.STEEL_BLAST);
        List<ItemLike> WOOTZ_SMELTABLES = List.of(ModItems.WOOTZ_BLAST);
        shapeless(RecipeCategory.MISC, ModItems.STEEL_BLAST.get())
                .requires(Items.IRON_NUGGET, 8)
                .requires(ItemTags.COALS)
                .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                .group("steels")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.WOOTZ_BLAST.get())
                .requires(ModItems.STEEL_NUGGET.get(), 4)
                .requires(Items.IRON_NUGGET, 4)
                .requires(ItemTags.COALS)
                .unlockedBy(getHasName(ModItems.STEEL_NUGGET.get()), has(ModItems.STEEL_NUGGET.get()))
                .group("steels")
                .save(output);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_BLOCK.get())
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', ModItems.STEEL_INGOT.get())
                .unlockedBy(getHasName(ModItems.STEEL_INGOT.get()), has(ModItems.STEEL_INGOT))
                .group("steels")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.STEEL_INGOT.get(), 9)
                .requires(ModBlocks.STEEL_BLOCK)
                .unlockedBy(getHasName(ModBlocks.STEEL_BLOCK.get()), has(ModBlocks.STEEL_BLOCK))
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.STEEL_NUGGET.get(), 9)
                .requires(ModItems.STEEL_INGOT)
                .unlockedBy(getHasName(ModItems.STEEL_INGOT.get()), has(ModItems.STEEL_INGOT))
                .save(output);
        shaped(RecipeCategory.MISC, ModItems.STEEL_INGOT.get())
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', ModItems.STEEL_NUGGET.get())
                .unlockedBy(getHasName(ModItems.STEEL_NUGGET.get()), has(ModItems.STEEL_NUGGET))
                .group("steels")
                .save(output,"medievalalchemy:steel_ingot_from_nuggets");
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WOOTZ_BLOCK.get())
                .pattern("WWW")
                .pattern("WWW")
                .pattern("WWW")
                .define('W', ModItems.WOOTZ_INGOT.get())
                .unlockedBy(getHasName(ModItems.WOOTZ_INGOT.get()), has(ModItems.WOOTZ_INGOT))
                .group("steels")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.WOOTZ_INGOT.get(), 9)
                .requires(ModBlocks.LEAD_BLOCK)
                .unlockedBy(getHasName(ModBlocks.WOOTZ_BLOCK.get()), has(ModBlocks.WOOTZ_BLOCK))
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.WOOTZ_NUGGET.get(), 9)
                .requires(ModItems.WOOTZ_INGOT)
                .unlockedBy(getHasName(ModItems.WOOTZ_INGOT.get()), has(ModItems.WOOTZ_INGOT))
                .save(output);
        shaped(RecipeCategory.MISC, ModItems.WOOTZ_INGOT.get())
                .pattern("WWW")
                .pattern("WWW")
                .pattern("WWW")
                .define('W', ModItems.WOOTZ_NUGGET.get())
                .unlockedBy(getHasName(ModItems.WOOTZ_NUGGET.get()), has(ModItems.WOOTZ_NUGGET))
                .group("lead")
                .save(output,"medievalalchemy:wootz_ingot_from_nuggets");
        oreBlasting(STEEL_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.STEEL_INGOT.get(),0.25f,100,"steels");
        oreBlasting(WOOTZ_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.WOOTZ_INGOT.get(),0.25f,100,"steels");

        //Citrine group
        List<ItemLike> CITRINE_SMELTABLES = List.of(ModBlocks.CITRINE_ORE,ModBlocks.DEEPSLATE_CITRINE_ORE);
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_BLOCK.get())
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .define('C', ModItems.CITRINE.get())
                .unlockedBy(getHasName(ModItems.CITRINE.get()), has(ModItems.CITRINE))
                .group("citrine")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.CITRINE.get(), 9)
                .requires(ModBlocks.CITRINE_BLOCK)
                .unlockedBy(getHasName(ModBlocks.CITRINE_BLOCK.get()), has(ModBlocks.CITRINE_BLOCK))
                .save(output);
        oreSmelting(CITRINE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.CITRINE.get(),0.25f,200,"citrine");
        oreBlasting(CITRINE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.CITRINE.get(),0.25f,100,"citrine");

        //Amber group
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AMBER_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.AMBER.get())
                .unlockedBy(getHasName(ModItems.AMBER.get()), has(ModItems.AMBER))
                .group("amber")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.AMBER.get(), 9)
                .requires(ModBlocks.AMBER_BLOCK)
                .unlockedBy(getHasName(ModBlocks.AMBER_BLOCK.get()), has(ModBlocks.AMBER_BLOCK))
                .save(output);

        //Tea group
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.TEA_LEAVES.get()), RecipeCategory.MISC, ModItems.OXIDED_TEA_LEAVES.get(), 0.35f, 100)
                .unlockedBy(getHasName(ModItems.TEA_LEAVES.get()), has(ModItems.TEA_LEAVES.get()))
                .group("tea")
                .save(output);
        shapeless(RecipeCategory.MISC, ModItems.TEA_SEEDS.get())
                .requires(ModBlocks.WILD_TEA)
                .requires(ModItems.MORTAR_AND_PESTLE.get())
                .unlockedBy(getHasName(ModBlocks.WILD_TEA.get()), has(ModBlocks.WILD_TEA))
                .save(output);

        //Medicine
        shapeless(RecipeCategory.MISC, ModItems.SPRAIN_POULTICE.get())
                .requires(ModItems.MORTAR_AND_PESTLE.get())
                .requires(ModBlocks.COMFREY)
                .requires(ModBlocks.PLANTAIN)
                .requires(Items.CLAY_BALL)
                .unlockedBy(getHasName(ModItems.MORTAR_AND_PESTLE.get()), has(ModItems.MORTAR_AND_PESTLE))
                .save(output);

        //Food
        shapeless(RecipeCategory.FOOD, ModItems.MASHED_APPLE.get())
                .requires(ModItems.MORTAR_AND_PESTLE.get())
                .requires(Items.APPLE)
                .unlockedBy("has_apple", has(Items.APPLE))
                .save(output);
        shapeless(RecipeCategory.FOOD, ModItems.APPLE_SAUCE.get())
                .requires(Items.BOWL)
                .requires(ModItems.MASHED_APPLE.get())
                .requires(Items.SUGAR)
                .unlockedBy("has_mashed_apple", has(ModItems.MASHED_APPLE.get()))
                .save(output);

        //No group
        shaped(RecipeCategory.TOOLS, ModItems.MORTAR_AND_PESTLE.get())
                .pattern("S")
                .pattern("B")
                .define('S', Items.STICK)
                .define('B', Items.BOWL)
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(output);
        shapeless(RecipeCategory.MISC, Items.DYE.pick(DyeColor.CYAN), 2)
                .requires(ModItems.MORTAR_AND_PESTLE.get())
                .requires(ModBlocks.ETINTROF_TALL.get())
                .unlockedBy("has_etintrof_tall", has(ModBlocks.ETINTROF_TALL.get()))
                .save(output, "medievalalchemy:cyan_dye_from_etintrof_tall");
    }
}
