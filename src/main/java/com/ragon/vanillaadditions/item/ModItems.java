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



    /* ======================================================= */
    /* RUBY ITEMS                                               */
    /* ======================================================= */

    // Ruby Shard
    public static final DeferredItem<Item> RUBY_SHARD =
            ITEMS.registerSimpleItem("ruby_shard");

    // Block Items
    public static final DeferredItem<BlockItem> RUBY_BLOCK =
            ITEMS.registerSimpleBlockItem("ruby_block", ModBlocks.RUBY_BLOCK);

    public static final DeferredItem<BlockItem> BUDDING_RUBY =
            ITEMS.registerSimpleBlockItem("budding_ruby", ModBlocks.BUDDING_RUBY);

    public static final DeferredItem<BlockItem> SMALL_RUBY_BUD =
            ITEMS.registerSimpleBlockItem("small_ruby_bud", ModBlocks.SMALL_RUBY_BUD);

    public static final DeferredItem<BlockItem> MEDIUM_RUBY_BUD =
            ITEMS.registerSimpleBlockItem("medium_ruby_bud", ModBlocks.MEDIUM_RUBY_BUD);

    public static final DeferredItem<BlockItem> LARGE_RUBY_BUD =
            ITEMS.registerSimpleBlockItem("large_ruby_bud", ModBlocks.LARGE_RUBY_BUD);

    public static final DeferredItem<BlockItem> RUBY_CLUSTER =
            ITEMS.registerSimpleBlockItem("ruby_cluster", ModBlocks.RUBY_CLUSTER);



    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
