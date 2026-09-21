package com.frestfeld.medievalalchemy.item;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.food.ModFoods;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    // Register for NeoForge items management
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MedievalFantasyAndAlchemy.MODID);

    // Items are down there:
    public static final DeferredItem<Item> MORTAR_AND_PESTLE = ITEMS.registerSimpleItem("mortar_and_pestle",
            ()-> new Item.Properties()
                    .stacksTo(1)
                    .durability(99));
    public static final DeferredItem<Item> RAW_TIN = ITEMS.registerSimpleItem("raw_tin",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> TIN_INGOT = ITEMS.registerSimpleItem("tin_ingot",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.registerSimpleItem("tin_nugget",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> TEA_SEEDS = ITEMS.registerItem("tea_seeds",
            properties -> new net.minecraft.world.item.BlockItem((net.minecraft.world.level.block.Block) ModBlocks.TEA_CROP.get(), properties.stacksTo(64)));

    public static final DeferredItem<Item> TEA_LEAVES = ITEMS.registerSimpleItem("tea_leaves",
            ()-> new Item.Properties()
                    .stacksTo(64).food(ModFoods.TEA_LEAVES));
    public static final DeferredItem<Item> OXIDED_TEA_LEAVES = ITEMS.registerSimpleItem("oxided_tea_leaves",
            ()-> new Item.Properties()
                    .stacksTo(64).food(ModFoods.OXYDED_TEA_LEAVES));
    public static final DeferredItem<Item> BRONZE_BLAST = ITEMS.registerSimpleItem("bronze_blast",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> BRONZE_INGOT = ITEMS.registerSimpleItem("bronze_ingot",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> BRONZE_NUGGET = ITEMS.registerSimpleItem("bronze_nugget",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> RUBY = ITEMS.registerSimpleItem("ruby",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> CITRINE = ITEMS.registerSimpleItem("citrine",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> ONYX = ITEMS.registerSimpleItem("onyx",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> OPAL = ITEMS.registerSimpleItem("opal",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> RAW_SILVER = ITEMS.registerSimpleItem("raw_silver",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> SILVER_INGOT = ITEMS.registerSimpleItem("silver_ingot",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> SILVER_NUGGET = ITEMS.registerSimpleItem("silver_nugget",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> RAW_LEAD = ITEMS.registerSimpleItem("raw_lead",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> LEAD_INGOT = ITEMS.registerSimpleItem("lead_ingot",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> LEAD_NUGGET = ITEMS.registerSimpleItem("lead_nugget",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> STEEL_BLAST = ITEMS.registerSimpleItem("steel_blast",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.registerSimpleItem("steel_ingot",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> STEEL_NUGGET = ITEMS.registerSimpleItem("steel_nugget",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> WOOTZ_BLAST = ITEMS.registerSimpleItem("wootz_blast",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> WOOTZ_INGOT = ITEMS.registerSimpleItem("wootz_ingot",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> WOOTZ_NUGGET = ITEMS.registerSimpleItem("wootz_nugget",
            ()-> new Item.Properties()
                    .stacksTo(64));
    public static final DeferredItem<Item> AMBER = ITEMS.registerSimpleItem("amber",
            ()-> new Item.Properties()
                    .stacksTo(64));

    public static ResourceKey<Item> getRK(Item item){
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
    // load the items register on Mod Event Bus at start.
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}