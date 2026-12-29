package com.frestfeld.medievalalchemy.creativemodtab;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public  static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MedievalFantasyAndAlchemy.MODID);
    // Creative tabs down there:
    public static  final Supplier<CreativeModeTab> MEDIEVAL_TOOLS_TAB = CREATIVE_MODE_TABS.register("medieval_tools_tab", ()-> CreativeModeTab.builder().icon(() -> new ItemStack((ModItems.MORTAR_AND_PESTLE.get())))
            .title(Component.translatable(("creativetab.medievalalchemy.medieval_tools")))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModItems.MORTAR_AND_PESTLE);
                output.accept(ModBlocks.KETTLE);
                output.accept(ModItems.EMERALD_SWORD);
                output.accept(ModItems.EMERALD_PICKAXE);
                output.accept(ModItems.EMERALD_AXE);
                output.accept(ModItems.EMERALD_SHOVEL);
                output.accept(ModItems.EMERALD_HOE);
                output.accept(ModItems.EMERALD_SPEAR);
                output.accept(ModItems.EMERALD_HELMET);
                output.accept(ModItems.EMERALD_CHESTPLATE);
                output.accept(ModItems.EMERALD_LEGGINGS);
                output.accept(ModItems.EMERALD_BOOTS);
                output.accept(ModItems.RUBY_SWORD);
                output.accept(ModItems.RUBY_PICKAXE);
                output.accept(ModItems.RUBY_AXE);
                output.accept(ModItems.RUBY_SHOVEL);
                output.accept(ModItems.RUBY_HOE);
                output.accept(ModItems.RUBY_SPEAR);
                output.accept(ModItems.RUBY_HELMET);
                output.accept(ModItems.RUBY_CHESTPLATE);
                output.accept(ModItems.RUBY_LEGGINGS);
                output.accept(ModItems.RUBY_BOOTS);
                output.accept(ModItems.BRONZE_SWORD);
                output.accept(ModItems.BRONZE_PICKAXE);
                output.accept(ModItems.BRONZE_AXE);
                output.accept(ModItems.BRONZE_SHOVEL);
                output.accept(ModItems.BRONZE_HOE);
                output.accept(ModItems.BRONZE_SPEAR);
                output.accept(ModItems.BRONZE_HELMET);
                output.accept(ModItems.BRONZE_CHESTPLATE);
                output.accept(ModItems.BRONZE_LEGGINGS);
                output.accept(ModItems.BRONZE_BOOTS);
            }).build());
    public static  final Supplier<CreativeModeTab> MEDIEVAL_INGREDIENTS_TAB = CREATIVE_MODE_TABS.register("medieval_ingredients_tab", ()-> CreativeModeTab.builder().icon(() -> new ItemStack((ModItems.ONYX.get())))
            .title(Component.translatable(("creativetab.medievalalchemy.medieval_ingredients")))
            .withTabsBefore(Identifier.fromNamespaceAndPath(MedievalFantasyAndAlchemy.MODID,"medieval_tools_tab"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModItems.RUBY);
                output.accept(ModItems.CITRINE);
                output.accept(ModItems.ONYX);
                output.accept(ModItems.OPAL);
                output.accept(ModItems.RAW_TIN);
                output.accept(ModItems.TIN_INGOT);
                output.accept(ModItems.TIN_NUGGET);
                output.accept(ModItems.RAW_SILVER);
                output.accept(ModItems.SILVER_INGOT);
                output.accept(ModItems.SILVER_NUGGET);
                output.accept(ModItems.RAW_LEAD);
                output.accept(ModItems.LEAD_INGOT);
                output.accept(ModItems.LEAD_NUGGET);
                output.accept(ModItems.BRONZE_BLAST);
                output.accept(ModItems.BRONZE_INGOT);
                output.accept(ModItems.BRONZE_NUGGET);
                output.accept(ModItems.STEEL_BLAST);
                output.accept(ModItems.STEEL_INGOT);
                output.accept(ModItems.STEEL_NUGGET);
                output.accept(ModItems.WOOTZ_BLAST);
                output.accept(ModItems.WOOTZ_INGOT);
                output.accept(ModItems.WOOTZ_NUGGET);
                output.accept(ModItems.AMBER);
                output.accept(ModItems.TEA_SEEDS);
                output.accept(ModItems.TEA_LEAVES);
                output.accept(ModItems.OXIDED_TEA_LEAVES);
                output.accept(ModBlocks.ETINTROF_TALL);
                output.accept(ModBlocks.COMFREY);
                output.accept(ModBlocks.PLANTAIN);
                output.accept(ModBlocks.WILD_TEA);
            }).build());
    public static  final Supplier<CreativeModeTab> MEDIEVAL_CONSUMABLES_TAB = CREATIVE_MODE_TABS.register("medieval_consumables_tab", ()-> CreativeModeTab.builder().icon(() -> new ItemStack((ModItems.SPRAIN_POULTICE.get())))
            .title(Component.translatable(("creativetab.medievalalchemy.medieval_consumables")))
            .withTabsBefore(Identifier.fromNamespaceAndPath(MedievalFantasyAndAlchemy.MODID,"medieval_ingredients_tab"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModItems.SPRAIN_POULTICE);
                output.accept(ModItems.MASHED_APPLE);
                output.accept(ModItems.APPLE_SAUCE);
            }).build());
    public static  final Supplier<CreativeModeTab> MEDIEVAL_BLOCKS_TAB = CREATIVE_MODE_TABS.register("medieval_blocks_tab", ()-> CreativeModeTab.builder().icon(() -> new ItemStack((ModBlocks.SMALL_LAPIS_LAZULI_BRICKS.get())))
            .title(Component.translatable(("creativetab.medievalalchemy.medieval_blocks")))
            .withTabsBefore(Identifier.fromNamespaceAndPath(MedievalFantasyAndAlchemy.MODID,"medieval_consumables_tab"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModBlocks.QUARTZ_ORE);
                output.accept(ModBlocks.DEEPSLATE_QUARTZ_ORE);
                output.accept(ModBlocks.RUBY_ORE);
                output.accept(ModBlocks.DEEPSLATE_RUBY_ORE);
                output.accept(ModBlocks.RUBY_BLOCK);
                output.accept(ModBlocks.CITRINE_ORE);
                output.accept(ModBlocks.DEEPSLATE_CITRINE_ORE);
                output.accept(ModBlocks.CITRINE_BLOCK);
                output.accept(ModBlocks.SMALL_GEODE);
                output.accept(ModBlocks.ONYX_BLOCK);
                output.accept(ModBlocks.OPAL_BLOCK);
                output.accept(ModBlocks.TIN_ORE);
                output.accept(ModBlocks.DEEPSLATE_TIN_ORE);
                output.accept(ModBlocks.RAW_TIN_BLOCK);
                output.accept(ModBlocks.TIN_BLOCK);
                output.accept(ModBlocks.SILVER_ORE);
                output.accept(ModBlocks.DEEPSLATE_SILVER_ORE);
                output.accept(ModBlocks.RAW_SILVER_BLOCK);
                output.accept(ModBlocks.SILVER_BLOCK);
                output.accept(ModBlocks.LEAD_ORE);
                output.accept(ModBlocks.DEEPSLATE_LEAD_ORE);
                output.accept(ModBlocks.RAW_LEAD_BLOCK);
                output.accept(ModBlocks.LEAD_BLOCK);
                output.accept(ModBlocks.BRONZE_BLOCK);
                output.accept(ModBlocks.STEEL_BLOCK);
                output.accept(ModBlocks.WOOTZ_BLOCK);
                output.accept(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS);
                output.accept(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_STAIRS);
                output.accept(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_SLAB);
                output.accept(ModBlocks.SMALL_LAPIS_LAZULI_BRICKS_WALL);
                output.accept(ModBlocks.LAPIS_LAZULI_BRICKS);
                output.accept(ModBlocks.LAPIS_LAZULI_BRICKS_STAIRS);
                output.accept(ModBlocks.LAPIS_LAZULI_BRICKS_SLAB);
                output.accept(ModBlocks.LAPIS_LAZULI_BRICKS_WALL);
                output.accept(ModBlocks.ANDESITE_BRICKS);
                output.accept(ModBlocks.ANDESITE_BRICKS_STAIRS);
                output.accept(ModBlocks.ANDESITE_BRICKS_SLAB);
                output.accept(ModBlocks.ANDESITE_BRICKS_WALL);
                output.accept(ModBlocks.DIORITE_BRICKS);
                output.accept(ModBlocks.DIORITE_BRICKS_STAIRS);
                output.accept(ModBlocks.DIORITE_BRICKS_SLAB);
                output.accept(ModBlocks.DIORITE_BRICKS_WALL);
                output.accept(ModBlocks.GRANITE_BRICKS);
                output.accept(ModBlocks.GRANITE_BRICKS_STAIRS);
                output.accept(ModBlocks.GRANITE_BRICKS_SLAB);
                output.accept(ModBlocks.GRANITE_BRICKS_WALL);
                output.accept(ModBlocks.POLISHED_DRIPSTONE);
                output.accept(ModBlocks.POLISHED_DRIPSTONE_STAIRS);
                output.accept(ModBlocks.POLISHED_DRIPSTONE_SLAB);
                output.accept(ModBlocks.POLISHED_DRIPSTONE_WALL);
                output.accept(ModBlocks.DRIPSTONE_BRICKS);
                output.accept(ModBlocks.DRIPSTONE_BRICKS_STAIRS);
                output.accept(ModBlocks.DRIPSTONE_BRICKS_SLAB);
                output.accept(ModBlocks.DRIPSTONE_BRICKS_WALL);
                output.accept(ModBlocks.POLISHED_CALCITE);
                output.accept(ModBlocks.POLISHED_CALCITE_STAIRS);
                output.accept(ModBlocks.POLISHED_CALCITE_SLAB);
                output.accept(ModBlocks.POLISHED_CALCITE_WALL);
                output.accept(ModBlocks.CALCITE_BRICKS);
                output.accept(ModBlocks.CALCITE_BRICKS_STAIRS);
                output.accept(ModBlocks.CALCITE_BRICKS_SLAB);
                output.accept(ModBlocks.CALCITE_BRICKS_WALL);
                output.accept(ModBlocks.PHOSPHORUS_BLOCK);
                output.accept(ModBlocks.PHOSPHORUS_STAIRS);
                output.accept(ModBlocks.PHOSPHORUS_SLAB);
                output.accept(ModBlocks.PHOSPHORUS_WALL);
                output.accept(ModBlocks.CHISELED_PHOSPHORUS);
                output.accept(ModBlocks.POLISHED_PHOSPHORUS);
                output.accept(ModBlocks.POLISHED_PHOSPHORUS_STAIRS);
                output.accept(ModBlocks.POLISHED_PHOSPHORUS_SLAB);
                output.accept(ModBlocks.POLISHED_PHOSPHORUS_WALL);
                output.accept(ModBlocks.PHOSPHORUS_BRICKS);
                output.accept(ModBlocks.PHOSPHORUS_BRICKS_STAIRS);
                output.accept(ModBlocks.PHOSPHORUS_BRICKS_SLAB);
                output.accept(ModBlocks.PHOSPHORUS_BRICKS_WALL);
                output.accept(ModBlocks.NITER_BLOCK);
                output.accept(ModBlocks.NITER_STAIRS);
                output.accept(ModBlocks.NITER_SLAB);
                output.accept(ModBlocks.NITER_WALL);
                output.accept(ModBlocks.CHISELED_NITER);
                output.accept(ModBlocks.POLISHED_NITER);
                output.accept(ModBlocks.POLISHED_NITER_STAIRS);
                output.accept(ModBlocks.POLISHED_NITER_SLAB);
                output.accept(ModBlocks.POLISHED_NITER_WALL);
                output.accept(ModBlocks.NITER_BRICKS);
                output.accept(ModBlocks.NITER_BRICKS_STAIRS);
                output.accept(ModBlocks.NITER_BRICKS_SLAB);
                output.accept(ModBlocks.NITER_BRICKS_WALL);
                output.accept(ModBlocks.DRIED_MUD_BRICKS);
                output.accept(ModBlocks.DRIED_MUD_BRICKS_STAIRS);
                output.accept(ModBlocks.DRIED_MUD_BRICKS_SLAB);
                output.accept(ModBlocks.DRIED_MUD_BRICKS_WALL);
                output.accept(ModBlocks.AMBER_BLOCK);
            }).build());
    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
