package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider){
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ModItems.TEA_SEEDS.getId(),new Compostable(0.3f), false)
                .add(ModItems.TEA_LEAVES.getId(),new Compostable(0.3f), false)
                .add(ModItems.OXIDED_TEA_LEAVES.getId(),new Compostable(0.3f), false);
    }
}
