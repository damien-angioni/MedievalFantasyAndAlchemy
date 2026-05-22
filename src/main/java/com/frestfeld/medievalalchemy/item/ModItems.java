package com.frestfeld.medievalalchemy.item;

import com.frestfeld.medievalalchemy.MedievalFantasyAndAlchemy;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    // Will contain all the future items.
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MedievalFantasyAndAlchemy.MODID);

    // Items down there:
    public static final DeferredItem<Item> MORTAR_AND_PESTLE = ITEMS.registerSimpleItem("mortar_and_pestle",
            ()-> new Item.Properties()
                    .stacksTo(1)
                    .durability(99));
    // Call canal for items.
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}