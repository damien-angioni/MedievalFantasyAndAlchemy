package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.block.crop.TeaCropBlock;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.TIN_BLOCK.get());
        dropSelf(ModBlocks.RAW_TIN_BLOCK.get());
        dropSelf(ModBlocks.BRONZE_BLOCK.get());
        dropSelf(ModBlocks.RUBY_BLOCK.get());
        dropSelf(ModBlocks.RAW_SILVER_BLOCK.get());
        dropSelf(ModBlocks.SILVER_BLOCK.get());
        dropSelf(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get());
        dropSelf(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_STAIRS.get());
        dropSelf(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_WALL.get());
        dropSelf(ModBlocks.LAPIS_LAZULI_BRICKS.get());
        dropSelf(ModBlocks.LAPIS_LAZULI_BRICKS_STAIRS.get());
        dropSelf(ModBlocks.LAPIS_LAZULI_BRICKS_WALL.get());

        add(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_SLAB.get(), this::createSlabItemTable);
        add(ModBlocks.LAPIS_LAZULI_BRICKS_SLAB.get(), this::createSlabItemTable);
        //add('oreblock', createOreDrop('oreblock', 'oreitem'));

        add(ModBlocks.TIN_ORE.get(), createMultipleOreDrops(ModBlocks.TIN_ORE.get(), ModItems.RAW_TIN.get(),2,5));
        add(ModBlocks.DEEPSLATE_TIN_ORE.get(), createMultipleOreDrops(ModBlocks.DEEPSLATE_TIN_ORE.get(), ModItems.RAW_TIN.get(),2,5));
        add(ModBlocks.RUBY_ORE.get(), block -> createOreDrop(block, ModItems.RUBY.get()));
        add(ModBlocks.DEEPSLATE_RUBY_ORE.get(), block -> createOreDrop(block, ModItems.RUBY.get()));
        add(ModBlocks.SILVER_ORE.get(), block -> createOreDrop(block, ModItems.RAW_SILVER.get()));
        add(ModBlocks.DEEPSLATE_SILVER_ORE.get(), block -> createOreDrop(block, ModItems.RAW_SILVER.get()));
        add(ModBlocks.QUARTZ_ORE.get(), createMultipleOreDrops(ModBlocks.QUARTZ_ORE.get(), Items.QUARTZ,1,4));
        add(ModBlocks.DEEPSLATE_QUARTZ_ORE.get(), createMultipleOreDrops(ModBlocks.DEEPSLATE_QUARTZ_ORE.get(), Items.QUARTZ,1,4));


        this.add(ModBlocks.TEA_CROP.get(),
                LootTable.lootTable()
                        // POOL 1: First Pool: Tea leaves
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_LEAVES.get())
                                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TEA_CROP.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TeaCropBlock.AGE, 7)))
                                        // Base Configuration: 1 - 3 leaves
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                        // Applying Fortune bonus on leaves drop
                                        .apply(ApplyBonusCount.addOreBonusCount(this.registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE)))
                                )
                        )
                        // POOL 2: The seed from breaking it
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_SEEDS.get()))
                        )
                        // POOL 3: Additional seed from breaking fully grown plant.
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_SEEDS.get())
                                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TEA_CROP.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TeaCropBlock.AGE, 7)))
                                        // Applying in a range of 0 to two seeds to the one from breaking.
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(0.0F, 2.0F)))
                                )
                        )
        );
    }


    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(
                block,
                (LootPoolEntryContainer.Builder<?>)this.applyExplosionDecay(
                        block,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                                .apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                )
        );
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
