package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {

        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "MedievalAlchemmy Recipes";
        }
    }
    @Override
    protected void buildRecipes() {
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
        oreSmelting(RUBY_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.RUBY.get(),0.25f,200,"ruby");
        oreBlasting(RUBY_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.RUBY.get(),0.25f,100,"ruby");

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

        //Tea group
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(ModItems.TEA_LEAVES.get()), RecipeCategory.MISC, ModItems.OXIDED_TEA_LEAVES.get(), 0.35f, 100)
                .unlockedBy(getHasName(ModItems.TEA_LEAVES.get()), has(ModItems.TEA_LEAVES.get()))
                .group("tea")
                .save(output);

        //No group
        shaped(RecipeCategory.TOOLS, ModItems.MORTAR_AND_PESTLE.get())
                .pattern("S")
                .pattern("B")
                .define('S', Items.STICK)
                .define('B', Items.BOWL)
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(output);
    }
}
