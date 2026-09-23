package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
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

        tag(ItemTags.SWORDS).add(ItemIds.EMERALD);
        tag(ItemTags.PICKAXES).add(ItemIds.EMERALD);
        tag(ItemTags.SHOVELS).add(ItemIds.EMERALD);
        tag(ItemTags.AXES).add(ItemIds.EMERALD);
        tag(ItemTags.HOES).add(ItemIds.EMERALD);
        tag(ItemTags.SPEARS).add(ItemIds.EMERALD);

    }
}