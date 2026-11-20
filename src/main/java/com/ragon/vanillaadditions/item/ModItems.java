package com.ragon.vanillaadditions.item;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.food.ModFoods;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(VanillaAdditions.MOD_ID);

    /* ITEMS */
    public static final DeferredItem<Item> FRIED_EGG = ITEMS.registerItem("fried_egg",
            properties -> new Item(properties.food(ModFoods.FRIED_EGG, ModFoods.FRIED_EGG_CONSUMABLE)));
    public static final DeferredItem<Item> TOMATO = ITEMS.registerItem("tomato",
            properties -> new Item(properties.food(ModFoods.TOMATO, ModFoods.TOMATO_CONSUMABLE)));

    public static final DeferredItem<Item> RAW_LEAD = ITEMS.registerSimpleItem("raw_lead");
    public static final DeferredItem<Item> LEAD_INGOT = ITEMS.registerSimpleItem("lead_ingot");



    public static final DeferredItem<BlockItem> PIZZA =
            ITEMS.registerSimpleBlockItem(
                    "pizza",
                    ModBlocks.PIZZA
            );

    // ========================================
    // ALLOY FURNACE ITEM
    // ========================================
    public static final DeferredItem<BlockItem> ALLOY_FURNACE =
            ITEMS.registerSimpleBlockItem(
                    "alloy_furnace",
                    ModBlocks.ALLOY_FURNACE
            );




    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
