package com.ragon.vanillaadditions.creativemodetab;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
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

    /* ======================================================= */
    /* CHALK BLOCK SET HELPER                                  */
    /* ======================================================= */

    private static void addChalkSet(
            CreativeModeTab.Output output,
            ModBlocks.ChalkBlockSet set
    ) {

        output.accept(set.block().get());
        output.accept(set.stairs().get());
        output.accept(set.slab().get());
        output.accept(set.wall().get());
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> VANILLA_ADDITIONS_TAB =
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
                                /* TALL FLOWERS                                            */
                                /* ======================================================= */
                                output.accept(ModBlocks.DAHLIA.get());
                                output.accept(ModBlocks.BLACK_DAHLIA.get());




                                /* ======================================================= */
                                /* VANILLA LOG WALLS                                       */
                                /* ======================================================= */
                                ModBlocks.LOG_WALLS.values().forEach(wall ->
                                        output.accept(wall.get())
                                );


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





                            }).build());










    /* ======================================================= */
    /* FARMING CREATIVE TAB                                    */
    /* ======================================================= */

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FARMING_TAB =
            CREATIVE_MODE_TABS.register("farming_tab",
                    () -> CreativeModeTab.builder()
                            .withTabsBefore(VANILLA_ADDITIONS_TAB.getId())
                            .icon(() -> new ItemStack(
                                    ModItems.CABBAGE.get()
                            ))

                            .title(Component.translatable(
                                    "creativetab.vanillaadditions.farming"
                            ))

                            .displayItems((itemDisplayParameters, output) -> {

                                /* =========================================== */
                                /* CABBAGE                                     */
                                /* =========================================== */

                                output.accept(ModItems.CABBAGE.get());
                                output.accept(ModItems.CABBAGE_SEEDS.get());

                                /* =========================================== */
                                /* RICE                                        */
                                /* =========================================== */

                                output.accept(ModItems.RICE.get());
                                output.accept(ModItems.RICE_PANICLE.get());

                                /* =========================================== */
                                /* CORN                                        */
                                /* =========================================== */

                                output.accept(ModItems.CORN.get());
                                output.accept(ModItems.CORN_SEEDS.get());
                                output.accept(ModItems.POPPED_CORN.get());

                                /* =========================================== */
                                /* ONION                                       */
                                /* =========================================== */

                                output.accept(ModItems.ONION.get());

                                /* =========================================== */
                                /* TOMATO                                      */
                                /* =========================================== */

                                output.accept(ModItems.TOMATO.get());
                                output.accept(ModItems.TOMATO_SEEDS.get());
                                output.accept(ModItems.ROTTEN_TOMATO.get());

                                /* =========================================== */
                                /* CROP CRATES                                 */
                                /* =========================================== */

                                output.accept(ModBlocks.POTATO_CRATE.get());
                                output.accept(ModBlocks.CARROT_CRATE.get());
                                output.accept(ModBlocks.BEETROOT_CRATE.get());

                                output.accept(ModBlocks.CABBAGE_CRATE.get());
                                output.accept(ModBlocks.ONION_CRATE.get());
                                output.accept(ModBlocks.TOMATO_CRATE.get());
                                output.accept(ModBlocks.CORN_CRATE.get());

                                output.accept(ModBlocks.RICE_BAG.get());

                                /* =========================================== */
                                /* FRUIT BLOCKS                                */
                                /* =========================================== */

                                output.accept(ModBlocks.APPLE_BLOCK.get());
                                output.accept(ModBlocks.GOLDEN_APPLE_BLOCK.get());
                                output.accept(ModBlocks.ORANGE_BLOCK.get());
                                output.accept(ModBlocks.PEAR_BLOCK.get());

                                /* =========================================== */
                                /* WILD CROPS                                  */
                                /* =========================================== */

                                output.accept(ModBlocks.WILD_CARROTS.get());
                                output.accept(ModBlocks.WILD_POTATOES.get());
                                output.accept(ModBlocks.WILD_BEETROOTS.get());

                                output.accept(ModBlocks.WILD_CABBAGES.get());
                                output.accept(ModBlocks.WILD_ONIONS.get());
                                output.accept(ModBlocks.WILD_CORN.get());
                                output.accept(ModBlocks.WILD_TOMATOES.get());

                                output.accept(ModItems.WILD_RICE.get());

                            })

                            .build()
            );







    /* ======================================================= */
    /* TERRACOTTA CREATIVE TAB                                  */
    /* ======================================================= */

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TERRACOTTA_TAB =
            CREATIVE_MODE_TABS.register(
                    "terracotta_tab",
                    () -> CreativeModeTab.builder()

                            .withTabsBefore(FARMING_TAB.getId())

                            .icon(() -> new ItemStack(
                                    ModBlocks.TERRACOTTA_BRICKS.get()))

                            .title(Component.translatable(
                                    "creativetab.vanillaadditions.terracotta"))

                            .displayItems((parameters, output) -> {

                                /* ============================== */
                                /* UNCOLOURED TERRACOTTA          */
                                /* ============================== */

                                output.accept(Blocks.TERRACOTTA);

                                output.accept(
                                        ModBlocks.TERRACOTTA_STAIRS.get());

                                output.accept(
                                        ModBlocks.TERRACOTTA_SLAB.get());

                                output.accept(
                                        ModBlocks.TERRACOTTA_WALL.get());

                                output.accept(
                                        ModBlocks.TERRACOTTA_BRICKS.get());

                                output.accept(
                                        ModBlocks.TERRACOTTA_BRICK_STAIRS.get());

                                output.accept(
                                        ModBlocks.TERRACOTTA_BRICK_SLAB.get());

                                output.accept(
                                        ModBlocks.TERRACOTTA_BRICK_WALL.get());

                                output.accept(
                                        ModBlocks.TERRACOTTA_SHINGLES.get());


                                /* ============================== */
                                /* COLOURED TERRACOTTA            */
                                /* ============================== */

                                for (DyeColor color : COLOR_ORDER) {

                                    // Vanilla terracotta
                                    output.accept(
                                            ModBlocks.getVanillaTerracotta(color));

                                    output.accept(
                                            ModBlocks.VANILLA_TERRACOTTA_STAIRS
                                                    .get(color).get());

                                    output.accept(
                                            ModBlocks.VANILLA_TERRACOTTA_SLABS
                                                    .get(color).get());

                                    output.accept(
                                            ModBlocks.VANILLA_TERRACOTTA_WALLS
                                                    .get(color).get());


                                    // Terracotta bricks
                                    output.accept(
                                            ModBlocks.COLOURED_TERRACOTTA_BRICKS
                                                    .get(color).get());

                                    output.accept(
                                            ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS
                                                    .get(color).get());

                                    output.accept(
                                            ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS
                                                    .get(color).get());

                                    output.accept(
                                            ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS
                                                    .get(color).get());


                                    // Terracotta shingles
                                    output.accept(
                                            ModBlocks.COLOURED_TERRACOTTA_SHINGLES
                                                    .get(color).get());
                                }

                            })

                            .build()
            );


    /* ======================================================= */
    /* CHALK CREATIVE TAB                                      */
    /* ======================================================= */

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CHALK_TAB =
            CREATIVE_MODE_TABS.register("chalk_tab",
                    () -> CreativeModeTab.builder()

                            .withTabsBefore(TERRACOTTA_TAB.getId())

                            .icon(() -> new ItemStack(
                                    ModItems.CHALK_STICK.get()
                            ))

                            .title(Component.translatable(
                                    "creativetab.vanillaadditions.chalk"
                            ))

                            .displayItems((itemDisplayParameters, output) -> {

                                /* =========================================== */
                                /* CHALK STICKS                                */
                                /* =========================================== */

                                output.accept(ModItems.CHALK_STICK.get());

                                for (DyeColor color : DyeColor.values()) {

                                    output.accept(
                                            ModItems.COLOURED_CHALK_STICKS
                                                    .get(color).get()
                                    );
                                }

                                /* =========================================== */
                                /* NATURAL CHALK                               */
                                /* =========================================== */

                                addChalkSet(output, ModBlocks.CHALK_SET);

                                /* =========================================== */
                                /* COLOURED CHALK                              */
                                /* =========================================== */

                                for (DyeColor color : DyeColor.values()) {

                                    addChalkSet(
                                            output,
                                            ModBlocks.COLOURED_CHALK.get(color)
                                    );
                                }

                                /* =========================================== */
                                /* NATURAL POLISHED CHALK                      */
                                /* =========================================== */

                                addChalkSet(
                                        output,
                                        ModBlocks.POLISHED_CHALK_SET
                                );

                                /* =========================================== */
                                /* COLOURED POLISHED CHALK                     */
                                /* =========================================== */

                                for (DyeColor color : DyeColor.values()) {

                                    addChalkSet(
                                            output,
                                            ModBlocks.COLOURED_POLISHED_CHALK
                                                    .get(color)
                                    );
                                }

                                /* =========================================== */
                                /* NATURAL CHALK TILES                         */
                                /* =========================================== */

                                addChalkSet(
                                        output,
                                        ModBlocks.CHALK_TILES_SET
                                );

                                /* =========================================== */
                                /* COLOURED CHALK TILES                        */
                                /* =========================================== */

                                for (DyeColor color : DyeColor.values()) {

                                    addChalkSet(
                                            output,
                                            ModBlocks.COLOURED_CHALK_TILES
                                                    .get(color)
                                    );
                                }

                            })

                            .build()
            );



    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
