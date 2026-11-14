package com.ragon.vanillaadditions.item;

import com.ragon.vanillaadditions.VanillaAdditions;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(VanillaAdditions.MOD_ID);

    public static final DeferredItem<Item> FRIED_EGG = ITEMS.registerSimpleItem("fried_egg");
    public static final DeferredItem<Item> TOMATO = ITEMS.registerSimpleItem("tomato");


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
