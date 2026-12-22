package com.ragon.vanillaadditions.datagen;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.ModTerrain;
import com.ragon.vanillaadditions.block.custom.*;
import com.ragon.vanillaadditions.block.head.ModMobHeads;
import com.ragon.vanillaadditions.block.head.ModSkullType;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.client.data.models.*;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import java.util.Optional;
import java.util.stream.Stream;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, VanillaAdditions.MOD_ID);
    }




    private static final ModelTemplate CHALK_MARK_TEMPLATE =
            new ModelTemplate(
                    Optional.of(
                            Identifier.fromNamespaceAndPath(
                                    "vanillaadditions",
                                    "block/chalk_mark_template"
                            )
                    ),
                    Optional.empty(),
                    TextureSlot.TEXTURE
            );




    private void createChalkMarkModels(
            BlockModelGenerators blockModels
    ) {

        for (ChalkColor color : ChalkColor.values()) {

            for (ChalkPattern pattern
                    : ChalkPattern.values()) {

                String textureName =

                        color.getSerializedName()
                                + "_"
                                + pattern.getSerializedName();

                Identifier textureId =

                        Identifier.fromNamespaceAndPath(

                                "vanillaadditions",

                                "block/chalk_marks/"
                                        + textureName
                        );

                Identifier modelId =

                        Identifier.fromNamespaceAndPath(

                                "vanillaadditions",

                                "block/chalk_marks/"
                                        + textureName
                        );

                TextureMapping textures =

                        new TextureMapping()

                                .put(
                                        TextureSlot.TEXTURE,
                                        new Material(textureId)
                                );

                CHALK_MARK_TEMPLATE.create(

                        modelId,

                        textures,

                        blockModels.modelOutput
                );
            }
        }
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {

        return super.getKnownBlocks()
                .filter(holder ->
                        holder.value() != ModBlocks.CHALK_MARK.get()
                                && holder.value() != ModBlocks.BUTTER_LAYER.get()
                                && holder.value() != ModBlocks.SAWMILL.get()
                                && !SpecialResourcesProvider.handlesModel(holder.value())
                                && !ModTerrain.owns(holder.value())
                );
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {

        return super.getKnownItems()
                .filter(holder ->
                        holder.value() != ModItems.FARMER_HAT.get()
                                && holder.value() != ModBlocks.SAWMILL.get().asItem()
                                && !SpecialResourcesProvider.handlesModel(holder.value())
                                && !ModTerrain.owns(holder.value())
                );
    }




    /* ======================================================= */
    /* CUSTOM BLOCK TEXTURE HELPER                             */
    /* ======================================================= */

    private void buildingModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        blockModels.family(ModBlocks.POLISHED_END_STONE.get())
                .stairs(ModBlocks.POLISHED_END_STONE_STAIRS.get())
                .slab(ModBlocks.POLISHED_END_STONE_SLAB.get())
                .wall(ModBlocks.POLISHED_END_STONE_WALL.get());
        blockModels.family(ModBlocks.POLISHED_RESIN.get())
                .stairs(ModBlocks.POLISHED_RESIN_STAIRS.get())
                .slab(ModBlocks.POLISHED_RESIN_SLAB.get())
                .wall(ModBlocks.POLISHED_RESIN_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.PURPUR_BLOCK)
                .wall(ModBlocks.PURPUR_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.PRISMARINE_BRICKS)
                .wall(ModBlocks.PRISMARINE_BRICK_WALL.get());
        blockModels.new BlockFamilyProvider(TextureMapping.cube(new Material(Identifier.withDefaultNamespace("block/cut_sandstone")))
                .put(TextureSlot.TOP, new Material(Identifier.withDefaultNamespace("block/sandstone_top")))
                .put(TextureSlot.BOTTOM, new Material(Identifier.withDefaultNamespace("block/sandstone_top"))))
                .stairs(ModBlocks.CUT_SANDSTONE_STAIRS.get())
                .wall(ModBlocks.CUT_SANDSTONE_WALL.get());
        blockModels.new BlockFamilyProvider(TextureMapping.cube(new Material(Identifier.withDefaultNamespace("block/cut_red_sandstone")))
                        .put(TextureSlot.TOP,new Material(Identifier.withDefaultNamespace("block/red_sandstone_top")))
                        .put(TextureSlot.BOTTOM,new Material(Identifier.withDefaultNamespace("block/red_sandstone_top"))))
                .stairs(ModBlocks.CUT_RED_SANDSTONE_STAIRS.get())
                .wall(ModBlocks.CUT_RED_SANDSTONE_WALL.get());
        blockModels.new BlockFamilyProvider(TextureMapping.cube(new Material(Identifier.withDefaultNamespace("block/sandstone_top"))))
                .wall(ModBlocks.SMOOTH_SANDSTONE_WALL.get());
        blockModels.new BlockFamilyProvider(TextureMapping.cube(new Material(Identifier.withDefaultNamespace("block/red_sandstone_top"))))
                .wall(ModBlocks.SMOOTH_RED_SANDSTONE_WALL.get());
        blockModels.new BlockFamilyProvider(TextureMapping.cube(new Material(Identifier.withDefaultNamespace("block/quartz_block_bottom"))))
                .wall(ModBlocks.SMOOTH_QUARTZ_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.QUARTZ_BRICKS)
                .stairs(ModBlocks.QUARTZ_BRICK_STAIRS.get())
                .slab(ModBlocks.QUARTZ_BRICK_SLAB.get())
                .wall(ModBlocks.QUARTZ_BRICK_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.SMOOTH_BASALT)
                .stairs(ModBlocks.SMOOTH_BASALT_STAIRS.get())
                .slab(ModBlocks.SMOOTH_BASALT_SLAB.get())
                .wall(ModBlocks.SMOOTH_BASALT_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.END_STONE)
                .stairs(ModBlocks.END_STONE_STAIRS.get())
                .slab(ModBlocks.END_STONE_SLAB.get())
                .wall(ModBlocks.END_STONE_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.DARK_PRISMARINE)
                .wall(ModBlocks.DARK_PRISMARINE_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.PACKED_MUD)
                .stairs(ModBlocks.PACKED_MUD_STAIRS.get())
                .slab(ModBlocks.PACKED_MUD_SLAB.get())
                .wall(ModBlocks.PACKED_MUD_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.PACKED_ICE)
                .stairs(ModBlocks.PACKED_ICE_STAIRS.get())
                .slab(ModBlocks.PACKED_ICE_SLAB.get())
                .wall(ModBlocks.PACKED_ICE_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.LAPIS_BLOCK)
                .stairs(ModBlocks.LAPIS_STAIRS.get())
                .slab(ModBlocks.LAPIS_SLAB.get())
                .wall(ModBlocks.LAPIS_WALL.get());
        blockModels.family(ModBlocks.LAPIS_BRICKS.get())
                .stairs(ModBlocks.LAPIS_BRICK_STAIRS.get())
                .slab(ModBlocks.LAPIS_BRICK_SLAB.get())
                .wall(ModBlocks.LAPIS_BRICK_WALL.get());
        blockModels.family(ModBlocks.LAPIS_TILES.get())
                .stairs(ModBlocks.LAPIS_TILE_STAIRS.get())
                .slab(ModBlocks.LAPIS_TILE_SLAB.get())
                .wall(ModBlocks.LAPIS_TILE_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.NETHERRACK)
                .stairs(ModBlocks.NETHERRACK_STAIRS.get())
                .slab(ModBlocks.NETHERRACK_SLAB.get())
                .wall(ModBlocks.NETHERRACK_WALL.get());
        blockModels.family(ModBlocks.POLISHED_NETHERRACK.get())
                .stairs(ModBlocks.POLISHED_NETHERRACK_STAIRS.get())
                .slab(ModBlocks.POLISHED_NETHERRACK_SLAB.get())
                .wall(ModBlocks.POLISHED_NETHERRACK_WALL.get());
        blockModels.family(ModBlocks.NETHERRACK_BRICKS.get())
                .stairs(ModBlocks.NETHERRACK_BRICK_STAIRS.get())
                .slab(ModBlocks.NETHERRACK_BRICK_SLAB.get())
                .wall(ModBlocks.NETHERRACK_BRICK_WALL.get());
        blockModels.family(ModBlocks.NETHERRACK_TILES.get())
                .stairs(ModBlocks.NETHERRACK_TILE_STAIRS.get())
                .slab(ModBlocks.NETHERRACK_TILE_SLAB.get())
                .wall(ModBlocks.NETHERRACK_TILE_WALL.get());
        blockModels.createAxisAlignedPillarBlock(ModBlocks.NETHERRACK_PILLAR.get(), TexturedModel.COLUMN.updateTexture(mapping -> mapping
                .put(TextureSlot.SIDE, updateBlockTexture("netherrack_pillar_side"))
                .put(TextureSlot.END, updateBlockTexture("netherrack_pillar_top"))));

        for (var post : ModBlocks.BUNDLED_LOGS.values()) {
            String id = net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(post.get()).getPath();
            blockModels.createAxisAlignedPillarBlock(post.get(), TexturedModel.COLUMN.updateTexture(mapping -> mapping
                    .put(TextureSlot.SIDE, updateBlockTexture(id))
                    .put(TextureSlot.END, updateBlockTexture(id + "_top"))));
        }
        blockModels.family(ModBlocks.CUT_GOLD.get())
                .slab(ModBlocks.CUT_GOLD_SLAB.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_GOLD.get());
        blockModels.family(ModBlocks.CUT_ROSEGOLD.get())
                .slab(ModBlocks.CUT_ROSEGOLD_SLAB.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_ROSEGOLD.get());
        itemModels.generateFlatItem(ModItems.ROSEGOLD_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROSEGOLD_HORSE_ARMOR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROSEGOLD_NAUTILUS_ARMOR.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROSEGOLD_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ROSEGOLD_CARROT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.STONE_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.COPPER_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.IRON_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.GOLD_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.DIAMOND_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.NETHERITE_HAMMER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
    }

    private static Material updateBlockTexture(String name) {

        return new Material(
                Identifier.fromNamespaceAndPath(
                        "vanillaadditions",
                        "block/" + name
                )
        );
    }

    /* ======================================================= */
    /* CROP MODEL VARIANT HELPER                               */
    /* ======================================================= */

    private static MultiVariant createCropVariant(
            BlockModelGenerators blockModels,
            String textureName,
            boolean useCropModel
    ) {

        Identifier modelLocation =
                Identifier.fromNamespaceAndPath(
                        "vanillaadditions",
                        "block/" + textureName
                );

        Material texture =
                updateBlockTexture(textureName);

        Identifier model;

        if (useCropModel) {

            model = ModelTemplates.CROP.create(
                    modelLocation,
                    TextureMapping.crop(texture),
                    blockModels.modelOutput
            );

        } else {

            model = ModelTemplates.CROSS.create(
                    modelLocation,
                    TextureMapping.cross(texture),
                    blockModels.modelOutput
            );
        }

        return BlockModelGenerators.plainVariant(model);
    }


    /* ======================================================= */
    /* SINGLE HEIGHT CROP HELPER                               */
    /* ======================================================= */

    private static void createAgedCropModels(
            BlockModelGenerators blockModels,
            Block block,
            IntegerProperty ageProperty,
            String texturePrefix,
            int maxAge,
            boolean useCropModel
    ) {

        var dispatch =
                PropertyDispatch.initial(ageProperty);

        for (int age = 0; age <= maxAge; age++) {

            String textureName =
                    texturePrefix + age;

            MultiVariant variant =
                    createCropVariant(
                            blockModels,
                            textureName,
                            useCropModel
                    );

            dispatch.select(
                    age,
                    variant
            );
        }

        blockModels.blockStateOutput.accept(

                MultiVariantGenerator.dispatch(block)
                        .with(dispatch)
        );
    }


    /* ======================================================= */
    /* CORN CROP MODEL HELPER                                  */
    /* ======================================================= */

    private static void createCornCropModels(
            BlockModelGenerators blockModels,
            Block block
    ) {

        var dispatch = PropertyDispatch.initial(
                CornCrop.AGE,
                CornCrop.HALF
        );

        for (int age = 0; age <= 7; age++) {

            /* =============================================== */
            /* SINGLE HEIGHT - STAGES 0 TO 3                   */
            /* =============================================== */

            if (age < 4) {

                MultiVariant variant =
                        createCropVariant(
                                blockModels,
                                "corn_stage" + age,
                                false
                        );

                dispatch.select(
                        age,
                        DoubleBlockHalf.LOWER,
                        variant
                );

                /*
                 * These upper states are never created
                 * during normal gameplay.
                 *
                 * Nevertheless, they must be defined
                 * for PropertyDispatch validation.
                 */

                dispatch.select(
                        age,
                        DoubleBlockHalf.UPPER,
                        variant
                );

            } else {

                /* =========================================== */
                /* DOUBLE HEIGHT - STAGES 4 TO 7               */
                /* =========================================== */

                MultiVariant bottom =
                        createCropVariant(
                                blockModels,
                                "corn_stage" + age + "_bottom",
                                false
                        );

                MultiVariant top =
                        createCropVariant(
                                blockModels,
                                "corn_stage" + age + "_top",
                                false
                        );

                dispatch.select(
                        age,
                        DoubleBlockHalf.LOWER,
                        bottom
                );

                dispatch.select(
                        age,
                        DoubleBlockHalf.UPPER,
                        top
                );
            }
        }

        blockModels.blockStateOutput.accept(

                MultiVariantGenerator.dispatch(block)
                        .with(dispatch)
        );
    }



    /* ======================================================= */
    /* RICE ROOT MODEL HELPER                                  */
    /* ======================================================= */

    private static void createRiceRootModels(
            BlockModelGenerators blockModels,
            Block block
    ) {

        var dispatch =
                PropertyDispatch.initial(RiceRoot.AGE);

        for (int age = 0; age <= 4; age++) {

            String textureName;

            if (age == 4) {

                textureName = "rice_supporting";

            } else {

                textureName = "rice_stage" + age;
            }

            MultiVariant variant =
                    createCropVariant(
                            blockModels,
                            textureName,
                            false
                    );

            dispatch.select(
                    age,
                    variant
            );
        }

        blockModels.blockStateOutput.accept(

                MultiVariantGenerator.dispatch(block)
                        .with(dispatch)
        );
    }



    /* ======================================================= */
    /* STORAGE BLOCK MODEL HELPER                              */
    /* ======================================================= */
    private static void createStorageBlockModel(
            BlockModelGenerators blockModels,
            Block block,
            String textureName,
            String bottomTexture
    ) {

        TextureMapping mapping = new TextureMapping()
                .put(
                        TextureSlot.SIDE,
                        updateBlockTexture(textureName + "_side")
                )
                .put(
                        TextureSlot.TOP,
                        updateBlockTexture(textureName + "_top")
                )
                .put(
                        TextureSlot.BOTTOM,
                        updateBlockTexture(bottomTexture)
                );

        Identifier model =
                ModelTemplates.CUBE_BOTTOM_TOP.create(
                        block,
                        mapping,
                        blockModels.modelOutput
                );

        var variant = BlockModelGenerators.plainVariant(model);

        /* =================================================== */
        /* DIRECTIONAL CRATES                                  */
        /* =================================================== */

        if (block instanceof CropCrateBlock) {

            blockModels.blockStateOutput.accept(
                    MultiVariantGenerator.dispatch(block)
                            .with(
                                    PropertyDispatch.initial(
                                                    CropCrateBlock.FACING
                                            )

                                            .select(
                                                    Direction.UP,
                                                    variant
                                            )

                                            .select(
                                                    Direction.DOWN,
                                                    variant.with(
                                                            BlockModelGenerators.X_ROT_180
                                                    )
                                            )

                                            .select(
                                                    Direction.NORTH,
                                                    variant.with(
                                                            BlockModelGenerators.X_ROT_90
                                                    )
                                            )

                                            .select(
                                                    Direction.SOUTH,
                                                    variant.with(
                                                            BlockModelGenerators.X_ROT_90
                                                    ).with(
                                                            BlockModelGenerators.Y_ROT_180
                                                    )
                                            )

                                            .select(
                                                    Direction.EAST,
                                                    variant.with(
                                                            BlockModelGenerators.X_ROT_90
                                                    ).with(
                                                            BlockModelGenerators.Y_ROT_90
                                                    )
                                            )

                                            .select(
                                                    Direction.WEST,
                                                    variant.with(
                                                            BlockModelGenerators.X_ROT_90
                                                    ).with(
                                                            BlockModelGenerators.Y_ROT_270
                                                    )
                                            )
                            )
            );

        } else {

            blockModels.blockStateOutput.accept(
                    MultiVariantGenerator.dispatch(
                            block,
                            variant
                    )
            );
        }

        blockModels.registerSimpleItemModel(block, model);
    }


    /* ======================================================= */
    /* WILD CROP MODEL HELPER                                  */
    /* ======================================================= */

    private static void createWildCropModel(
            BlockModelGenerators blockModels,
            Block block
    ) {

        /* BLOCK MODEL */

        Identifier model =
                ModelTemplates.CROSS.create(
                        block,
                        TextureMapping.cross(block),
                        blockModels.modelOutput
                );

        /* BLOCKSTATE */

        blockModels.blockStateOutput.accept(

                MultiVariantGenerator.dispatch(
                        block,
                        BlockModelGenerators.plainVariant(model)
                )
        );

        /* FLAT INVENTORY MODEL */

        Identifier itemModel =
                blockModels.createFlatItemModelWithBlockTexture(
                        block.asItem(),
                        block
                );

        blockModels.registerSimpleItemModel(
                block.asItem(),
                itemModel
        );
    }


    /* ======================================================= */
    /* WILD RICE MODEL HELPER                                  */
    /* ======================================================= */

    private static void createWildRiceModel(
            BlockModelGenerators blockModels,
            Block block
    ) {

        /* BOTTOM MODEL */

        MultiVariant bottom =
                createCropVariant(
                        blockModels,
                        "wild_rice_bottom",
                        false
                );

        /* TOP MODEL */

        MultiVariant top =
                createCropVariant(
                        blockModels,
                        "wild_rice_top",
                        false
                );

        /* BLOCKSTATE */

        blockModels.blockStateOutput.accept(

                MultiVariantGenerator.dispatch(block)

                        .with(
                                PropertyDispatch.initial(
                                                DoublePlantBlock.HALF
                                        )

                                        .select(
                                                DoubleBlockHalf.LOWER,
                                                bottom
                                        )

                                        .select(
                                                DoubleBlockHalf.UPPER,
                                                top
                                        )
                        )
        );

        /* FLAT INVENTORY MODEL - TOP TEXTURE */

        Identifier itemModel =
                blockModels.createFlatItemModelWithBlockTexture(
                        ModItems.WILD_RICE.get(),
                        block,
                        "_top"
                );

        blockModels.registerSimpleItemModel(
                ModItems.WILD_RICE.get(),
                itemModel
        );
    }




    /* ======================================================= */
    /* CHALK BLOCK SET HELPER                                   */
    /* ======================================================= */

    private static void createChalkBlockSet(
            BlockModelGenerators blockModels,
            ModBlocks.ChalkBlockSet set
    ) {

        blockModels.family(set.block().get())

                .stairs(set.stairs().get())

                .slab(set.slab().get())

                .wall(set.wall().get());

    }


    private void createLogWall(
            BlockModelGenerators blockModels,
            Block log,
            Block wall
    ) {

        TextureMapping texture = new TextureMapping()
                .put(
                        TextureSlot.WALL,
                        TextureMapping.getBlockTexture(log)
                );

        Identifier post = ModelTemplates.WALL_POST.create(
                wall,
                texture,
                blockModels.modelOutput
        );

        Identifier side = ModelTemplates.WALL_LOW_SIDE.create(
                wall,
                texture,
                blockModels.modelOutput
        );

        Identifier sideTall = ModelTemplates.WALL_TALL_SIDE.create(
                wall,
                texture,
                blockModels.modelOutput
        );

        Identifier inventory = ModelTemplates.WALL_INVENTORY.create(
                wall,
                texture,
                blockModels.modelOutput
        );

        blockModels.blockStateOutput.accept(
                BlockModelGenerators.createWall(
                        wall,
                        BlockModelGenerators.plainVariant(post),
                        BlockModelGenerators.plainVariant(side),
                        BlockModelGenerators.plainVariant(sideTall)
                )
        );

        blockModels.registerSimpleItemModel(
                wall,
                inventory
        );
    }



    private static void createMetalFramedGlass(
            BlockModelGenerators blockModels,
            Block glass,
            Block pane
    ) {
        // 1. Glass block - Cubo normal
        blockModels.createTrivialCube(glass);
        // 2. Texturas del panel
        TextureMapping textures = new TextureMapping()
                .put(
                        TextureSlot.PANE,
                        TextureMapping.getBlockTexture(glass)
                )
                .put(
                        TextureSlot.EDGE,
                        new Material(
                                Identifier.fromNamespaceAndPath(
                                        VanillaAdditions.MOD_ID,
                                        "block/metal_framed_glass_pane_top"
                                )
                        )
                );
        // 3. Modelos del panel
        Identifier post = ModelTemplates.STAINED_GLASS_PANE_POST
                .create(pane, textures, blockModels.modelOutput);

        Identifier side = ModelTemplates.STAINED_GLASS_PANE_SIDE
                .create(pane, textures, blockModels.modelOutput);

        Identifier sideAlt = ModelTemplates.STAINED_GLASS_PANE_SIDE_ALT
                .create(pane, textures, blockModels.modelOutput);

        Identifier noSide = ModelTemplates.STAINED_GLASS_PANE_NOSIDE
                .create(pane, textures, blockModels.modelOutput);

        Identifier noSideAlt = ModelTemplates.STAINED_GLASS_PANE_NOSIDE_ALT
                .create(pane, textures, blockModels.modelOutput);
        // 4. Blockstate - Conexiones del panel
        blockModels.blockStateOutput.accept(
                MultiPartGenerator.multiPart(pane)
                        .with(BlockModelGenerators.plainVariant(post))

                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.NORTH, true),
                                BlockModelGenerators.plainVariant(side)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.EAST, true),
                                BlockModelGenerators.plainVariant(side)
                                        .with(BlockModelGenerators.Y_ROT_90)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.SOUTH, true),
                                BlockModelGenerators.plainVariant(sideAlt)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.WEST, true),
                                BlockModelGenerators.plainVariant(sideAlt)
                                        .with(BlockModelGenerators.Y_ROT_90)
                        )

                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.NORTH, false),
                                BlockModelGenerators.plainVariant(noSide)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.EAST, false),
                                BlockModelGenerators.plainVariant(noSideAlt)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.SOUTH, false),
                                BlockModelGenerators.plainVariant(noSideAlt)
                                        .with(BlockModelGenerators.Y_ROT_90)
                        )
                        .with(
                                BlockModelGenerators.condition(BlockStateProperties.WEST, false),
                                BlockModelGenerators.plainVariant(noSide)
                                        .with(BlockModelGenerators.Y_ROT_270)
                        )
        );
        // 5. Modelo plano para el item del panel
        Identifier paneItemModel = ModelTemplates.FLAT_ITEM.create(
                ModelLocationUtils.getModelLocation(pane.asItem()),
                TextureMapping.layer0(TextureMapping.getBlockTexture(glass)),
                blockModels.modelOutput
        );
        blockModels.registerSimpleItemModel(pane, paneItemModel);
    }



    /* ======================================================= */
    /* DOUBLE HEIGHT BERRY BUSH MODEL                          */
    /* ======================================================= */

    private void createFoulBerryBush(
            BlockModelGenerators blockModels,
            Block block) {

        int maxAge = FoulBerryBushBlock.MAX_AGE;

        int doubleHeightAge =
                FoulBerryBushBlock.DOUBLE_HEIGHT_AGE;

        Identifier[] lowerModels =
                new Identifier[maxAge + 1];

        Identifier[] upperModels =
                new Identifier[maxAge + 1];

        /* =================================================== */
        /* SINGLE HEIGHT STAGES: 0, 1                          */
        /* =================================================== */

        for (int age = 0; age < doubleHeightAge; age++) {

            String suffix = "_stage" + age;

            lowerModels[age] =
                    ModelTemplates.CROSS.createWithSuffix(
                            block,
                            suffix,
                            TextureMapping.cross(
                                    TextureMapping.getBlockTexture(
                                            block,
                                            suffix
                                    )
                            ),
                            blockModels.modelOutput
                    );

            // Fallback for unused upper states.
            upperModels[age] = lowerModels[age];
        }

        /* =================================================== */
        /* DOUBLE HEIGHT STAGES: 2, 3, 4, 5                    */
        /* =================================================== */

        for (int age = doubleHeightAge; age <= maxAge; age++) {

            String bottomSuffix =
                    "_stage" + age + "_bottom";

            String topSuffix =
                    "_stage" + age + "_top";

            // Lower half model
            lowerModels[age] =
                    ModelTemplates.CROSS.createWithSuffix(
                            block,
                            bottomSuffix,
                            TextureMapping.cross(
                                    TextureMapping.getBlockTexture(
                                            block,
                                            bottomSuffix
                                    )
                            ),
                            blockModels.modelOutput
                    );

            // Upper half model
            upperModels[age] =
                    ModelTemplates.CROSS.createWithSuffix(
                            block,
                            topSuffix,
                            TextureMapping.cross(
                                    TextureMapping.getBlockTexture(
                                            block,
                                            topSuffix
                                    )
                            ),
                            blockModels.modelOutput
                    );
        }

        /* =================================================== */
        /* BLOCKSTATE GENERATION                               */
        /* =================================================== */

        blockModels.blockStateOutput.accept(

                MultiVariantGenerator.dispatch(block)

                        .with(
                                PropertyDispatch.initial(
                                                FoulBerryBushBlock.AGE,
                                                FoulBerryBushBlock.HALF
                                        )

                                        .generate((age, half) ->

                                                BlockModelGenerators.plainVariant(

                                                        half == DoubleBlockHalf.LOWER
                                                                ? lowerModels[age]
                                                                : upperModels[age]
                                                )
                                        )
                        )
        );
    }



    /* ======================================================= */
    /* FRUIT LEAVES MODEL GENERATOR */
    /* ======================================================= */
    private void createFruitLeaves(
            BlockModelGenerators blockModels,
            Block block,
            String name
    ) {

        // Custom fruit leaves model
        Identifier fruitModel =
                Identifier.fromNamespaceAndPath(
                        VanillaAdditions.MOD_ID,
                        "block/" + name
                );

        // Vanilla oak leaves model
        Identifier emptyModel =
                Identifier.fromNamespaceAndPath(
                        "minecraft",
                        "block/oak_leaves"
                );

        // Blockstate generation
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(block)
                        .with(
                                PropertyDispatch.initial(
                                                FruitLeavesBlock.FRUITING
                                        )
                                        .select(
                                                true,
                                                BlockModelGenerators.plainVariant(
                                                        fruitModel
                                                )
                                        )
                                        .select(
                                                false,
                                                BlockModelGenerators.plainVariant(
                                                        emptyModel
                                                )
                                        )
                        )
        );

        // Block item model with foliage tint
        blockModels.registerSimpleTintedItemModel(
                block,
                fruitModel,
                ItemModelUtils.constantTint(0xFF77AB2F)
        );
    }


    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        // VERTICAL SLABS
        VerticalSlabModels.generate(blockModels);


        /* ======================================================= */
        /* ======================================================= */
        /* ITEMS */
        /* ======================================================= */
        /* ======================================================= */
        itemModels.generateFlatItem(ModItems.FRIED_EGG.get(), ModelTemplates.FLAT_ITEM);


        /* ======================================================= */
        /* CROP ITEMS                                              */
        /* ======================================================= */

        /* CABBAGE */

        itemModels.generateFlatItem(
                ModItems.CABBAGE.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.CABBAGE_SEEDS.get(),
                ModelTemplates.FLAT_ITEM
        );

        /* RICE */

        itemModels.generateFlatItem(
                ModItems.RICE.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.RICE_PANICLE.get(),
                ModelTemplates.FLAT_ITEM
        );

        /* CORN */

        itemModels.generateFlatItem(
                ModItems.CORN.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.CORN_SEEDS.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.POPPED_CORN.get(),
                ModelTemplates.FLAT_ITEM
        );

        /* ONION */

        itemModels.generateFlatItem(
                ModItems.ONION.get(),
                ModelTemplates.FLAT_ITEM
        );

        /* TOMATO */
        itemModels.generateFlatItem(ModItems.TOMATO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(
                ModItems.TOMATO_SEEDS.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.ROTTEN_TOMATO.get(),
                ModelTemplates.FLAT_ITEM
        );

        /* CAULIFLOWER ITEMS */

        itemModels.generateFlatItem(
                ModItems.CAULIFLOWER.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.CAULIFLOWER_SEEDS.get(),
                ModelTemplates.FLAT_ITEM
        );



        itemModels.generateFlatItem(ModItems.RAW_LEAD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LEAD_INGOT.get(), ModelTemplates.FLAT_ITEM);




        /* ======================================================= */
        /* ======================================================= */
        /* BLOCKS */
        /* ======================================================= */
        /* ======================================================= */
        blockModels.createTrivialCube(ModBlocks.LEAD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_LEAD_ORE.get());
        blockModels.createTrivialCube(ModBlocks.RAW_LEAD_BLOCK.get());



        // PEDESTAL
        blockModels.createNonTemplateModelBlock(ModBlocks.PEDESTAL.get());





        // ========================================
        // PIZZA - BLOCKSTATES + FACING
        // ========================================
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.PIZZA.get())
                        .with(
                                PropertyDispatch.initial(PizzaBlock.BITES)
                                        .select(0, BlockModelGenerators.plainVariant(
                                                Identifier.fromNamespaceAndPath(
                                                        VanillaAdditions.MOD_ID,
                                                        "block/pizza_0"
                                                )
                                        ))
                                        .select(1, BlockModelGenerators.plainVariant(
                                                Identifier.fromNamespaceAndPath(
                                                        VanillaAdditions.MOD_ID,
                                                        "block/pizza_1"
                                                )
                                        ))
                                        .select(2, BlockModelGenerators.plainVariant(
                                                Identifier.fromNamespaceAndPath(
                                                        VanillaAdditions.MOD_ID,
                                                        "block/pizza_2"
                                                )
                                        ))
                                        .select(3, BlockModelGenerators.plainVariant(
                                                Identifier.fromNamespaceAndPath(
                                                        VanillaAdditions.MOD_ID,
                                                        "block/pizza_3"
                                                )
                                        ))
                        )
                        .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING)
        );
        // ========================================
        // PIZZA - BLOCKITEM 2D
        // ========================================
        blockModels.registerSimpleFlatItemModel(
                ModItems.PIZZA.get()
        );


        // ========================================
        // ALLOY FURNACE - BLOCKSTATE CON FACING
        // ========================================
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(
                        ModBlocks.ALLOY_FURNACE.get(),
                        BlockModelGenerators.plainVariant(
                                Identifier.fromNamespaceAndPath(
                                        VanillaAdditions.MOD_ID,
                                        "block/alloy_furnace"
                                )
                        )
                ).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING)
        );
        // ========================================
        // ALLOY FURNACE - BLOCKITEM 3D
        // ========================================

        blockModels.registerSimpleItemModel(
                ModBlocks.ALLOY_FURNACE.get(),
                Identifier.fromNamespaceAndPath(
                        VanillaAdditions.MOD_ID,
                        "block/alloy_furnace"
                )
        );



        /* ======================================================= */
        /* JADE BLOCKSET                                           */
        /* ======================================================= */
        buildingModels(blockModels, itemModels);
        itemModels.generateFlatItem(ModItems.JADE.get(), ModelTemplates.FLAT_ITEM);
        blockModels.createTrivialCube(ModBlocks.JADE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_JADE_ORE.get());

        blockModels.family(ModBlocks.JADE_BLOCK.get())
                .stairs(ModBlocks.JADE_STAIRS.get())
                .slab(ModBlocks.JADE_SLAB.get())
                .wall(ModBlocks.JADE_WALL.get());

        blockModels.family(ModBlocks.JADE_BRICKS.get())
                .stairs(ModBlocks.JADE_BRICK_STAIRS.get())
                .slab(ModBlocks.JADE_BRICK_SLAB.get())
                .wall(ModBlocks.JADE_BRICK_WALL.get());

        blockModels.family(ModBlocks.JADE_TILES.get())
                .stairs(ModBlocks.JADE_TILE_STAIRS.get())
                .slab(ModBlocks.JADE_TILE_SLAB.get())
                .wall(ModBlocks.JADE_TILE_WALL.get());









        // PENDIENTE RECOLOCAR

        itemModels.generateFlatItem(ModItems.LEAD_NUGGET.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.ALUMINIUM_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_ALUMINIUM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ALUMINIUM_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SALT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CARAMEL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COFFEE_BEANS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COFFEE_BEANS_ROASTED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COFFEE_POWDER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.BUTTER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CARAMELIZED_APPLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DARK_CHOCOLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MILK_CHOCOLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WHITE_CHOCOLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.CHOCOLATE_COOKIE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MUG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COFFEE_MUG.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GOLD_HORN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.COFFEE_CHERRY.get(), ModelTemplates.FLAT_ITEM);
        blockModels.createTrivialCube(ModBlocks.ALUMINIUM_ORE.get());
        blockModels.createTrivialCube(ModBlocks.DEEPSLATE_ALUMINIUM_ORE.get());
        blockModels.createTrivialCube(ModBlocks.RAW_ALUMINIUM_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.ALUMINIUM_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.ANDESITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.CRACKED_ANDESITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.MOSSY_ANDESITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.DIORITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.CRACKED_DIORITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.MOSSY_DIORITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.GRANITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.CRACKED_GRANITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.MOSSY_GRANITE_BRICKS.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_AMETHYST.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_RUBY.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_MORION.get());
        blockModels.createTrivialCube(ModBlocks.CHISELED_SAPPHIRE.get());
        blockModels.familyWithExistingFullBlock(ModBlocks.ANDESITE_BRICKS.get())
                .stairs(ModBlocks.ANDESITE_BRICK_STAIRS.get()).slab(ModBlocks.ANDESITE_BRICK_SLAB.get()).wall(ModBlocks.ANDESITE_BRICK_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_ANDESITE).wall(ModBlocks.POLISHED_ANDESITE_WALL.get());
        blockModels.createAxisAlignedPillarBlock(ModBlocks.ANDESITE_PILLAR.get(), TexturedModel.COLUMN.updateTexture(mapping -> mapping
                .put(TextureSlot.SIDE, updateBlockTexture("andesite_pillar_side"))
                .put(TextureSlot.END, updateBlockTexture("andesite_pillar_top"))));

        blockModels.familyWithExistingFullBlock(ModBlocks.DIORITE_BRICKS.get())
                .stairs(ModBlocks.DIORITE_BRICK_STAIRS.get()).slab(ModBlocks.DIORITE_BRICK_SLAB.get()).wall(ModBlocks.DIORITE_BRICK_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_DIORITE).wall(ModBlocks.POLISHED_DIORITE_WALL.get());
        blockModels.createAxisAlignedPillarBlock(ModBlocks.DIORITE_PILLAR.get(), TexturedModel.COLUMN.updateTexture(mapping -> mapping
                .put(TextureSlot.SIDE, updateBlockTexture("diorite_pillar_side"))
                .put(TextureSlot.END, updateBlockTexture("diorite_pillar_top"))));

        blockModels.familyWithExistingFullBlock(ModBlocks.GRANITE_BRICKS.get())
                .stairs(ModBlocks.GRANITE_BRICK_STAIRS.get()).slab(ModBlocks.GRANITE_BRICK_SLAB.get()).wall(ModBlocks.GRANITE_BRICK_WALL.get());
        blockModels.familyWithExistingFullBlock(Blocks.POLISHED_GRANITE).wall(ModBlocks.POLISHED_GRANITE_WALL.get());
        blockModels.createAxisAlignedPillarBlock(ModBlocks.GRANITE_PILLAR.get(), TexturedModel.COLUMN.updateTexture(mapping -> mapping
                .put(TextureSlot.SIDE, updateBlockTexture("granite_pillar_side"))
                .put(TextureSlot.END, updateBlockTexture("granite_pillar_top"))));

        createStorageBlockModel(blockModels, ModBlocks.COFFEE_BEAN_BAG.get(), "coffee_bean_bag", "coffee_bean_bag_bottom");

        createStorageBlockModel(blockModels, ModBlocks.COFFEE_ROAST_BAG.get(), "coffee_roast_bag", "coffee_roast_bag_bottom");

        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.CHOCOLATE_CAKE.get())
                .with(PropertyDispatch.initial(CakeBlock.BITES).generate(age -> BlockModelGenerators.plainVariant(
                        Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, "block/chocolate_cake_" + age)))));
        blockModels.registerSimpleFlatItemModel(ModItems.CHOCOLATE_CAKE.get());

        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.COFFEE_PLANT.get())
                .with(PropertyDispatch.initial(CoffeePlantBlock.AGE, CoffeePlantBlock.HALF).generate((age, half) -> {
                    String suffix = age < CoffeePlantBlock.DOUBLE_HEIGHT_AGE ? "" : (half == DoubleBlockHalf.LOWER ? "_bottom" : "_top");
                    return BlockModelGenerators.plainVariant(Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, "block/coffee_plant_stage" + age + suffix));
                })));




        // PTE RECOLOCAR
        // Geode building families, lead and alloys.
        for (String material : java.util.List.of("amethyst", "ruby", "sapphire", "morion")) {
            for (String form : java.util.List.of("bricks", "tiles")) {
                String id = material + "_" + form;
                Block base = SpecialResourcesProvider.block(id);
                blockModels.createTrivialCube(base);
                blockModels.familyWithExistingFullBlock(base)
                        .stairs(SpecialResourcesProvider.block(id + "_stairs"))
                        .slab(SpecialResourcesProvider.block(id + "_slab"))
                        .wall(SpecialResourcesProvider.block(id + "_wall"));
            }
        }
        blockModels.createTrivialCube(ModBlocks.LEAD_BLOCK.get());
        blockModels.familyWithExistingFullBlock(ModBlocks.LEAD_BLOCK.get())
                .stairs(ModBlocks.LEAD_STAIRS.get()).slab(ModBlocks.LEAD_SLAB.get());
        for (Block block : java.util.List.of(
                ModBlocks.CRACKED_TUFF_BRICKS.get(),
                ModBlocks.RAW_ROSEGOLD_BLOCK.get(),
                ModBlocks.RAW_STEEL_BLOCK.get(),
                ModBlocks.ROSEGOLD_BLOCK.get(),
                ModBlocks.STEEL_BLOCK.get())) {
            blockModels.createTrivialCube(block);
        }
        for (Item item : java.util.List.<Item>of(
                ModItems.RAW_ROSEGOLD.get(),
                ModItems.ROSEGOLD_INGOT.get(),
                ModItems.RAW_STEEL.get(),
                ModItems.STEEL_INGOT.get(),
                ModItems.CHEESE_WHEEL.get(),
                ModItems.CHEESE_WEDGE.get(),
                ModItems.KNIFE.get(),
                ModItems.RAW_TURKEY_PIECE.get(),
                ModItems.COOKED_TURKEY_PIECE.get(),
                ModItems.SQUID_BUCKET.get(),
                ModItems.GLOW_SQUID_BUCKET.get(),
                ModItems.NAUTILUS_BUCKET.get(),
                ModItems.LUTE.get(),
                ModItems.FLUTE.get(),
                ModItems.CHOCOLATE_BUCKET.get())) {
            itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
        }




















        /* ======================================================= */
        /* CROPS                                                   */
        /* ======================================================= */

        /* CABBAGE */

        createAgedCropModels(
                blockModels,
                ModBlocks.CABBAGE_CROP.get(),
                CabbageCrop.AGE,
                "cabbage_stage",
                6,
                true
        );

        /* ONION */

        createAgedCropModels(
                blockModels,
                ModBlocks.ONION_CROP.get(),
                BeetrootBlock.AGE,
                "onion_stage",
                3,
                true
        );

        /* TOMATO */

        createAgedCropModels(
                blockModels,
                ModBlocks.TOMATO_CROP.get(),
                TomatoCrop.AGE,
                "tomato_stage",
                7,
                false
        );

        /* CORN */

        createCornCropModels(
                blockModels,
                ModBlocks.CORN_CROP.get()
        );

        /* RICE - ROOT */

        createRiceRootModels(
                blockModels,
                ModBlocks.RICE_CROP.get()
        );

        /* RICE - PANICLES */

        createAgedCropModels(
                blockModels,
                ModBlocks.RICE_PANICLES.get(),
                RicePanicles.AGE,
                "rice_panicles_stage",
                3,
                false
        );

        /* CAULIFLOWER CROP */

        createAgedCropModels(
                blockModels,
                ModBlocks.CAULIFLOWER_CROP.get(),
                CauliflowerCrop.AGE,
                "cauliflower_crop_stage",
                CauliflowerCrop.MAX_AGE,
                true
        );




        /* ======================================================= */
        /* CROP CRATES                                             */
        /* ======================================================= */

        createStorageBlockModel(
                blockModels,
                ModBlocks.POTATO_CRATE.get(),
                "potato_crate",
                "crate_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.CARROT_CRATE.get(),
                "carrot_crate",
                "crate_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.BEETROOT_CRATE.get(),
                "beetroot_crate",
                "crate_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.CABBAGE_CRATE.get(),
                "cabbage_crate",
                "crate_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.ONION_CRATE.get(),
                "onion_crate",
                "crate_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.TOMATO_CRATE.get(),
                "tomato_crate",
                "crate_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.CORN_CRATE.get(),
                "corn_crate",
                "crate_bottom"
        );

        // FALTA CAULIFLOWER CRATE



        /* ======================================================= */
        /* RICE BAG                                                */
        /* ======================================================= */

        createStorageBlockModel(
                blockModels,
                ModBlocks.RICE_BAG.get(),
                "rice_bag",
                "rice_bag_bottom"
        );

        /* ======================================================= */
        /* FRUIT BLOCKS                                            */
        /* ======================================================= */

        createStorageBlockModel(
                blockModels,
                ModBlocks.APPLE_BLOCK.get(),
                "apple_block",
                "apple_block_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.GOLDEN_APPLE_BLOCK.get(),
                "golden_apple_block",
                "golden_apple_block_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.ORANGE_BLOCK.get(),
                "orange_block",
                "orange_block_bottom"
        );

        createStorageBlockModel(
                blockModels,
                ModBlocks.PEAR_BLOCK.get(),
                "pear_block",
                "pear_block_bottom"
        );




        /* ======================================================= */
        /* WILD CROPS                                              */
        /* ======================================================= */

        createWildCropModel(
                blockModels,
                ModBlocks.WILD_CARROTS.get()
        );

        createWildCropModel(
                blockModels,
                ModBlocks.WILD_POTATOES.get()
        );

        createWildCropModel(
                blockModels,
                ModBlocks.WILD_BEETROOTS.get()
        );

        createWildCropModel(
                blockModels,
                ModBlocks.WILD_CABBAGES.get()
        );

        createWildCropModel(
                blockModels,
                ModBlocks.WILD_ONIONS.get()
        );

        createWildCropModel(
                blockModels,
                ModBlocks.WILD_CORN.get()
        );

        createWildCropModel(
                blockModels,
                ModBlocks.WILD_TOMATOES.get()
        );

        /* ======================================================= */
        /* WILD RICE - DOUBLE HEIGHT                               */
        /* ======================================================= */

        createWildRiceModel(
                blockModels,
                ModBlocks.WILD_RICE.get()
        );



        /* ======================================================= */
        /* BLUE BERRY BUSH                                         */
        /* ======================================================= */

        blockModels.createCrossBlock(
                ModBlocks.BLUE_BERRY_BUSH.get(),
                BlockModelGenerators.PlantType.NOT_TINTED,
                BlueBerryBushBlock.AGE,
                0, 1, 2, 3
        );

        /* ======================================================= */
        /* FOUL BERRY BUSH                                         */
        /* ======================================================= */

        createFoulBerryBush(
                blockModels,
                ModBlocks.FOUL_BERRY_BUSH.get()
        );

        /* ======================================================= */
        /* FOUL BERRIES - ITEM                                     */
        /* ======================================================= */

        itemModels.generateFlatItem(
                ModItems.FOUL_BERRIES.get(),
                ModelTemplates.FLAT_ITEM
        );








        /* ======================================================= */
        /* NORMAL FRUITS */
        /* ======================================================= */

        itemModels.generateFlatItem(
                ModItems.PEAR.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.ORANGE.get(),
                ModelTemplates.FLAT_ITEM
        );


        /* ======================================================= */
        /* GOLDEN FRUITS */
        /* ======================================================= */

        itemModels.generateFlatItem(
                ModItems.GOLDEN_PEAR.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.GOLDEN_ORANGE.get(),
                ModelTemplates.FLAT_ITEM
        );


        /* ======================================================= */
        /* ROTTEN FRUITS */
        /* ======================================================= */

        itemModels.generateFlatItem(
                ModItems.ROTTEN_APPLE.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.ROTTEN_PEAR.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.ROTTEN_ORANGE.get(),
                ModelTemplates.FLAT_ITEM
        );

        /* ======================================================= */
        /* FRUIT LEAVES */
        /* ======================================================= */

        createFruitLeaves(
                blockModels,
                ModBlocks.APPLE_LEAVES.get(),
                "apple_leaves"
        );

        createFruitLeaves(
                blockModels,
                ModBlocks.PEAR_LEAVES.get(),
                "pear_leaves"
        );

        createFruitLeaves(
                blockModels,
                ModBlocks.ORANGE_LEAVES.get(),
                "orange_leaves"
        );



        /* ======================================================= */
        /* TALL FLOWERS                                            */
        /* ======================================================= */

        blockModels.createDoublePlantWithDefaultItem(
                ModBlocks.DAHLIA.get(),
                BlockModelGenerators.PlantType.NOT_TINTED
        );

        blockModels.createDoublePlantWithDefaultItem(
                ModBlocks.BLACK_DAHLIA.get(),
                BlockModelGenerators.PlantType.NOT_TINTED
        );










        /* ======================================================= */
        /* MOB HEADS                                               */
        /* ======================================================= */

        for (ModSkullType type : ModSkullType.values()) {

            blockModels.createHead(

                    ModMobHeads.HEADS.get(type).get(),

                    ModMobHeads.WALL_HEADS.get(type).get(),

                    type,

                    Identifier.fromNamespaceAndPath(
                            "minecraft",
                            "item/template_skull"
                    )
            );
        }






        /* ======================================================= */
        /* CHALK STICKS                                            */
        /* ======================================================= */

        /* NATURAL CHALK STICK */

        itemModels.generateFlatItem(
                ModItems.CHALK_STICK.get(),
                ModelTemplates.FLAT_ITEM
        );

        /* COLOURED CHALK STICKS */

        for (DyeColor color : DyeColor.values()) {

            itemModels.generateFlatItem(
                    ModItems.COLOURED_CHALK_STICKS.get(color).get(),
                    ModelTemplates.FLAT_ITEM
            );
        }

        /* ======================================================= */
        /* MULTIFACE CHALK MARK MODELS                             */
        /* ======================================================= */

        createChalkMarkModels(blockModels);





        /* ======================================================= */
        /* CHALK BLOCK SETS                                        */
        /* ======================================================= */

        /* NATURAL CHALK */

        createChalkBlockSet(
                blockModels,
                ModBlocks.CHALK_SET
        );

        /* NATURAL POLISHED CHALK */

        createChalkBlockSet(
                blockModels,
                ModBlocks.POLISHED_CHALK_SET
        );

        /* NATURAL CHALK TILES */

        createChalkBlockSet(
                blockModels,
                ModBlocks.CHALK_TILES_SET
        );

        /* ======================================================= */
        /* COLOURED CHALK BLOCK SETS                                */
        /* ======================================================= */

        for (DyeColor color : DyeColor.values()) {

            createChalkBlockSet(
                    blockModels,
                    ModBlocks.COLOURED_CHALK.get(color)
            );

            createChalkBlockSet(
                    blockModels,
                    ModBlocks.COLOURED_POLISHED_CHALK.get(color)
            );

            createChalkBlockSet(
                    blockModels,
                    ModBlocks.COLOURED_CHALK_TILES.get(color)
            );
        }




        /* ======================================================= */
        /* GEODES                                                  */
        /* ======================================================= */
        /* ======================================================= */
        /* RUBY MODELS                                             */
        /* ======================================================= */
        // Solid blocks
        blockModels.createTrivialCube(ModBlocks.RUBY_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.BUDDING_RUBY.get());
        // Ruby crystals
        blockModels.createCrystalCluster(ModBlocks.SMALL_RUBY_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.MEDIUM_RUBY_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.LARGE_RUBY_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.RUBY_CLUSTER.get());
        // Ruby crystals - Item Models (2D)
        itemModels.generateFlatItem(ModItems.SMALL_RUBY_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEDIUM_RUBY_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LARGE_RUBY_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY_CLUSTER.get(), ModelTemplates.FLAT_ITEM);
        // Ruby Shard
        itemModels.generateFlatItem(
                ModItems.RUBY_SHARD.get(),
                ModelTemplates.FLAT_ITEM
        );
        /* ======================================================= */
        /* MORION MODELS                                           */
        /* ======================================================= */
        // Solid blocks
        blockModels.createTrivialCube(ModBlocks.MORION_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.BUDDING_MORION.get());
        // Morion crystals
        blockModels.createCrystalCluster(ModBlocks.SMALL_MORION_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.MEDIUM_MORION_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.LARGE_MORION_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.MORION_CLUSTER.get());
        // Morion crystals - Item Models (2D)
        itemModels.generateFlatItem(ModItems.SMALL_MORION_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEDIUM_MORION_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LARGE_MORION_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MORION_CLUSTER.get(), ModelTemplates.FLAT_ITEM);
        // Morion Shard
        itemModels.generateFlatItem(
                ModItems.MORION_SHARD.get(),
                ModelTemplates.FLAT_ITEM
        );
        /* ======================================================= */
        /* SAPPHIRE MODELS                                         */
        /* ======================================================= */
        // Solid blocks
        blockModels.createTrivialCube(ModBlocks.SAPPHIRE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.BUDDING_SAPPHIRE.get());
        // Sapphire crystals
        blockModels.createCrystalCluster(ModBlocks.SMALL_SAPPHIRE_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.MEDIUM_SAPPHIRE_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.LARGE_SAPPHIRE_BUD.get());
        blockModels.createCrystalCluster(ModBlocks.SAPPHIRE_CLUSTER.get());
        // Sapphire crystals - Item Models (2D)
        itemModels.generateFlatItem(ModItems.SMALL_SAPPHIRE_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MEDIUM_SAPPHIRE_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.LARGE_SAPPHIRE_BUD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SAPPHIRE_CLUSTER.get(), ModelTemplates.FLAT_ITEM);
        // Sapphire Shard
        itemModels.generateFlatItem(
                ModItems.SAPPHIRE_SHARD.get(),
                ModelTemplates.FLAT_ITEM
        );







        /* ======================================================= */
        /* VANILLA LOG WALLS                                       */
        /* ======================================================= */

        ModBlocks.LOG_WALLS.forEach((log, wall) ->
                createLogWall(
                        blockModels,
                        log,
                        wall.get()
                )
        );

        /* ======================================================= */
        /* CONCRETE WALLS                                          */
        /* ======================================================= */

        ModBlocks.CONCRETE_WALLS.forEach((color, wall) -> {

            Block concrete = ModBlocks.getVanillaConcrete(color);

            blockModels.familyWithExistingFullBlock(concrete)
                    .wall(wall.get());
        });


        /* ======================================================= */
        /* METAL FRAMED GLASS - BLOCKS AND PANES */
        /* ======================================================= */
        // Normal
        createMetalFramedGlass(blockModels,
                ModBlocks.METAL_FRAMED_GLASS.get(),
                ModBlocks.METAL_FRAMED_GLASS_PANE.get()
        );
        // Tinted glass
        blockModels.createTrivialCube(
                ModBlocks.TINTED_METAL_FRAMED_GLASS.get()
        );
        // Coloured
        for (DyeColor color : DyeColor.values()) {
            createMetalFramedGlass(blockModels,
                    ModBlocks.COLOURED_METAL_FRAMED_GLASS.get(color).get(),
                    ModBlocks.COLOURED_METAL_FRAMED_GLASS_PANES.get(color).get()
            );
        }



        ModBlocks.COLOURED_TERRACOTTA_BRICKS.values().forEach(
                block -> blockModels.createTrivialCube(block.get())
        );

        /* ======================================================= */
        /* TERRACOTTA SHINGLES                                      */
        /* ======================================================= */
        // Uncoloured terracotta shingles
        blockModels.createTrivialCube(
                ModBlocks.TERRACOTTA_SHINGLES.get());
        // Coloured terracotta shingles
        for (DyeColor color : DyeColor.values()) {

            blockModels.createTrivialCube(
                    ModBlocks.COLOURED_TERRACOTTA_SHINGLES.get(color).get());
        }

        /* ======================================================= */
        /* VANILLA TERRACOTTA - STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL VANILLA TERRACOTTA  */
        blockModels.familyWithExistingFullBlock(Blocks.TERRACOTTA)
                .stairs(ModBlocks.TERRACOTTA_STAIRS.get())
                .slab(ModBlocks.TERRACOTTA_SLAB.get())
                .wall(ModBlocks.TERRACOTTA_WALL.get());
        /* COLOURED VANILLA TERRACOTTA STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            Block baseBlock = ModBlocks.getVanillaTerracotta(color);
            blockModels.familyWithExistingFullBlock(baseBlock)
                    .stairs(ModBlocks.VANILLA_TERRACOTTA_STAIRS.get(color).get())
                    .slab(ModBlocks.VANILLA_TERRACOTTA_SLABS.get(color).get())
                    .wall(ModBlocks.VANILLA_TERRACOTTA_WALLS.get(color).get());
        }

        /* ======================================================= */
        /* TERRACOTTA BRICKS BLOCK, STAIRS AND SLABS */
        /* ======================================================= */
        /* NORMAL TERRACOTTA BRICKS */
        blockModels.createTrivialCube(ModBlocks.TERRACOTTA_BRICKS.get());
        blockModels.familyWithExistingFullBlock(ModBlocks.TERRACOTTA_BRICKS.get())
                .stairs(ModBlocks.TERRACOTTA_BRICK_STAIRS.get())
                .slab(ModBlocks.TERRACOTTA_BRICK_SLAB.get())
                .wall(ModBlocks.TERRACOTTA_BRICK_WALL.get());
        /* COLOURED TERRACOTTA BRICKS BLOCK, STAIRS AND SLABS */
        for (DyeColor color : DyeColor.values()) {
            blockModels.familyWithExistingFullBlock(
                            ModBlocks.COLOURED_TERRACOTTA_BRICKS.get(color).get()
                    )
                    .stairs(ModBlocks.COLOURED_TERRACOTTA_BRICK_STAIRS.get(color).get())
                    .slab(ModBlocks.COLOURED_TERRACOTTA_BRICK_SLABS.get(color).get())
                    .wall(ModBlocks.COLOURED_TERRACOTTA_BRICK_WALLS.get(color).get());
        }



    }
}
