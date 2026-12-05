package com.ragon.vanillaadditions.creativemodetab;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, VanillaAdditions.MOD_ID);

    private static final List<DyeColor> COLOR_ORDER = List.of(
            DyeColor.WHITE,
            DyeColor.LIGHT_GRAY,
            DyeColor.GRAY,
            DyeColor.BLACK,
            DyeColor.BROWN,
            DyeColor.RED,
            DyeColor.ORANGE,
            DyeColor.YELLOW,
            DyeColor.LIME,
            DyeColor.GREEN,
            DyeColor.CYAN,
            DyeColor.LIGHT_BLUE,
            DyeColor.BLUE,
            DyeColor.PURPLE,
            DyeColor.MAGENTA,
            DyeColor.PINK
    );

    public static final Supplier<CreativeModeTab> VANILLA_ADDITIONS_TAB =
            CREATIVE_MODE_TABS.register("vanilla_additions_tab",
                    () -> CreativeModeTab.builder()
                            .icon(() -> new ItemStack(ModItems.FRIED_EGG.get()))
                            .title(Component.translatable("creativetab.vanillaadditions.vanilla_additions_items"))
                            .displayItems((itemDisplayParameters, output) -> {

                                /* ======================================================= */
                                /* ======================================================= */
                                /* ITEMS */
                                /* ======================================================= */
                                /* ======================================================= */
                                /* OTHER */
                                output.accept(ModItems.FRIED_EGG);
                                output.accept(ModItems.TOMATO);
                                output.accept(ModBlocks.PIZZA);
                                output.accept(ModItems.BLUE_BERRIES.get());
                                output.accept(ModItems.FOUL_BERRIES.get());


                                /* LEAD */
                                output.accept(ModItems.RAW_LEAD);
                                output.accept(ModItems.LEAD_INGOT);

                                /* GEODES */
                                /* RUBY */
                                output.accept(ModItems.RUBY_SHARD.get());
                                /* MORION */
                                output.accept(ModItems.MORION_SHARD.get());
                                /* SAPPHIRE */
                                output.accept(ModItems.SAPPHIRE_SHARD.get());


                                /* ======================================================= */
                                /* NORMAL FRUITS */
                                /* ======================================================= */

                                output.accept(ModItems.PEAR.get());
                                output.accept(ModItems.ORANGE.get());


                                /* ======================================================= */
                                /* GOLDEN FRUITS */
                                /* ======================================================= */

                                output.accept(ModItems.GOLDEN_PEAR.get());
                                output.accept(ModItems.GOLDEN_ORANGE.get());


                                /* ======================================================= */
                                /* ROTTEN FRUITS */
                                /* ======================================================= */

                                output.accept(ModItems.ROTTEN_APPLE.get());
                                output.accept(ModItems.ROTTEN_PEAR.get());
                                output.accept(ModItems.ROTTEN_ORANGE.get());








                                /* ======================================================= */
                                /* ======================================================= */
                                /* BLOCKS */
                                /* ======================================================= */
                                /* ======================================================= */
                                /* LEAD */
                                output.accept(ModBlocks.LEAD_ORE);
                                output.accept(ModBlocks.DEEPSLATE_LEAD_ORE);
                                output.accept(ModBlocks.RAW_LEAD_BLOCK);


                                /* OTHER */
                                output.accept(ModBlocks.PEDESTAL);
                                output.accept(ModBlocks.ALLOY_FURNACE);




                                /* GEODES */
                                /* RUBY */
                                output.accept(ModItems.RUBY_BLOCK.get());
                                output.accept(ModItems.BUDDING_RUBY.get());
                                output.accept(ModItems.SMALL_RUBY_BUD.get());
                                output.accept(ModItems.MEDIUM_RUBY_BUD.get());
                                output.accept(ModItems.LARGE_RUBY_BUD.get());
                                output.accept(ModItems.RUBY_CLUSTER.get());
                                /* MORION */
                                output.accept(ModItems.MORION_BLOCK.get());
                                output.accept(ModItems.BUDDING_MORION.get());
                                output.accept(ModItems.SMALL_MORION_BUD.get());
                                output.accept(ModItems.MEDIUM_MORION_BUD.get());
                                output.accept(ModItems.LARGE_MORION_BUD.get());
                                output.accept(ModItems.MORION_CLUSTER.get());
                                /* SAPPHIRE */
                                output.accept(ModItems.SAPPHIRE_BLOCK.get());
                                output.accept(ModItems.BUDDING_SAPPHIRE.get());
                                output.accept(ModItems.SMALL_SAPPHIRE_BUD.get());
                                output.accept(ModItems.MEDIUM_SAPPHIRE_BUD.get());
                                output.accept(ModItems.LARGE_SAPPHIRE_BUD.get());
                                output.accept(ModItems.SAPPHIRE_CLUSTER.get());




                                /* ======================================================= */
                                /* FRUIT LEAVES */
                                /* ======================================================= */

                                output.accept(ModBlocks.APPLE_LEAVES.get());
                                output.accept(ModBlocks.PEAR_LEAVES.get());
                                output.accept(ModBlocks.ORANGE_LEAVES.get());





                                /* ======================================================= */
                                /* METAL FRAMED GLASS */
                                /* ======================================================= */
                                // Normal metal framed glass
                                output.accept(ModBlocks.METAL_FRAMED_GLASS.get());
                                // Tinted metal framed glass
                                output.accept(ModBlocks.TINTED_METAL_FRAMED_GLASS.get());
                                // Coloured metal framed glass
                                for (DyeColor color : COLOR_ORDER) {
                                    output.accept(ModBlocks.COLOURED_METAL_FRAMED_GLASS.get(color).get());
                                }
                                // Normal metal framed glass pane
                                output.accept(ModBlocks.METAL_FRAMED_GLASS_PANE.get());
                                // Coloured metal framed glass panes
                                for (DyeColor color : COLOR_ORDER) {
                                    output.accept(ModBlocks.COLOURED_METAL_FRAMED_GLASS_PANES.get(color).get());
                                }



                                /* ======================================================= */
                                /* TERRACOTTA & TERRACOTTA BRICKS */
                                /* ======================================================= */
                                /* VANILLA TERRACOTTA - STAIRS AND SLABS */
                                output.accept(ModBlocks.TERRACOTTA_STAIRS);
                                output.accept(ModBlocks.TERRACOTTA_SLAB);
                                for (DyeColor color : COLOR_ORDER) {
                                    output.accept(ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color));
                                    output.accept(ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color));
                                }
                                /* TERRACOTTA BRICKS - BLOCKS, STAIRS AND SLABS */
                                output.accept(ModBlocks.TERRACOTTA_BRICKS);
                                output.accept(ModBlocks.TERRACOTTA_BRICK_STAIRS);
                                output.accept(ModBlocks.TERRACOTTA_BRICK_SLAB);
                                for (DyeColor color : COLOR_ORDER) {
                                    // Full block
                                    output.accept(ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color));
                                    // Stairs
                                    output.accept(ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color));
                                    // Slab
                                    output.accept(ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color));
                                }




                            }).build());

// PARA HACER UNA PARA LOS BLOQUES:
//    public static final Supplier<CreativeModeTab> AZURITE_BLOCKS_TAB = CREATIVE_MODE_TABS.register("azurite_blocks_tab",
//            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.AZURITE_BLOCK.get()))
//                    .title(Component.translatable("creativetab.tutorialmod.azurite_blocks"))
//                    .displayItems((itemDisplayParameters, output) -> {
//                        output.accept(ModBlocks.AZURITE_BLOCK);
//                        output.accept(ModBlocks.RAW_AZURITE_BLOCK);
//
//                        output.accept(ModBlocks.AZURITE_ORE);
//                        output.accept(ModBlocks.AZURITE_DEEPSLATE_ORE);
//                        output.accept(ModBlocks.AZURITE_NETHER_ORE);
//                        output.accept(ModBlocks.AZURITE_END_ORE);
//
//
//                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
