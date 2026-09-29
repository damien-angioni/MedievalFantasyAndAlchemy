package com.frestfeld.medievalalchemy.item;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.tags.ModTags;
import com.google.common.collect.Maps;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.Map;


public class ModArmorMaterials {
    private static final ResourceKey<? extends Registry<EquipmentAsset>> ROOT_ID = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static final ResourceKey<EquipmentAsset> EMERALD_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(MedievalFantasyAndAlchemy.MODID,"emerald"));
    public static final ArmorMaterial EMERALD_ARMOR_MATERIAL = new ArmorMaterial(2031,
            makeDefense(3, 6, 8, 3, 11), 25, SoundEvents.ARMOR_EQUIP_DIAMOND,
            2f, 0.0f, ModTags.Items.EMERALD_REPAIRABLE, EMERALD_KEY);

    public static final ResourceKey<EquipmentAsset> RUBY_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(MedievalFantasyAndAlchemy.MODID,"ruby"));
    public static final ArmorMaterial RUBY_ARMOR_MATERIAL = new ArmorMaterial(4063,
            makeDefense(1, 4, 4, 2, 11), 18, SoundEvents.ARMOR_EQUIP_DIAMOND,
            1f, 0.0f, ModTags.Items.RUBY_REPAIRABLE, RUBY_KEY);


    public static final ResourceKey<EquipmentAsset> BRONZE_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(MedievalFantasyAndAlchemy.MODID,"bronze"));
    public static final ArmorMaterial BRONZE_ARMOR_MATERIAL = new ArmorMaterial(450,
            makeDefense(2, 5, 6, 2, 11), 10, SoundEvents.ARMOR_EQUIP_IRON,
            0.0f, 0.0f, ModTags.Items.BRONZE_REPAIRABLE, BRONZE_KEY);

    private static Map<ArmorType, Integer> makeDefense(int boots, int legs, int chest, int helm, int body) {
        return Maps.newEnumMap(Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body));
    }
}
