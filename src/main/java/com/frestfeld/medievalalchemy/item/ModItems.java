package com.frestfeld.medievalalchemy.item;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.block.ModBlocks;
import com.frestfeld.medievalalchemy.food.ModFoods;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import javax.annotation.Nullable;


public class ModItems {
    // Register for NeoForge items management
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MedievalFantasyAndAlchemy.MODID);

    // Items are down there:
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
            properties -> new net.minecraft.world.item.BlockItem(
                    (net.minecraft.world.level.block.Block) ModBlocks.TEA_CROP.get(),
                    properties.stacksTo(64)
                            .compostable(ContextIntProviders.COMPOSTABLE_LOW)
            ));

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
    //consummables
    public static final DeferredItem<Item> TEA_LEAVES = ITEMS.registerSimpleItem("tea_leaves",
            () -> new Item.Properties()
                    .stacksTo(64)
                    .food(ModFoods.TEA_LEAVES)
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW));

    public static final DeferredItem<Item> OXIDED_TEA_LEAVES = ITEMS.registerSimpleItem("oxided_tea_leaves",
            () -> new Item.Properties()
                    .stacksTo(64)
                    .food(ModFoods.OXYDED_TEA_LEAVES)
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final DeferredItem<EffectItem> SPRAIN_POULTICE = ITEMS.registerItem("sprain_poultice",
            props -> new EffectItem(props,
                    new EffectItem.Effect(MobEffects.REGENERATION, 20, 0)),
            () -> new Item.Properties()
                    .stacksTo(64));
    //Foods
    public static final DeferredItem<Item> MASHED_APPLE = ITEMS.registerSimpleItem("mashed_apple",
            props -> props.food(new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationModifier(0.425f)
                    .build())
    );
    public static final DeferredItem<Item> APPLE_SAUCE = ITEMS.registerSimpleItem("apple_sauce",
            props -> props
                    .stacksTo(64)
                    .food(new FoodProperties.Builder()
                            .nutrition(8)
                            .saturationModifier(0.3f)
                            .build())
                    .usingConvertsTo(Items.BOWL)
    );

    //Alchemy tools
    public static final DeferredItem<Item> MORTAR_AND_PESTLE = ITEMS.register("mortar_and_pestle",
            registryName -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, registryName))
                    .stacksTo(1)
                    .durability(99)) {
                @Override
                public @Nullable ItemStackTemplate getCraftingRemainder(ItemInstance itemInstance) {
                    if (itemInstance instanceof ItemStack stack) {
                        ItemStack copy = stack.copy();
                        copy.setDamageValue(copy.getDamageValue() + 1);
                        if (copy.getDamageValue() >= copy.getMaxDamage()) {
                            return null;
                        }
                        return ItemStackTemplate.fromNonEmptyStack(copy);
                    }
                    return super.getCraftingRemainder(itemInstance);
                }
            });

    public static final DeferredItem<Item> EMERALD_SWORD = ITEMS.registerItem("emerald_sword",
            properties -> new Item(properties.sword(ModToolTiers.EMERALD, 3, -2.4f)));
    public static final DeferredItem<Item> EMERALD_PICKAXE = ITEMS.registerItem("emerald_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolTiers.EMERALD, 1, -2.8f)));
    public static final DeferredItem<Item> EMERALD_SHOVEL = ITEMS.registerItem("emerald_shovel",
            properties -> new Item(properties.shovel(ModToolTiers.EMERALD, 1.5f, -3.0f)));
    public static final DeferredItem<Item> EMERALD_AXE = ITEMS.registerItem("emerald_axe",
            properties -> new Item(properties.axe(ModToolTiers.EMERALD, 5, -3.0f)));
    public static final DeferredItem<Item> EMERALD_HOE = ITEMS.registerItem("emerald_hoe",
            properties -> new Item(properties.hoe(ModToolTiers.EMERALD, 0, -3.0f)));
    public static final DeferredItem<Item> EMERALD_SPEAR = ITEMS.registerItem("emerald_spear",
            properties -> new Item(properties.spear(ModToolTiers.EMERALD, 0.95f, 0.7f, 0.7f,  3.5f, 13f, 8.5f, 5.1f, 13.37f, 4.67f)));
    public static final DeferredItem<Item> EMERALD_HELMET = ITEMS.registerItem("emerald_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.EMERALD_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final DeferredItem<Item> EMERALD_CHESTPLATE = ITEMS.registerItem("emerald_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.EMERALD_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> EMERALD_LEGGINGS = ITEMS.registerItem("emerald_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.EMERALD_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> EMERALD_BOOTS = ITEMS.registerItem("emerald_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.EMERALD_ARMOR_MATERIAL, ArmorType.BOOTS)));
    public static final DeferredItem<Item> RUBY_SWORD = ITEMS.registerItem("ruby_sword",
            properties -> new Item(properties.sword(ModToolTiers.RUBY, 3, -2.4f)));
    public static final DeferredItem<Item> RUBY_PICKAXE = ITEMS.registerItem("ruby_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolTiers.RUBY, 1, -2.8f)));
    public static final DeferredItem<Item> RUBY_SHOVEL = ITEMS.registerItem("ruby_shovel",
            properties -> new Item(properties.shovel(ModToolTiers.RUBY, 1.5f, -3.0f)));
    public static final DeferredItem<Item> RUBY_AXE = ITEMS.registerItem("ruby_axe",
            properties -> new Item(properties.axe(ModToolTiers.RUBY, 7, -3.2f)));
    public static final DeferredItem<Item> RUBY_HOE = ITEMS.registerItem("ruby_hoe",
            properties -> new Item(properties.hoe(ModToolTiers.RUBY, -1.0f, -2.0f)));
    public static final DeferredItem<Item> RUBY_SPEAR = ITEMS.registerItem("ruby_spear",
            properties -> new Item(properties.spear(ModToolTiers.RUBY, 0.95f, 0.7f, 0.7f,  3.5f, 13f, 8.5f, 5.1f, 13.37f, 4.67f)));
    public static final DeferredItem<Item> RUBY_HELMET = ITEMS.registerItem("ruby_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final DeferredItem<Item> RUBY_CHESTPLATE = ITEMS.registerItem("ruby_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> RUBY_LEGGINGS = ITEMS.registerItem("ruby_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> RUBY_BOOTS = ITEMS.registerItem("ruby_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.RUBY_ARMOR_MATERIAL, ArmorType.BOOTS)));
    public static final DeferredItem<Item> BRONZE_SWORD = ITEMS.registerItem("bronze_sword",
            properties -> new Item(properties.sword(ModToolTiers.EMERALD, 2, -2.4f)));
    public static final DeferredItem<Item> BRONZE_PICKAXE = ITEMS.registerItem("bronze_pickaxe",
            properties -> new Item(properties.pickaxe(ModToolTiers.EMERALD, 0, -2.8f)));
    public static final DeferredItem<Item> BRONZE_SHOVEL = ITEMS.registerItem("bronze_shovel",
            properties -> new Item(properties.shovel(ModToolTiers.EMERALD, 0.5f, -3.0f)));
    public static final DeferredItem<Item> BRONZE_AXE = ITEMS.registerItem("bronze_axe",
            properties -> new Item(properties.axe(ModToolTiers.EMERALD, 5, -3.1f)));
    public static final DeferredItem<Item> BRONZE_HOE = ITEMS.registerItem("bronze_hoe",
            properties -> new Item(properties.hoe(ModToolTiers.EMERALD, -3f, -1.0f)));
    public static final DeferredItem<Item> BRONZE_SPEAR = ITEMS.registerItem("bronze_spear",
            properties -> new Item(properties.spear(ModToolTiers.EMERALD, 0.95f, 0.7f, 0.7f,  3.5f, 13f, 8.5f, 5.1f, 13.37f, 4.67f)));
    public static final DeferredItem<Item> BRONZE_HELMET = ITEMS.registerItem("bronze_helmet",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.BRONZE_ARMOR_MATERIAL, ArmorType.HELMET)));
    public static final DeferredItem<Item> BRONZE_CHESTPLATE = ITEMS.registerItem("bronze_chestplate",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.BRONZE_ARMOR_MATERIAL, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> BRONZE_LEGGINGS = ITEMS.registerItem("bronze_leggings",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.BRONZE_ARMOR_MATERIAL, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> BRONZE_BOOTS = ITEMS.registerItem("bronze_boots",
            properties -> new Item(properties.humanoidArmor(ModArmorMaterials.BRONZE_ARMOR_MATERIAL, ArmorType.BOOTS)));

    public static ResourceKey<Item> getRK(Item item){
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
    public class ModItemEvents {

        public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
            // Seulement en sneak, et seulement pour nos items à effet
            if (!event.getEntity().isShiftKeyDown()) return;

            ItemStack stack = event.getItemStack();
            if (!(stack.getItem() instanceof EffectItem item)) return;
            if (!(event.getTarget() instanceof LivingEntity target)) return;

            InteractionResult result = item.applyOnTarget(stack, event.getEntity(), target);

            // Annule l'interaction vanilla de l'entité
            event.setCancellationResult(result);
            event.setCanceled(true);
        }
    }
    // load the items register on Mod Event Bus at start.
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}