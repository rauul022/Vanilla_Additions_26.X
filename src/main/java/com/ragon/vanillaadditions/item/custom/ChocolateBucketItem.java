package com.ragon.vanillaadditions.item.custom;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumables;
public final class ChocolateBucketItem extends Item {
    public ChocolateBucketItem(Properties p){super(p.food(new FoodProperties.Builder().nutrition(6).saturationModifier(.6f).alwaysEdible().build(),Consumables.defaultDrink().consumeSeconds(1.6f).build()).usingConvertsTo(Items.BUCKET));}
}
