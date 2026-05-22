package com.example.examplemod;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    // Will contain all the future items.
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MedievalFantasyAndAlchemy.MODID);

    // Items down there:

    // Call canal for items.
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}