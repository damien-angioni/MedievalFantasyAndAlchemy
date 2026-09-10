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

        //add('oreblock', createOreDrop('oreblock', 'oreitem'));

        add(ModBlocks.TIN_ORE.get(), createMultipleOreDrops(ModBlocks.TIN_ORE.get(), ModItems.RAW_TIN.get(),2,5));
        add(ModBlocks.DEEPSLATE_TIN_ORE.get(), createMultipleOreDrops(ModBlocks.DEEPSLATE_TIN_ORE.get(), ModItems.RAW_TIN.get(),2,5));
        this.add(ModBlocks.TEA_CROP.get(),
                LootTable.lootTable()
                        // POOL 1 : Les feuilles de thé (Uniquement si mûre + soumis à la Fortune)
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_LEAVES.get())
                                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TEA_CROP.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TeaCropBlock.AGE, 7)))
                                        // Configuration de base : entre 1 et 3 feuilles
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                        // Bonus de Fortune appliqué ici ! (Augmente les feuilles de thé)
                                        .apply(ApplyBonusCount.addOreBonusCount(this.registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE)))
                                )
                        )
                        // POOL 2 : La graine de base (Donnée dans TOUS les cas, même si pas mûre, pour pouvoir la replanter)
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_SEEDS.get()))
                        )
                        // POOL 3 : Les graines supplémentaires (Entre 0 et 2 bonus UNIQUEMENT si la plante est mûre, sans Fortune)
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_SEEDS.get())
                                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.TEA_CROP.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TeaCropBlock.AGE, 7)))
                                        // Ajoute entre 0 et 2 graines de manière uniforme (0, 1 ou 2)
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
