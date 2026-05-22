package com.frestfeld.medievalalchemy.datagen;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import com.frestfeld.medievalalchemy.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
public class ModModelProvider extends ModelProvider{
    public ModModelProvider(PackOutput output) {
        super(output, MedievalFantasyAndAlchemy.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.MORTAR_AND_PESTLE.get(), ModelTemplates.FLAT_ITEM);
    }
}

