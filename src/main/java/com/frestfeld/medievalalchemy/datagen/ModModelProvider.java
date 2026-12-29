package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.block.crop.TeaCropBlock;
import java.util.Map;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

public class ModModelProvider extends ModelProvider{
    public ModModelProvider(PackOutput output) {
        super(output, MedievalFantasyAndAlchemy.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        //Items:
        itemModels.generateFlatItem(ModItems.MORTAR_AND_PESTLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_TIN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIN_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TIN_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.TEA_LEAVES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.OXIDED_TEA_LEAVES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_BLAST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CITRINE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ONYX.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.OPAL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_SILVER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SILVER_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SILVER_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_LEAD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LEAD_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LEAD_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.STEEL_BLAST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.STEEL_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.STEEL_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WOOTZ_BLAST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WOOTZ_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WOOTZ_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.AMBER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SPRAIN_POULTICE.get(), ModelTemplates.FLAT_ITEM);
        //Tools
        itemModels.generateFlatItem(ModItems.EMERALD_SWORD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.EMERALD_PICKAXE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.EMERALD_AXE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.EMERALD_SHOVEL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.EMERALD_HOE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateSpear(ModItems.EMERALD_SPEAR.get());
        itemModels.generateTrimmableItem(ModItems.EMERALD_HELMET.get(), ItemModelGenerators.TRIM_PREFIX_HELMET, false, Map.of());
        itemModels.generateTrimmableItem(ModItems.EMERALD_CHESTPLATE.get(), ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        itemModels.generateTrimmableItem(ModItems.EMERALD_LEGGINGS.get(), ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, Map.of());
        itemModels.generateTrimmableItem(ModItems.EMERALD_BOOTS.get(), ItemModelGenerators.TRIM_PREFIX_BOOTS, false, Map.of());
        itemModels.generateFlatItem(ModItems.RUBY_SWORD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY_PICKAXE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY_AXE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY_SHOVEL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY_HOE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateSpear(ModItems.RUBY_SPEAR.get());
        itemModels.generateTrimmableItem(ModItems.RUBY_HELMET.get(), ItemModelGenerators.TRIM_PREFIX_HELMET, false, Map.of());
        itemModels.generateTrimmableItem(ModItems.RUBY_CHESTPLATE.get(), ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, Map.of());
        itemModels.generateTrimmableItem(ModItems.RUBY_LEGGINGS.get(), ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, Map.of());
        itemModels.generateTrimmableItem(ModItems.RUBY_BOOTS.get(), ItemModelGenerators.TRIM_PREFIX_BOOTS, false, Map.of());
        itemModels.generateFlatItem(ModItems.BRONZE_SWORD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_PICKAXE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_AXE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_SHOVEL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_HOE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateSpear(ModItems.BRONZE_SPEAR.get());
        itemModels.generateFlatItem(ModItems.BRONZE_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BRONZE_BOOTS.get(), ModelTemplates.FLAT_ITEM);
        //Blocks:
        blockModels.createTrivialCube(ModBlocks.TIN_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.RAW_TIN_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.TIN_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_TIN_ORE.get());
        blockModels.createTrivialCube(ModBlocks.BRONZE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.RUBY_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_RUBY_ORE.get());
        blockModels.createTrivialCube(ModBlocks.RUBY_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.CITRINE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_CITRINE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.CITRINE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.SMALL_GEODE.get());
        blockModels.createTrivialCube(ModBlocks.OPAL_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.ONYX_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.SILVER_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_SILVER_ORE.get());
        blockModels.createTrivialCube(ModBlocks.RAW_SILVER_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.SILVER_BLOCK.get());
        blockModels.family(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get())
                .stairs(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_STAIRS.get())
                .slab(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_SLAB.get())
                .wall(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_WALL.get());
        blockModels.family(ModBlocks.LAPIS_LAZULI_BRICKS.get())
                .stairs(ModBlocks.LAPIS_LAZULI_BRICKS_STAIRS.get())
                .slab(ModBlocks.LAPIS_LAZULI_BRICKS_SLAB.get())
                .wall(ModBlocks.LAPIS_LAZULI_BRICKS_WALL.get());
        blockModels.createTrivialCube(ModBlocks.QUARTZ_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_QUARTZ_ORE.get());
        blockModels.family(ModBlocks.ANDESITE_BRICKS.get())
                .stairs(ModBlocks.ANDESITE_BRICKS_STAIRS.get())
                .slab(ModBlocks.ANDESITE_BRICKS_SLAB.get())
                .wall(ModBlocks.ANDESITE_BRICKS_WALL.get());
        blockModels.family(ModBlocks.DIORITE_BRICKS.get())
                .stairs(ModBlocks.DIORITE_BRICKS_STAIRS.get())
                .slab(ModBlocks.DIORITE_BRICKS_SLAB.get())
                .wall(ModBlocks.DIORITE_BRICKS_WALL.get());
        blockModels.family(ModBlocks.GRANITE_BRICKS.get())
                .stairs(ModBlocks.GRANITE_BRICKS_STAIRS.get())
                .slab(ModBlocks.GRANITE_BRICKS_SLAB.get())
                .wall(ModBlocks.GRANITE_BRICKS_WALL.get());
        blockModels.family(ModBlocks.POLISHED_DRIPSTONE.get())
                .stairs(ModBlocks.POLISHED_DRIPSTONE_STAIRS.get())
                .slab(ModBlocks.POLISHED_DRIPSTONE_SLAB.get())
                .wall(ModBlocks.POLISHED_DRIPSTONE_WALL.get());
        blockModels.family(ModBlocks.DRIPSTONE_BRICKS.get())
                .stairs(ModBlocks.DRIPSTONE_BRICKS_STAIRS.get())
                .slab(ModBlocks.DRIPSTONE_BRICKS_SLAB.get())
                .wall(ModBlocks.DRIPSTONE_BRICKS_WALL.get());
        blockModels.family(ModBlocks.POLISHED_CALCITE.get())
                .stairs(ModBlocks.POLISHED_CALCITE_STAIRS.get())
                .slab(ModBlocks.POLISHED_CALCITE_SLAB.get())
                .wall(ModBlocks.POLISHED_CALCITE_WALL.get());
        blockModels.family(ModBlocks.CALCITE_BRICKS.get())
                .stairs(ModBlocks.CALCITE_BRICKS_STAIRS.get())
                .slab(ModBlocks.CALCITE_BRICKS_SLAB.get())
                .wall(ModBlocks.CALCITE_BRICKS_WALL.get());
        blockModels.family(ModBlocks.PHOSPHORUS_BLOCK.get())
                .stairs(ModBlocks.PHOSPHORUS_STAIRS.get())
                .slab(ModBlocks.PHOSPHORUS_SLAB.get())
                .wall(ModBlocks.PHOSPHORUS_WALL.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_PHOSPHORUS.get());
        blockModels.family(ModBlocks.POLISHED_PHOSPHORUS.get())
                .stairs(ModBlocks.POLISHED_PHOSPHORUS_STAIRS.get())
                .slab(ModBlocks.POLISHED_PHOSPHORUS_SLAB.get())
                .wall(ModBlocks.POLISHED_PHOSPHORUS_WALL.get());
        blockModels.family(ModBlocks.PHOSPHORUS_BRICKS.get())
                .stairs(ModBlocks.PHOSPHORUS_BRICKS_STAIRS.get())
                .slab(ModBlocks.PHOSPHORUS_BRICKS_SLAB.get())
                .wall(ModBlocks.PHOSPHORUS_BRICKS_WALL.get());
        blockModels.family(ModBlocks.NITER_BLOCK.get())
                .stairs(ModBlocks.NITER_STAIRS.get())
                .slab(ModBlocks.NITER_SLAB.get())
                .wall(ModBlocks.NITER_WALL.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_NITER.get());
        blockModels.family(ModBlocks.POLISHED_NITER.get())
                .stairs(ModBlocks.POLISHED_NITER_STAIRS.get())
                .slab(ModBlocks.POLISHED_NITER_SLAB.get())
                .wall(ModBlocks.POLISHED_NITER_WALL.get());
        blockModels.family(ModBlocks.NITER_BRICKS.get())
                .stairs(ModBlocks.NITER_BRICKS_STAIRS.get())
                .slab(ModBlocks.NITER_BRICKS_SLAB.get())
                .wall(ModBlocks.NITER_BRICKS_WALL.get());
        blockModels.family(ModBlocks.DRIED_MUD_BRICKS.get())
                .stairs(ModBlocks.DRIED_MUD_BRICKS_STAIRS.get())
                .slab(ModBlocks.DRIED_MUD_BRICKS_SLAB.get())
                .wall(ModBlocks.DRIED_MUD_BRICKS_WALL.get());
        blockModels.createTrivialCube(ModBlocks.LEAD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_LEAD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.RAW_LEAD_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.LEAD_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.STEEL_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.WOOTZ_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.AMBER_BLOCK.get());

        //3D blocks
        Identifier kettleModel = ModelLocationUtils.getModelLocation(ModBlocks.KETTLE.get());
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.KETTLE.get(), BlockModelGenerators.plainVariant(kettleModel))
                        .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING)
        );
        itemModels.itemModelOutput.accept(
                ModBlocks.KETTLE.asItem(),
                ItemModelUtils.plainModel(kettleModel)
        );

        //Crops:
        blockModels.createCropBlock(ModBlocks.TEA_CROP.get(), TeaCropBlock.AGE, 0,1,2,3,4,5,6,7);

        //Foods
        itemModels.generateFlatItem(ModItems.MASHED_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.APPLE_SAUCE.get(), ModelTemplates.FLAT_ITEM);

        //Plants
        blockModels.createDoublePlant(ModBlocks.ETINTROF_TALL.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(ModBlocks.ETINTROF_TALL.asItem(), ModelTemplates.FLAT_ITEM);
        blockModels.createPlantWithDefaultItem(ModBlocks.COMFREY.get(), ModBlocks.POTTED_COMFREY.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(ModBlocks.PLANTAIN.get(), ModBlocks.POTTED_PLANTAIN.get(),
                BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createCrossBlock(ModBlocks.WILD_TEA.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(ModBlocks.WILD_TEA.asItem(), ModelTemplates.FLAT_ITEM);

    }
}

