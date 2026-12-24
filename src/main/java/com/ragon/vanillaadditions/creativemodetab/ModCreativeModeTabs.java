package com.ragon.vanillaadditions.creativemodetab;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.ModTerrain;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import com.ragon.vanillaadditions.item.ModItems;
import com.ragon.vanillaadditions.item.custom.GoldHornItem;
import com.ragon.vanillaadditions.item.custom.MusicalInstrumentItem;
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

    private static void addChalkSet(CreativeModeTab.Output output, ModBlocks.ChalkBlockSet set) {
        output.accept(set.block().get());
        output.accept(set.stairs().get());
        output.accept(set.slab().get());
        output.accept(set.wall().get());
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> VANILLA_ADDITIONS_TAB =
            CREATIVE_MODE_TABS.register("vanilla_additions_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.RUBY_SHARD.get()))
                    .title(Component.translatable("creativetab.vanillaadditions.vanilla_additions_items"))
                    .displayItems((parameters, output) -> {
                        // Lead
                        output.accept(ModItems.RAW_LEAD.get());
                        output.accept(ModItems.LEAD_INGOT.get());
                        output.accept(ModItems.LEAD_NUGGET.get());
                        output.accept(ModBlocks.LEAD_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_LEAD_ORE.get());
                        output.accept(ModBlocks.RAW_LEAD_BLOCK.get());
                        output.accept(ModBlocks.LEAD_BLOCK.get());
                        output.accept(ModBlocks.LEAD_STAIRS.get());
                        output.accept(ModBlocks.LEAD_SLAB.get());
                        output.accept(ModBlocks.LEAD_BARS.get());
                        output.accept(ModBlocks.LEAD_DOOR.get());
                        output.accept(ModBlocks.LEAD_TRAPDOOR.get());

                        // Jade
                        output.accept(ModItems.JADE.get());
                        output.accept(ModBlocks.JADE_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_JADE_ORE.get());
                        // Jade Block
                        output.accept(ModBlocks.JADE_BLOCK.get());
                        output.accept(ModBlocks.JADE_STAIRS.get());
                        output.accept(ModBlocks.JADE_SLAB.get());
                        output.accept(ModBlocks.JADE_WALL.get());
                        // Jade Bricks
                        output.accept(ModBlocks.JADE_BRICKS.get());
                        output.accept(ModBlocks.JADE_BRICK_STAIRS.get());
                        output.accept(ModBlocks.JADE_BRICK_SLAB.get());
                        output.accept(ModBlocks.JADE_BRICK_WALL.get());
                        // Jade Tiles
                        output.accept(ModBlocks.JADE_TILES.get());
                        output.accept(ModBlocks.JADE_TILE_STAIRS.get());
                        output.accept(ModBlocks.JADE_TILE_SLAB.get());
                        output.accept(ModBlocks.JADE_TILE_WALL.get());

                        // Aluminium
                        output.accept(ModItems.ALUMINIUM_INGOT.get());
                        output.accept(ModItems.RAW_ALUMINIUM.get());
                        output.accept(ModItems.ALUMINIUM_NUGGET.get());
                        output.accept(ModBlocks.ALUMINIUM_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_ALUMINIUM_ORE.get());
                        output.accept(ModBlocks.RAW_ALUMINIUM_BLOCK.get());
                        output.accept(ModBlocks.ALUMINIUM_BLOCK.get());

                        // Alloys
                        output.accept(ModItems.RAW_ROSEGOLD.get());
                        output.accept(ModBlocks.RAW_ROSEGOLD_BLOCK.get());
                        output.accept(ModItems.ROSEGOLD_INGOT.get());
                        output.accept(ModBlocks.ROSEGOLD_BLOCK.get());
                        output.accept(ModItems.ROSEGOLD_NUGGET.get());
                        output.accept(ModItems.ROSEGOLD_HORSE_ARMOR.get());
                        output.accept(ModItems.ROSEGOLD_NAUTILUS_ARMOR.get());
                        output.accept(ModItems.ROSEGOLD_APPLE.get());
                        output.accept(ModItems.ROSEGOLD_CARROT.get());
                        output.accept(ModItems.STONE_HAMMER.get());
                        output.accept(ModItems.COPPER_HAMMER.get());
                        output.accept(ModItems.IRON_HAMMER.get());
                        output.accept(ModItems.GOLD_HAMMER.get());
                        output.accept(ModItems.DIAMOND_HAMMER.get());
                        output.accept(ModItems.NETHERITE_HAMMER.get());

                        output.accept(ModItems.RAW_STEEL.get());
                        output.accept(ModBlocks.RAW_STEEL_BLOCK.get());
                        output.accept(ModItems.STEEL_INGOT.get());
                        output.accept(ModBlocks.STEEL_BLOCK.get());

                        // Geodes
                        output.accept(ModBlocks.CHISELED_AMETHYST.get());
                        output.accept(ModBlocks.AMETHYST_BRICKS.get());
                        output.accept(ModBlocks.AMETHYST_BRICKS_STAIRS.get());
                        output.accept(ModBlocks.AMETHYST_BRICKS_SLAB.get());
                        output.accept(ModBlocks.AMETHYST_BRICKS_WALL.get());
                        output.accept(ModBlocks.AMETHYST_TILES.get());
                        output.accept(ModBlocks.AMETHYST_TILES_STAIRS.get());
                        output.accept(ModBlocks.AMETHYST_TILES_SLAB.get());
                        output.accept(ModBlocks.AMETHYST_TILES_WALL.get());
                        // Ruby
                        output.accept(ModItems.RUBY_SHARD.get());
                        output.accept(ModItems.RUBY_BLOCK.get());
                        output.accept(ModItems.BUDDING_RUBY.get());
                        output.accept(ModItems.SMALL_RUBY_BUD.get());
                        output.accept(ModItems.MEDIUM_RUBY_BUD.get());
                        output.accept(ModItems.LARGE_RUBY_BUD.get());
                        output.accept(ModItems.RUBY_CLUSTER.get());
                        output.accept(ModBlocks.CHISELED_RUBY.get());
                        output.accept(ModBlocks.RUBY_BRICKS.get());
                        output.accept(ModBlocks.RUBY_BRICKS_STAIRS.get());
                        output.accept(ModBlocks.RUBY_BRICKS_SLAB.get());
                        output.accept(ModBlocks.RUBY_BRICKS_WALL.get());
                        output.accept(ModBlocks.RUBY_TILES.get());
                        output.accept(ModBlocks.RUBY_TILES_STAIRS.get());
                        output.accept(ModBlocks.RUBY_TILES_SLAB.get());
                        output.accept(ModBlocks.RUBY_TILES_WALL.get());
                        // Morion
                        output.accept(ModItems.MORION_SHARD.get());
                        output.accept(ModItems.MORION_BLOCK.get());
                        output.accept(ModItems.BUDDING_MORION.get());
                        output.accept(ModItems.SMALL_MORION_BUD.get());
                        output.accept(ModItems.MEDIUM_MORION_BUD.get());
                        output.accept(ModItems.LARGE_MORION_BUD.get());
                        output.accept(ModItems.MORION_CLUSTER.get());
                        output.accept(ModBlocks.CHISELED_MORION.get());
                        output.accept(ModBlocks.SAPPHIRE_BRICKS.get());
                        output.accept(ModBlocks.SAPPHIRE_BRICKS_STAIRS.get());
                        output.accept(ModBlocks.SAPPHIRE_BRICKS_SLAB.get());
                        output.accept(ModBlocks.SAPPHIRE_BRICKS_WALL.get());
                        output.accept(ModBlocks.SAPPHIRE_TILES.get());
                        output.accept(ModBlocks.SAPPHIRE_TILES_STAIRS.get());
                        output.accept(ModBlocks.SAPPHIRE_TILES_SLAB.get());
                        output.accept(ModBlocks.SAPPHIRE_TILES_WALL.get());
                        // Sapphire
                        output.accept(ModItems.SAPPHIRE_SHARD.get());
                        output.accept(ModItems.SAPPHIRE_BLOCK.get());
                        output.accept(ModItems.BUDDING_SAPPHIRE.get());
                        output.accept(ModItems.SMALL_SAPPHIRE_BUD.get());
                        output.accept(ModItems.MEDIUM_SAPPHIRE_BUD.get());
                        output.accept(ModItems.LARGE_SAPPHIRE_BUD.get());
                        output.accept(ModItems.SAPPHIRE_CLUSTER.get());
                        output.accept(ModBlocks.CHISELED_SAPPHIRE.get());
                        output.accept(ModBlocks.MORION_BRICKS.get());
                        output.accept(ModBlocks.MORION_BRICKS_STAIRS.get());
                        output.accept(ModBlocks.MORION_BRICKS_SLAB.get());
                        output.accept(ModBlocks.MORION_BRICKS_WALL.get());
                        output.accept(ModBlocks.MORION_TILES.get());
                        output.accept(ModBlocks.MORION_TILES_STAIRS.get());
                        output.accept(ModBlocks.MORION_TILES_SLAB.get());
                        output.accept(ModBlocks.MORION_TILES_WALL.get());

                        // Other blocks
                        output.accept(ModBlocks.PEDESTAL.get());
                        output.accept(ModBlocks.ALLOY_FURNACE.get());
                        output.accept(ModBlocks.SAWMILL.get());

                        // Equipment
                        output.accept(ModItems.FARMER_HAT.get());
                        output.accept(ModItems.KNIFE.get());

                        // Buckets
                        output.accept(ModItems.SQUID_BUCKET.get());
                        output.accept(ModItems.GLOW_SQUID_BUCKET.get());
                        output.accept(ModItems.NAUTILUS_BUCKET.get());

                        // Gold Horn variants
                        for (int i = 0; i < 10; i++) {
                            output.accept(GoldHornItem.createVariant(i));
                        }

                        // Other instruments
                        output.accept(ModItems.LUTE.get());
                        for (int call=0;call<10;call++) output.accept(MusicalInstrumentItem.variantStack(call));

                    }).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FARMING_TAB =
            CREATIVE_MODE_TABS.register("farming_tab", () -> CreativeModeTab.builder()
                    .withTabsBefore(VANILLA_ADDITIONS_TAB.getId())
                    .icon(() -> new ItemStack(ModItems.CABBAGE.get()))
                    .title(Component.translatable("creativetab.vanillaadditions.farming"))
                    .displayItems((parameters, output) -> {
                        // Crops and seeds
                        output.accept(ModItems.CABBAGE.get());
                        output.accept(ModItems.CABBAGE_SEEDS.get());
                        output.accept(ModItems.RICE.get());
                        output.accept(ModItems.RICE_PANICLE.get());
                        output.accept(ModItems.CORN.get());
                        output.accept(ModItems.CORN_SEEDS.get());
                        output.accept(ModItems.POPPED_CORN.get());
                        output.accept(ModItems.ONION.get());
                        output.accept(ModItems.TOMATO.get());
                        output.accept(ModItems.TOMATO_SEEDS.get());
                        output.accept(ModItems.ROTTEN_TOMATO.get());
                        output.accept(ModItems.CAULIFLOWER.get());
                        output.accept(ModItems.CAULIFLOWER_SEEDS.get());
                        output.accept(ModItems.COFFEE_CHERRY.get());

                        // Crates and fruit blocks
                        output.accept(ModBlocks.POTATO_CRATE.get());
                        output.accept(ModBlocks.CARROT_CRATE.get());
                        output.accept(ModBlocks.BEETROOT_CRATE.get());
                        output.accept(ModBlocks.CABBAGE_CRATE.get());
                        output.accept(ModBlocks.ONION_CRATE.get());
                        output.accept(ModBlocks.TOMATO_CRATE.get());
                        output.accept(ModBlocks.CORN_CRATE.get());
                        output.accept(ModBlocks.RICE_BAG.get());
                        output.accept(ModBlocks.COFFEE_BEAN_BAG.get());
                        output.accept(ModBlocks.COFFEE_ROAST_BAG.get());
                        output.accept(ModBlocks.APPLE_BLOCK.get());
                        output.accept(ModBlocks.GOLDEN_APPLE_BLOCK.get());
                        output.accept(ModBlocks.ORANGE_BLOCK.get());
                        output.accept(ModBlocks.PEAR_BLOCK.get());

                        // Wild plants
                        output.accept(ModBlocks.WILD_CARROTS.get());
                        output.accept(ModBlocks.WILD_POTATOES.get());
                        output.accept(ModBlocks.WILD_BEETROOTS.get());
                        output.accept(ModBlocks.WILD_CABBAGES.get());
                        output.accept(ModBlocks.WILD_ONIONS.get());
                        output.accept(ModBlocks.WILD_CORN.get());
                        output.accept(ModBlocks.WILD_TOMATOES.get());
                        output.accept(ModItems.WILD_RICE.get());

                        // Berries and fruits
                        output.accept(ModItems.BLUE_BERRIES.get());
                        output.accept(ModItems.FOUL_BERRIES.get());
                        output.accept(ModItems.PEAR.get());
                        output.accept(ModItems.ORANGE.get());
                        output.accept(ModItems.GOLDEN_PEAR.get());
                        output.accept(ModItems.GOLDEN_ORANGE.get());
                        output.accept(ModItems.ROTTEN_APPLE.get());
                        output.accept(ModItems.ROTTEN_PEAR.get());
                        output.accept(ModItems.ROTTEN_ORANGE.get());

                        output.accept(ModBlocks.APPLE_LEAVES.get());
                        output.accept(ModBlocks.PEAR_LEAVES.get());
                        output.accept(ModBlocks.ORANGE_LEAVES.get());

                        // Flowers
                        output.accept(ModBlocks.DAHLIA.get());
                        output.accept(ModBlocks.BLACK_DAHLIA.get());

                        // Coffee
                        output.accept(ModItems.COFFEE_BEANS.get());
                        output.accept(ModItems.COFFEE_BEANS_ROASTED.get());
                        output.accept(ModItems.COFFEE_POWDER.get());
                        output.accept(ModItems.MUG.get());
                        output.accept(ModItems.COFFEE_MUG.get());

                        // Caramel
                        output.accept(ModItems.SALT.get());
                        output.accept(ModItems.CARAMEL.get());
                        output.accept(ModItems.CARAMELIZED_APPLE.get());

                        // Chocolate
                        output.accept(ModItems.BUTTER.get());
                        output.accept(ModItems.DARK_CHOCOLATE.get());
                        output.accept(ModItems.MILK_CHOCOLATE.get());
                        output.accept(ModItems.WHITE_CHOCOLATE.get());
                        output.accept(ModItems.CHOCOLATE_COOKIE.get());
                        output.accept(ModItems.CHOCOLATE_CAKE.get());
                        output.accept(ModItems.CHOCOLATE_BUCKET.get());

                        // Foods
                        output.accept(ModItems.PIZZA.get());
                        output.accept(ModItems.FRIED_EGG.get());
                        output.accept(ModBlocks.RAW_TURKEY.get());
                        output.accept(ModItems.RAW_TURKEY_PIECE.get());
                        output.accept(ModBlocks.COOKED_TURKEY.get());
                        output.accept(ModItems.COOKED_TURKEY_PIECE.get());
                        output.accept(ModItems.CHEESE_WHEEL.get());
                        output.accept(ModItems.CHEESE_WEDGE.get());


                    }).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BUILDING_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register("building_blocks_tab", () -> CreativeModeTab.builder()
                    .withTabsBefore(FARMING_TAB.getId())
                    .icon(() -> new ItemStack(ModBlocks.ANDESITE_BRICKS.get()))
                    .title(Component.translatable("creativetab.vanillaadditions.building_blocks"))
                    .displayItems((parameters, output) -> {

                        // Andesite
                        output.accept(ModBlocks.ANDESITE_BRICKS.get());
                        output.accept(ModBlocks.ANDESITE_BRICK_STAIRS.get());
                        output.accept(ModBlocks.ANDESITE_BRICK_WALL.get());
                        output.accept(ModBlocks.ANDESITE_BRICK_SLAB.get());
                        output.accept(ModBlocks.POLISHED_ANDESITE_WALL.get());
                        output.accept(ModBlocks.CRACKED_ANDESITE_BRICKS.get());
                        output.accept(ModBlocks.MOSSY_ANDESITE_BRICKS.get());
                        output.accept(ModBlocks.ANDESITE_PILLAR.get());

                        // Diorite
                        output.accept(ModBlocks.DIORITE_BRICKS.get());
                        output.accept(ModBlocks.DIORITE_BRICK_STAIRS.get());
                        output.accept(ModBlocks.DIORITE_BRICK_WALL.get());
                        output.accept(ModBlocks.DIORITE_BRICK_SLAB.get());
                        output.accept(ModBlocks.POLISHED_DIORITE_WALL.get());
                        output.accept(ModBlocks.CRACKED_DIORITE_BRICKS.get());
                        output.accept(ModBlocks.MOSSY_DIORITE_BRICKS.get());
                        output.accept(ModBlocks.DIORITE_PILLAR.get());

                        // Granite
                        output.accept(ModBlocks.GRANITE_BRICKS.get());
                        output.accept(ModBlocks.GRANITE_BRICK_STAIRS.get());
                        output.accept(ModBlocks.GRANITE_BRICK_WALL.get());
                        output.accept(ModBlocks.GRANITE_BRICK_SLAB.get());
                        output.accept(ModBlocks.POLISHED_GRANITE_WALL.get());
                        output.accept(ModBlocks.CRACKED_GRANITE_BRICKS.get());
                        output.accept(ModBlocks.MOSSY_GRANITE_BRICKS.get());
                        output.accept(ModBlocks.GRANITE_PILLAR.get());

                        // Tuff
                        output.accept(ModBlocks.CRACKED_TUFF_BRICKS.get());
                        output.accept(ModBlocks.POLISHED_END_STONE.get());
                        output.accept(ModBlocks.POLISHED_END_STONE_STAIRS.get());
                        output.accept(ModBlocks.POLISHED_END_STONE_SLAB.get());
                        output.accept(ModBlocks.POLISHED_END_STONE_WALL.get());
                        output.accept(ModBlocks.POLISHED_RESIN.get());
                        output.accept(ModBlocks.POLISHED_RESIN_STAIRS.get());
                        output.accept(ModBlocks.POLISHED_RESIN_SLAB.get());
                        output.accept(ModBlocks.POLISHED_RESIN_WALL.get());
                        output.accept(ModBlocks.PURPUR_WALL.get());
                        output.accept(ModBlocks.PRISMARINE_BRICK_WALL.get());
                        output.accept(ModBlocks.CUT_SANDSTONE_STAIRS.get());
                        output.accept(ModBlocks.CUT_SANDSTONE_WALL.get());
                        output.accept(ModBlocks.SMOOTH_SANDSTONE_WALL.get());
                        output.accept(ModBlocks.CUT_RED_SANDSTONE_STAIRS.get());
                        output.accept(ModBlocks.CUT_RED_SANDSTONE_WALL.get());
                        output.accept(ModBlocks.SMOOTH_RED_SANDSTONE_WALL.get());
                        output.accept(ModBlocks.SMOOTH_QUARTZ_WALL.get());
                        output.accept(ModBlocks.QUARTZ_BRICK_STAIRS.get());
                        output.accept(ModBlocks.QUARTZ_BRICK_SLAB.get());
                        output.accept(ModBlocks.QUARTZ_BRICK_WALL.get());
                        output.accept(ModBlocks.SMOOTH_BASALT_STAIRS.get());
                        output.accept(ModBlocks.SMOOTH_BASALT_SLAB.get());
                        output.accept(ModBlocks.SMOOTH_BASALT_WALL.get());
                        output.accept(ModBlocks.END_STONE_STAIRS.get());
                        output.accept(ModBlocks.END_STONE_SLAB.get());
                        output.accept(ModBlocks.END_STONE_WALL.get());
                        output.accept(ModBlocks.DARK_PRISMARINE_WALL.get());
                        output.accept(ModBlocks.PACKED_MUD_STAIRS.get());
                        output.accept(ModBlocks.PACKED_MUD_SLAB.get());
                        output.accept(ModBlocks.PACKED_MUD_WALL.get());
                        output.accept(ModBlocks.PACKED_ICE_STAIRS.get());
                        output.accept(ModBlocks.PACKED_ICE_SLAB.get());
                        output.accept(ModBlocks.PACKED_ICE_WALL.get());

                        output.accept(ModBlocks.LAPIS_STAIRS.get());
                        output.accept(ModBlocks.LAPIS_SLAB.get());
                        output.accept(ModBlocks.LAPIS_WALL.get());
                        output.accept(ModBlocks.LAPIS_BRICKS.get());
                        output.accept(ModBlocks.LAPIS_BRICK_STAIRS.get());
                        output.accept(ModBlocks.LAPIS_BRICK_SLAB.get());
                        output.accept(ModBlocks.LAPIS_BRICK_WALL.get());
                        output.accept(ModBlocks.LAPIS_TILES.get());
                        output.accept(ModBlocks.LAPIS_TILE_STAIRS.get());
                        output.accept(ModBlocks.LAPIS_TILE_SLAB.get());
                        output.accept(ModBlocks.LAPIS_TILE_WALL.get());
                        output.accept(ModBlocks.NETHERRACK_STAIRS.get());
                        output.accept(ModBlocks.NETHERRACK_SLAB.get());
                        output.accept(ModBlocks.NETHERRACK_WALL.get());
                        output.accept(ModBlocks.POLISHED_NETHERRACK.get());
                        output.accept(ModBlocks.POLISHED_NETHERRACK_STAIRS.get());
                        output.accept(ModBlocks.POLISHED_NETHERRACK_SLAB.get());
                        output.accept(ModBlocks.POLISHED_NETHERRACK_WALL.get());
                        output.accept(ModBlocks.NETHERRACK_BRICKS.get());
                        output.accept(ModBlocks.NETHERRACK_BRICK_STAIRS.get());
                        output.accept(ModBlocks.NETHERRACK_BRICK_SLAB.get());
                        output.accept(ModBlocks.NETHERRACK_BRICK_WALL.get());
                        output.accept(ModBlocks.NETHERRACK_TILES.get());
                        output.accept(ModBlocks.NETHERRACK_TILE_STAIRS.get());
                        output.accept(ModBlocks.NETHERRACK_TILE_SLAB.get());
                        output.accept(ModBlocks.NETHERRACK_TILE_WALL.get());
                        output.accept(ModBlocks.NETHERRACK_PILLAR.get());
                        output.accept(ModBlocks.CUT_GOLD.get());
                        output.accept(ModBlocks.CUT_GOLD_SLAB.get());
                        output.accept(ModBlocks.CHISELED_GOLD.get());
                        output.accept(ModBlocks.GOLD_BARS.get());
                        output.accept(ModBlocks.GOLD_CHAIN.get());
                        output.accept(ModBlocks.GOLD_DOOR.get());
                        output.accept(ModBlocks.GOLD_TRAPDOOR.get());
                        output.accept(ModBlocks.GOLD_LANTERN.get());
                        output.accept(ModBlocks.CUT_ROSEGOLD.get());
                        output.accept(ModBlocks.CUT_ROSEGOLD_SLAB.get());
                        output.accept(ModBlocks.CHISELED_ROSEGOLD.get());
                        output.accept(ModBlocks.ROSEGOLD_BARS.get());
                        output.accept(ModBlocks.ROSEGOLD_CHAIN.get());
                        output.accept(ModBlocks.ROSEGOLD_DOOR.get());
                        output.accept(ModBlocks.ROSEGOLD_TRAPDOOR.get());
                        output.accept(ModBlocks.ROSEGOLD_LANTERN.get());
                        output.accept(ModBlocks.EXPOSED_IRON_BLOCK.get());
                        output.accept(ModBlocks.WEATHERED_IRON_BLOCK.get());
                        output.accept(ModBlocks.OXIDIZED_IRON_BLOCK.get());
                        output.accept(ModBlocks.WAXED_IRON_BLOCK.get());
                        output.accept(ModBlocks.WAXED_EXPOSED_IRON_BLOCK.get());
                        output.accept(ModBlocks.WAXED_WEATHERED_IRON_BLOCK.get());
                        output.accept(ModBlocks.WAXED_OXIDIZED_IRON_BLOCK.get());
                        output.accept(ModBlocks.EXPOSED_IRON_BARS.get());
                        output.accept(ModBlocks.WEATHERED_IRON_BARS.get());
                        output.accept(ModBlocks.OXIDIZED_IRON_BARS.get());
                        output.accept(ModBlocks.WAXED_IRON_BARS.get());
                        output.accept(ModBlocks.WAXED_EXPOSED_IRON_BARS.get());
                        output.accept(ModBlocks.WAXED_WEATHERED_IRON_BARS.get());
                        output.accept(ModBlocks.WAXED_OXIDIZED_IRON_BARS.get());
                        output.accept(ModBlocks.EXPOSED_IRON_CHAIN.get());
                        output.accept(ModBlocks.WEATHERED_IRON_CHAIN.get());
                        output.accept(ModBlocks.OXIDIZED_IRON_CHAIN.get());
                        output.accept(ModBlocks.WAXED_IRON_CHAIN.get());
                        output.accept(ModBlocks.WAXED_EXPOSED_IRON_CHAIN.get());
                        output.accept(ModBlocks.WAXED_WEATHERED_IRON_CHAIN.get());
                        output.accept(ModBlocks.WAXED_OXIDIZED_IRON_CHAIN.get());
                        output.accept(ModBlocks.EXPOSED_IRON_DOOR.get());
                        output.accept(ModBlocks.WEATHERED_IRON_DOOR.get());
                        output.accept(ModBlocks.OXIDIZED_IRON_DOOR.get());
                        output.accept(ModBlocks.WAXED_IRON_DOOR.get());
                        output.accept(ModBlocks.WAXED_EXPOSED_IRON_DOOR.get());
                        output.accept(ModBlocks.WAXED_WEATHERED_IRON_DOOR.get());
                        output.accept(ModBlocks.WAXED_OXIDIZED_IRON_DOOR.get());
                        output.accept(ModBlocks.EXPOSED_IRON_TRAPDOOR.get());
                        output.accept(ModBlocks.WEATHERED_IRON_TRAPDOOR.get());
                        output.accept(ModBlocks.OXIDIZED_IRON_TRAPDOOR.get());
                        output.accept(ModBlocks.WAXED_IRON_TRAPDOOR.get());
                        output.accept(ModBlocks.WAXED_EXPOSED_IRON_TRAPDOOR.get());
                        output.accept(ModBlocks.WAXED_WEATHERED_IRON_TRAPDOOR.get());
                        output.accept(ModBlocks.WAXED_OXIDIZED_IRON_TRAPDOOR.get());
                        output.accept(ModBlocks.IRON_GRATE.get());
                        output.accept(ModBlocks.EXPOSED_IRON_GRATE.get());
                        output.accept(ModBlocks.WEATHERED_IRON_GRATE.get());
                        output.accept(ModBlocks.OXIDIZED_IRON_GRATE.get());
                        output.accept(ModBlocks.WAXED_IRON_GRATE.get());
                        output.accept(ModBlocks.WAXED_EXPOSED_IRON_GRATE.get());
                        output.accept(ModBlocks.WAXED_WEATHERED_IRON_GRATE.get());
                        output.accept(ModBlocks.WAXED_OXIDIZED_IRON_GRATE.get());
                        ModBlocks.IRON_CHESTS.forEach(chest -> output.accept(chest.get()));
                        output.accept(ModBlocks.EXPOSED_IRON_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WEATHERED_IRON_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.OXIDIZED_IRON_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WAXED_IRON_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WAXED_EXPOSED_IRON_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WAXED_WEATHERED_IRON_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WAXED_OXIDIZED_IRON_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.COPPER_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.EXPOSED_COPPER_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WEATHERED_COPPER_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.OXIDIZED_COPPER_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WAXED_COPPER_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WAXED_EXPOSED_COPPER_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WAXED_WEATHERED_COPPER_PRESSURE_PLATE.get());
                        output.accept(ModBlocks.WAXED_OXIDIZED_COPPER_PRESSURE_PLATE.get());


                        // Terrain slabs
                        for (var soil : ModTerrain.Soil.values()) {
                            output.accept(soil.slab.get());
                            output.accept(soil.stairs.get());
                        }
                        output.accept(ModTerrain.FARM.get());

                        // Bundled logs follow the same order as their walls.
                        ModBlocks.BUNDLED_LOGS.values().forEach(post -> output.accept(post.get()));

                        // Log Walls
                        ModBlocks.LOG_WALLS.values().forEach(wall -> output.accept(wall.get()));

                        // Concrete Walls
                        for (DyeColor color : COLOR_ORDER) {
                            output.accept(ModBlocks.CONCRETE_WALLS.get(color).get());
                        }

                        // Metal Framed Glass
                        output.accept(ModBlocks.METAL_FRAMED_GLASS.get());
                        output.accept(ModBlocks.TINTED_METAL_FRAMED_GLASS.get());
                        for (DyeColor color : COLOR_ORDER) output.accept(ModBlocks.COLOURED_METAL_FRAMED_GLASS.get(color).get());
                        output.accept(ModBlocks.METAL_FRAMED_GLASS_PANE.get());
                        for (DyeColor color : COLOR_ORDER) output.accept(ModBlocks.COLOURED_METAL_FRAMED_GLASS_PANES.get(color).get());

                        // Rails
                        output.accept(ModBlocks.RAIL_CROSSING.get());
                        ModBlocks.COPPER_RAILS.forEach(rail -> output.accept(rail.get()));

                        // Corals
                        ModBlocks.CORALS.values().forEach(coral -> {
                            output.accept(coral.block().get());
                            output.accept(coral.plant().get());
                            output.accept(coral.fan().get());
                            output.accept(coral.deadBlock().get());
                            output.accept(coral.deadPlant().get());
                            output.accept(coral.deadFan().get());
                        });

                    }).build());


    private static final List<String> SLAB_FAMILIES = List.of(
            "oak", "petrified_oak", "spruce", "birch", "jungle", "acacia", "dark_oak", "mangrove",
            "cherry", "pale_oak", "poplar", "bamboo", "bamboo_mosaic", "crimson", "warped",
            "stone", "smooth_stone", "cobblestone", "mossy_cobblestone", "stone_brick", "mossy_stone_brick",
            "andesite", "polished_andesite", "andesite_brick", "diorite", "polished_diorite", "diorite_brick",
            "granite", "polished_granite", "granite_brick", "calcite", "polished_calcite", "polished_calcite_brick",
            "tuff", "polished_tuff", "tuff_brick", "cobbled_deepslate", "polished_deepslate", "deepslate_brick",
            "deepslate_tile", "brick", "packed_mud", "mud_brick", "sandstone", "cut_sandstone", "smooth_sandstone",
            "red_sandstone", "cut_red_sandstone", "smooth_red_sandstone", "prismarine", "prismarine_brick",
            "dark_prismarine", "packed_ice", "packed_ice_brick", "snow_brick", "polished_resin", "resin_brick",
            "sulfur", "polished_sulfur", "sulfur_brick", "cinnabar", "polished_cinnabar", "cinnabar_brick",
            "netherrack", "polished_netherrack", "netherrack_brick", "netherrack_tile", "nether_brick",
            "red_nether_brick", "smooth_basalt", "blackstone", "polished_blackstone", "polished_blackstone_brick",
            "quartz", "smooth_quartz", "quartz_brick", "end_stone", "polished_end_stone", "end_stone_brick", "purpur",
            "jade", "jade_brick", "jade_tile", "lapis", "lapis_brick", "lapis_tile",
            "amethyst", "amethyst_bricks", "amethyst_tiles", "ruby", "ruby_bricks", "ruby_tiles",
            "sapphire", "sapphire_bricks", "sapphire_tiles", "morion", "morion_bricks", "morion_tiles",
            "lead", "cut_gold", "cut_rosegold", "cut_copper", "exposed_cut_copper", "weathered_cut_copper",
            "oxidized_cut_copper", "waxed_cut_copper", "waxed_exposed_cut_copper", "waxed_weathered_cut_copper",
            "waxed_oxidized_cut_copper", "dirt", "grass", "grass_block", "coarse_dirt", "rooted_dirt", "podzol",
            "mycelium", "mud", "clay", "wool", "concrete", "terracotta", "terracotta_brick", "terracotta_shingles",
            "chalk", "polished_chalk", "chalk_tiles");

    private static int slabOrder(net.minecraft.world.level.block.SlabBlock slab) {
        String material = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(slab)
                .getPath().replaceFirst("_slab$", "");
        int colour = 0;
        for (int i = 0; i < COLOR_ORDER.size(); i++) {
            String prefix = COLOR_ORDER.get(i).getName() + "_";
            if (!material.startsWith(prefix)) continue;
            String candidate = material.substring(prefix.length());
            // Red sandstone and red nether bricks are independent families.
            if (List.of("wool", "concrete", "terracotta", "terracotta_brick", "terracotta_shingles",
                    "chalk", "polished_chalk", "chalk_tiles").contains(candidate)) {
                material = candidate;
                colour = i + 1;
                break;
            }
        }
        int family = SLAB_FAMILIES.indexOf(material);
        return (family < 0 ? SLAB_FAMILIES.size() : family) * 17 + colour;
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> VERTICAL_SLABS_TAB =
            CREATIVE_MODE_TABS.register("vertical_slabs_tab", () -> CreativeModeTab.builder()
                    .withTabsBefore(BUILDING_BLOCKS_TAB.getId())
                    .icon(() -> new ItemStack(ModVerticalSlabs.entries().get(ModBlocks.JADE_SLAB.get())))
                    .title(Component.translatable("creativetab.vanillaadditions.vertical_slabs"))
                    .displayItems((parameters, output) -> ModVerticalSlabs.entries().keySet().stream()
                            .sorted(java.util.Comparator.comparingInt(ModCreativeModeTabs::slabOrder)
                                    .thenComparing(slab -> ModVerticalSlabs.id(slab).toString()))
                            .forEach(slab -> output.accept(ModVerticalSlabs.entries().get(slab))))
                    .build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TERRACOTTA_TAB =
            CREATIVE_MODE_TABS.register("terracotta_tab", () -> CreativeModeTab.builder()
                    .withTabsBefore(VERTICAL_SLABS_TAB.getId())
                    .icon(() -> new ItemStack(ModBlocks.TERRACOTTA_BRICKS.get()))
                    .title(Component.translatable("creativetab.vanillaadditions.terracotta"))
                    .displayItems((parameters, output) -> {
                        // Uncoloured terracotta
                        output.accept(Blocks.TERRACOTTA);
                        output.accept(ModBlocks.TERRACOTTA_STAIRS.get());
                        output.accept(ModBlocks.TERRACOTTA_SLAB.get());
                        output.accept(ModBlocks.TERRACOTTA_WALL.get());
                        output.accept(ModBlocks.TERRACOTTA_BRICKS.get());
                        output.accept(ModBlocks.TERRACOTTA_BRICK_STAIRS.get());
                        output.accept(ModBlocks.TERRACOTTA_BRICK_SLAB.get());
                        output.accept(ModBlocks.TERRACOTTA_BRICK_WALL.get());
                        output.accept(ModBlocks.TERRACOTTA_SHINGLES.get());

                        // Coloured terracotta
                        for (DyeColor color : COLOR_ORDER) {
                            output.accept(ModBlocks.getVanillaTerracotta(color));
                            output.accept(ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get());
                            output.accept(ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get());
                            output.accept(ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).get());
                            output.accept(ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get());
                            output.accept(ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color).get());
                            output.accept(ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get());
                            output.accept(ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).get());
                            output.accept(ModBlocks.COLOURED_TERRACOTTA_SHINGLES.get(color).get());
                        }

                        // Glazed terracotta
                        output.accept(ModBlocks.GLAZED_TERRACOTTA.get());

                        // Pots
                        for (DyeColor color : COLOR_ORDER) {
                            output.accept(ModBlocks.FLOWER_POTS.get(color).get());
                            output.accept(ModBlocks.DECORATED_POTS.get(color).get());
                        }

                    }).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CHALK_TAB =
            CREATIVE_MODE_TABS.register("chalk_tab", () -> CreativeModeTab.builder()
                    .withTabsBefore(TERRACOTTA_TAB.getId())
                    .icon(() -> new ItemStack(ModItems.CHALK_STICK.get()))
                    .title(Component.translatable("creativetab.vanillaadditions.chalk"))
                    .displayItems((parameters, output) -> {
                        // Chalk sticks
                        output.accept(ModItems.CHALK_STICK.get());
                        for (DyeColor color : COLOR_ORDER) {
                            output.accept(ModItems.COLOURED_CHALK_STICKS.get(color).get());
                        }

                        // Natural and coloured chalk
                        addChalkSet(output, ModBlocks.CHALK_SET);
                        for (DyeColor color : COLOR_ORDER) {
                            addChalkSet(output, ModBlocks.COLOURED_CHALK.get(color));
                        }

                        // Polished chalk
                        addChalkSet(output, ModBlocks.POLISHED_CHALK_SET);
                        for (DyeColor color : COLOR_ORDER) {
                            addChalkSet(output, ModBlocks.COLOURED_POLISHED_CHALK.get(color));
                        }

                        // Chalk tiles
                        addChalkSet(output, ModBlocks.CHALK_TILES_SET);
                        for (DyeColor color : COLOR_ORDER) {
                            addChalkSet(output, ModBlocks.COLOURED_CHALK_TILES.get(color));
                        }

                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
