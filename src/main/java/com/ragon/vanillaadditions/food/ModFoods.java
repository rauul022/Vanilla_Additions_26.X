package com.ragon.vanillaadditions.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;

public class ModFoods {
    public static final FoodProperties FRIED_EGG = new FoodProperties.Builder().nutrition(5).saturationModifier(0.6F).build();
    public static final FoodProperties TOMATO = new FoodProperties.Builder().nutrition(3).saturationModifier(0.6F).build();

    public static final Consumable FRIED_EGG_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(2.1f).build();
    public static final Consumable TOMATO_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(5.1f).build();
}
