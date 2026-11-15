package com.ragon.vanillaadditions.item;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.food.ModFoods;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(VanillaAdditions.MOD_ID);

    //public static final DeferredItem<Item> FRIED_EGG = ITEMS.registerSimpleItem("fried_egg");
    //public static final DeferredItem<Item> TOMATO = ITEMS.registerSimpleItem("tomato");

    public static final DeferredItem<Item> FRIED_EGG = ITEMS.registerItem("fried_egg",
            properties -> new Item(properties.food(ModFoods.FRIED_EGG, ModFoods.FRIED_EGG_CONSUMABLE)));
    public static final DeferredItem<Item> TOMATO = ITEMS.registerItem("tomato",
            properties -> new Item(properties.food(ModFoods.TOMATO, ModFoods.TOMATO_CONSUMABLE)));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
