package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.item.ModItems;
import com.frestfeld.medievalalchemy.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MedievalFantasyAndAlchemy.MODID);
    }



    @Override
    protected void addTags(HolderLookup.Provider registries) {

        tag(ModTags.Items.EMERALD_REPAIRABLE)
                .add(ItemIds.EMERALD);
        tag(ItemTags.SWORDS).add(ModItems.getRK(ModItems.EMERALD_SWORD.get()));
        tag(ItemTags.PICKAXES).add(ModItems.getRK(ModItems.EMERALD_PICKAXE.get()));
        tag(ItemTags.SHOVELS).add(ModItems.getRK(ModItems.EMERALD_SHOVEL.get()));
        tag(ItemTags.AXES).add(ModItems.getRK(ModItems.EMERALD_AXE.get()));
        tag(ItemTags.HOES).add(ModItems.getRK(ModItems.EMERALD_HOE.get()));
        tag(ItemTags.SPEARS).add(ModItems.getRK(ModItems.EMERALD_SPEAR.get()));
        tag(ItemTags.HEAD_ARMOR).add(ModItems.getRK(ModItems.EMERALD_HELMET.get()));
        tag(ItemTags.CHEST_ARMOR).add(ModItems.getRK(ModItems.EMERALD_CHESTPLATE.get()));
        tag(ItemTags.LEG_ARMOR).add(ModItems.getRK(ModItems.EMERALD_LEGGINGS.get()));
        tag(ItemTags.FOOT_ARMOR).add(ModItems.getRK(ModItems.EMERALD_BOOTS.get()));

        tag(ModTags.Items.RUBY_REPAIRABLE)
                .add(ModItems.getRK(ModItems.RUBY.get()));
        tag(ItemTags.SWORDS).add(ModItems.getRK(ModItems.RUBY_SWORD.get()));
        tag(ItemTags.PICKAXES).add(ModItems.getRK(ModItems.RUBY_PICKAXE.get()));
        tag(ItemTags.SHOVELS).add(ModItems.getRK(ModItems.RUBY_SHOVEL.get()));
        tag(ItemTags.AXES).add(ModItems.getRK(ModItems.RUBY_AXE.get()));
        tag(ItemTags.HOES).add(ModItems.getRK(ModItems.RUBY_HOE.get()));
        tag(ItemTags.SPEARS).add(ModItems.getRK(ModItems.RUBY_SPEAR.get()));
        tag(ItemTags.HEAD_ARMOR).add(ModItems.getRK(ModItems.RUBY_HELMET.get()));
        tag(ItemTags.CHEST_ARMOR).add(ModItems.getRK(ModItems.RUBY_CHESTPLATE.get()));
        tag(ItemTags.LEG_ARMOR).add(ModItems.getRK(ModItems.RUBY_LEGGINGS.get()));
        tag(ItemTags.FOOT_ARMOR).add(ModItems.getRK(ModItems.RUBY_BOOTS.get()));
        tag(ModTags.Items.RUBY_REPAIRABLE)

                .add(ModItems.getRK(ModItems.BRONZE_INGOT.get()));
        tag(ItemTags.SWORDS).add(ModItems.getRK(ModItems.BRONZE_SWORD.get()));
        tag(ItemTags.PICKAXES).add(ModItems.getRK(ModItems.BRONZE_PICKAXE.get()));
        tag(ItemTags.SHOVELS).add(ModItems.getRK(ModItems.BRONZE_SHOVEL.get()));
        tag(ItemTags.AXES).add(ModItems.getRK(ModItems.BRONZE_AXE.get()));
        tag(ItemTags.HOES).add(ModItems.getRK(ModItems.BRONZE_HOE.get()));
        tag(ItemTags.SPEARS).add(ModItems.getRK(ModItems.BRONZE_SPEAR.get()));
        tag(ItemTags.HEAD_ARMOR).add(ModItems.getRK(ModItems.BRONZE_HELMET.get()));
        tag(ItemTags.CHEST_ARMOR).add(ModItems.getRK(ModItems.BRONZE_CHESTPLATE.get()));
        tag(ItemTags.LEG_ARMOR).add(ModItems.getRK(ModItems.BRONZE_LEGGINGS.get()));
        tag(ItemTags.FOOT_ARMOR).add(ModItems.getRK(ModItems.BRONZE_BOOTS.get()));
        tag(ItemTags.TRIMMABLE_ARMOR)
                .remove(ModItems.getRK(ModItems.BRONZE_HELMET.get()))
                .remove(ModItems.getRK(ModItems.BRONZE_CHESTPLATE.get()))
                .remove(ModItems.getRK(ModItems.BRONZE_LEGGINGS.get()))
                .remove(ModItems.getRK(ModItems.BRONZE_BOOTS.get()));
        tag(ItemTags.COALS)
                .add(ItemIds.COAL)
                .add(ItemIds.CHARCOAL);

    }
}