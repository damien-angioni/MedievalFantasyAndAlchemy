package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.block.crop.TeaCropBlock;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.List;
import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    public ModBlockLootTableProvider(LootTableSubProvider.Context context) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
    }

    @Override
    protected void generate() {
        List.of(
                ModBlocks.TIN_BLOCK, ModBlocks.RAW_TIN_BLOCK, ModBlocks.BRONZE_BLOCK, ModBlocks.RUBY_BLOCK,
                ModBlocks.RAW_SILVER_BLOCK, ModBlocks.SILVER_BLOCK, ModBlocks.SMALL_LAPIS_LAZULI_BRICKS,
                ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_STAIRS, ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_WALL,
                ModBlocks.LAPIS_LAZULI_BRICKS, ModBlocks.LAPIS_LAZULI_BRICKS_STAIRS, ModBlocks.LAPIS_LAZULI_BRICKS_WALL,
                ModBlocks.ANDESITE_BRICKS, ModBlocks.ANDESITE_BRICKS_STAIRS, ModBlocks.ANDESITE_BRICKS_WALL,
                ModBlocks.DIORITE_BRICKS, ModBlocks.DIORITE_BRICKS_STAIRS, ModBlocks.DIORITE_BRICKS_WALL,
                ModBlocks.GRANITE_BRICKS, ModBlocks.GRANITE_BRICKS_STAIRS, ModBlocks.GRANITE_BRICKS_WALL,
                ModBlocks.POLISHED_DRIPSTONE, ModBlocks.POLISHED_DRIPSTONE_STAIRS, ModBlocks.POLISHED_DRIPSTONE_WALL,
                ModBlocks.DRIPSTONE_BRICKS, ModBlocks.DRIPSTONE_BRICKS_STAIRS, ModBlocks.DRIPSTONE_BRICKS_WALL,
                ModBlocks.POLISHED_CALCITE, ModBlocks.POLISHED_CALCITE_STAIRS, ModBlocks.POLISHED_CALCITE_WALL,
                ModBlocks.CALCITE_BRICKS, ModBlocks.CALCITE_BRICKS_STAIRS, ModBlocks.CALCITE_BRICKS_WALL,
                ModBlocks.PHOSPHORUS_BLOCK, ModBlocks.PHOSPHORUS_STAIRS, ModBlocks.PHOSPHORUS_WALL,
                ModBlocks.CHISELED_PHOSPHORUS, ModBlocks.POLISHED_PHOSPHORUS, ModBlocks.POLISHED_PHOSPHORUS_STAIRS,
                ModBlocks.POLISHED_PHOSPHORUS_WALL, ModBlocks.PHOSPHORUS_BRICKS, ModBlocks.PHOSPHORUS_BRICKS_STAIRS,
                ModBlocks.PHOSPHORUS_BRICKS_WALL, ModBlocks.NITER_BLOCK, ModBlocks.NITER_STAIRS, ModBlocks.NITER_WALL,
                ModBlocks.CHISELED_NITER, ModBlocks.POLISHED_NITER, ModBlocks.POLISHED_NITER_STAIRS,
                ModBlocks.POLISHED_NITER_WALL, ModBlocks.NITER_BRICKS, ModBlocks.NITER_BRICKS_STAIRS,
                ModBlocks.NITER_BRICKS_WALL,ModBlocks.DRIED_MUD_BRICKS, ModBlocks.DRIED_MUD_BRICKS_STAIRS,
                ModBlocks.DRIED_MUD_BRICKS_WALL, ModBlocks.RAW_LEAD_BLOCK, ModBlocks.LEAD_BLOCK, ModBlocks.STEEL_BLOCK,
                ModBlocks.WOOTZ_BLOCK, ModBlocks.CITRINE_BLOCK, ModBlocks.OPAL_BLOCK, ModBlocks.ONYX_BLOCK,
                ModBlocks.AMBER_BLOCK, ModBlocks.KETTLE, ModBlocks.COMFREY,ModBlocks.PLANTAIN,
                ModBlocks.WILD_TEA
        ).forEach(block -> dropSelf(block.get()));

        // Slabs
        List.of(
                ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_SLAB, ModBlocks.LAPIS_LAZULI_BRICKS_SLAB,
                ModBlocks.ANDESITE_BRICKS_SLAB, ModBlocks.DIORITE_BRICKS_SLAB, ModBlocks.GRANITE_BRICKS_SLAB,
                ModBlocks.POLISHED_DRIPSTONE_SLAB, ModBlocks.DRIPSTONE_BRICKS_SLAB, ModBlocks.POLISHED_CALCITE_SLAB,
                ModBlocks.CALCITE_BRICKS_SLAB, ModBlocks.PHOSPHORUS_SLAB, ModBlocks.POLISHED_PHOSPHORUS_SLAB,
                ModBlocks.PHOSPHORUS_BRICKS_SLAB, ModBlocks.NITER_SLAB, ModBlocks.POLISHED_NITER_SLAB,
                ModBlocks.NITER_BRICKS_SLAB,ModBlocks.DRIED_MUD_BRICKS_SLAB
        ).forEach(slab -> add(slab.get(), this::createSlabItemTable));

        // Ores
        add(ModBlocks.TIN_ORE.get(), createMultipleOreDrops(ModBlocks.TIN_ORE.get(), ModItems.RAW_TIN.get(), 2, 5));
        add(ModBlocks.DEEPSLATE_TIN_ORE.get(), createMultipleOreDrops(ModBlocks.DEEPSLATE_TIN_ORE.get(), ModItems.RAW_TIN.get(), 2, 5));
        add(ModBlocks.RUBY_ORE.get(), block -> createOreDrop(block, ModItems.RUBY.get()));
        add(ModBlocks.DEEPSLATE_RUBY_ORE.get(), block -> createOreDrop(block, ModItems.RUBY.get()));
        add(ModBlocks.SILVER_ORE.get(), block -> createOreDrop(block, ModItems.RAW_SILVER.get()));
        add(ModBlocks.DEEPSLATE_SILVER_ORE.get(), block -> createOreDrop(block, ModItems.RAW_SILVER.get()));
        add(ModBlocks.QUARTZ_ORE.get(), createMultipleOreDrops(ModBlocks.QUARTZ_ORE.get(), Items.QUARTZ, 1, 4));
        add(ModBlocks.DEEPSLATE_QUARTZ_ORE.get(), createMultipleOreDrops(ModBlocks.DEEPSLATE_QUARTZ_ORE.get(), Items.QUARTZ, 1, 4));
        add(ModBlocks.LEAD_ORE.get(), block -> createOreDrop(block, ModItems.RAW_LEAD.get()));
        add(ModBlocks.DEEPSLATE_LEAD_ORE.get(), block -> createOreDrop(block, ModItems.RAW_LEAD.get()));
        add(ModBlocks.CITRINE_ORE.get(), block -> createOreDrop(block, ModItems.CITRINE.get()));
        add(ModBlocks.DEEPSLATE_CITRINE_ORE.get(), block -> createOreDrop(block, ModItems.CITRINE.get()));

        List<Item> allGems = List.of(
                Items.AMETHYST_SHARD, Items.LAPIS_LAZULI, Items.DIAMOND, Items.EMERALD, Items.QUARTZ,
                ModItems.RUBY.get(), ModItems.CITRINE.get(), ModItems.OPAL.get(), ModItems.ONYX.get()
        );
        var fortune = this.enchantments.getOrThrow(Enchantments.FORTUNE);


        // Pool1: drop self Silk Touch
        LootPool.Builder silkPool = LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .when(this.hasSilkTouch())
                .add(LootItem.lootTableItem(ModBlocks.SMALL_GEODE.get()));

        // Pool2: gems without Silk Touch
        LootPool.Builder gemPool = LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .when(this.doesNotHaveSilkTouch());

        for (Item gem : allGems) {
            gemPool.add(LootItem.lootTableItem(gem).apply(ApplyBonusCount.addOreBonusCount(fortune)));
        }

        this.add(ModBlocks.SMALL_GEODE.get(), LootTable.lootTable().withPool(silkPool).withPool(gemPool));

        // Crops
        var teaMatureCondition = MatchBlock.blockMatches(
                this.blocks,
                ModBlocks.TEA_CROP.get(),
                StatePropertiesPredicate.Builder.properties().hasProperty(TeaCropBlock.AGE, 7)
        );

        this.add(ModBlocks.TEA_CROP.get(),
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_LEAVES.get())
                                        .when(teaMatureCondition)
                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
                                        .apply(ApplyBonusCount.addOreBonusCount(fortune))))
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_SEEDS.get())))
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(ModItems.TEA_SEEDS.get())
                                        .when(teaMatureCondition)
                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))))
        );
        // Plants
        add(ModBlocks.ETINTROF_TALL.get(), block -> createSinglePropConditionTable(
                block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));
        // Potted
        add(ModBlocks.POTTED_COMFREY.get(), createPotFlowerItemTable(ModBlocks.COMFREY.get()));
        add(ModBlocks.POTTED_PLANTAIN.get(), createPotFlowerItemTable(ModBlocks.PLANTAIN.get()));
    }

    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, int minDrops, int maxDrops) {
        return this.createSilkTouchDispatchTable(
                block,
                (LootPoolEntryContainer.Builder<?>) this.applyExplosionDecay(
                        block,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(minDrops, maxDrops)))
                                .apply(ApplyBonusCount.addOreBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))
                )
        );
    }


    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
