package com.ragon.vanillaadditions.recipe;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Shapeless special recipe: one mug + one coffee powder + one actual water bottle. */
public final class CoffeeRecipe extends CustomRecipe {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, VanillaAdditions.MOD_ID);
    // Use a single stateless recipe instance: stream unit expects the same instance.
    private static final CoffeeRecipe INSTANCE = new CoffeeRecipe();
    public static final DeferredHolder<RecipeSerializer<?>,RecipeSerializer<CoffeeRecipe>> SERIALIZER = SERIALIZERS.register("coffee_mug", () -> new RecipeSerializer<>(MapCodec.unit(INSTANCE), StreamCodec.unit(INSTANCE)));
    public static void register(IEventBus bus) { SERIALIZERS.register(bus); }
    private static boolean water(ItemStack s) {
        if (!s.is(Items.POTION)) return false;
        PotionContents c=s.get(DataComponents.POTION_CONTENTS);
        return c!=null && c.is(Potions.WATER) && c.customEffects().isEmpty();
    }
    @Override public boolean matches(CraftingInput input, Level level) {
        int mug=0,powder=0,water=0;
        for (int i=0;i<input.size();i++) {
            ItemStack s=input.getItem(i);
            if (s.isEmpty()) continue;
            if (s.is(ModItems.MUG.get())) mug++;
            else if (s.is(ModItems.COFFEE_POWDER.get())) powder++;
            else if (water(s)) water++;
            else return false;
        }
        return mug==1 && powder==1 && water==1;
    }
    @Override public ItemStack assemble(CraftingInput input) { return new ItemStack(ModItems.COFFEE_MUG.get()); }
    @Override public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> result=NonNullList.withSize(input.size(),ItemStack.EMPTY);
        for (int i=0;i<input.size();i++) if (water(input.getItem(i))) result.set(i,new ItemStack(Items.GLASS_BOTTLE));
        return result;
    }
    @Override public RecipeSerializer<CoffeeRecipe> getSerializer() { return SERIALIZER.get(); }
}
