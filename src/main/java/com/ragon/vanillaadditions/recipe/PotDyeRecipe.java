package com.ragon.vanillaadditions.recipe;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.*;
public final class PotDyeRecipe extends CustomRecipe {
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS=DeferredRegister.create(Registries.RECIPE_SERIALIZER,VanillaAdditions.MOD_ID);
    private static final PotDyeRecipe INSTANCE=new PotDyeRecipe();
    public static final DeferredHolder<RecipeSerializer<?>,RecipeSerializer<PotDyeRecipe>> POT_DYE=SERIALIZERS.register("pot_dye",()->new RecipeSerializer<>(MapCodec.unit(INSTANCE),StreamCodec.unit(INSTANCE)));
    public static void register(IEventBus b){SERIALIZERS.register(b);}
    public static boolean flower(Item i){return i==Items.FLOWER_POT||ModBlocks.FLOWER_POTS.values().stream().anyMatch(b->b.get().asItem()==i);}
    public static boolean decorated(Item i){return i==Items.DECORATED_POT||ModBlocks.DECORATED_POTS.values().stream().anyMatch(b->b.get().asItem()==i);}
        @Override public boolean matches(CraftingInput in,Level level){return !assemble(in).isEmpty();}
        @Override public ItemStack assemble(CraftingInput in){
            ItemStack pot=ItemStack.EMPTY;DyeColor color=null;
            for(int i=0;i<in.size();i++){ItemStack s=in.getItem(i);if(s.isEmpty())continue;
                if (s.has(DataComponents.DYE)) {
                    if (color != null) {
                        return ItemStack.EMPTY;
                    }

                    color = s.get(DataComponents.DYE);
                }
                else if(flower(s.getItem())||decorated(s.getItem())){if(!pot.isEmpty())return ItemStack.EMPTY;pot=s;}
                else return ItemStack.EMPTY;
            }
            if(color==null||pot.isEmpty())return ItemStack.EMPTY;
            Item result=(flower(pot.getItem())?ModBlocks.FLOWER_POTS.get(color):ModBlocks.DECORATED_POTS.get(color)).get().asItem();
            return result==pot.getItem()?ItemStack.EMPTY:pot.transmuteCopy(result,1);
        }
        @Override public RecipeSerializer<PotDyeRecipe> getSerializer(){return POT_DYE.get();}
}
