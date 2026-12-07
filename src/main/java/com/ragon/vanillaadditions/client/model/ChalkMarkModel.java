package com.ragon.vanillaadditions.client.model;

import com.mojang.math.Quadrant;
import com.mojang.serialization.MapCodec;

import com.ragon.vanillaadditions.block.custom.ChalkColor;
import com.ragon.vanillaadditions.block.custom.ChalkFace;
import com.ragon.vanillaadditions.block.custom.ChalkMarkBlock;
import com.ragon.vanillaadditions.block.custom.ChalkPattern;
import com.ragon.vanillaadditions.block.entity.ChalkMarkBlockEntity;

import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ResolvableModel;
import net.minecraft.client.resources.model.sprite.Material;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

import net.neoforged.neoforge.client.model.DynamicBlockStateModel;
import net.neoforged.neoforge.client.model.block.CustomUnbakedBlockStateModel;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChalkMarkModel implements DynamicBlockStateModel {

    public static final Identifier ID =
            Identifier.fromNamespaceAndPath(
                    "vanillaadditions",
                    "chalk_mark"
            );

    /* ======================================================= */
    /* MODEL KEY                                               */
    /* ======================================================= */

    private record ModelKey(
            Direction direction,
            ChalkColor color,
            ChalkPattern pattern
    ) {}

    private record GeometryKey(
            BlockState state,
            Map<Direction, ChalkFace> faces
    ) {}

    /* ======================================================= */
    /* BAKED MODELS                                            */
    /* ======================================================= */

    private final Map<ModelKey, BlockStateModelPart> models;

    private final BlockStateModelPart fallback;

    private final int flags;

    private ChalkMarkModel(
            Map<ModelKey, BlockStateModelPart> models
    ) {

        this.models = Map.copyOf(models);

        this.fallback = models.get(

                new ModelKey(
                        Direction.DOWN,
                        ChalkColor.BLEACHED,
                        ChalkPattern.DOT
                )
        );

        int combinedFlags = 0;

        for (BlockStateModelPart model : models.values()) {

            combinedFlags |= model.materialFlags();
        }

        this.flags = combinedFlags;
    }

    /* ======================================================= */
    /* READ MODEL DATA                                         */
    /* ======================================================= */

    private Map<Direction, ChalkFace> getFaces(
            BlockAndTintGetter level,
            BlockPos pos
    ) {

        Map<Direction, ChalkFace> faces =

                level.getModelData(pos).get(
                        ChalkMarkBlockEntity.CHALK_FACES
                );

        return faces != null
                ? faces
                : Map.of();
    }

    /* ======================================================= */
    /* GEOMETRY CACHE KEY                                      */
    /* ======================================================= */

    @Override
    public Object createGeometryKey(
            BlockAndTintGetter level,
            BlockPos pos,
            BlockState state,
            RandomSource random
    ) {

        return new GeometryKey(
                state,
                getFaces(level, pos)
        );
    }

    /* ======================================================= */
    /* COLLECT ALL ACTIVE FACES                                */
    /* ======================================================= */

    @Override
    public void collectParts(
            BlockAndTintGetter level,
            BlockPos pos,
            BlockState state,
            RandomSource random,
            List<BlockStateModelPart> parts
    ) {

        Map<Direction, ChalkFace> faces =
                getFaces(level, pos);

        for (Direction direction : Direction.values()) {

            if (!ChalkMarkBlock.isFacePresent(
                    state,
                    direction
            )) {

                continue;
            }

            ChalkFace face = faces.get(direction);

            if (face == null) {
                continue;
            }

            ModelKey key = new ModelKey(

                    direction,

                    face.color(),

                    face.pattern()
            );

            BlockStateModelPart model =
                    models.get(key);

            if (model != null) {

                parts.add(model);
            }
        }
    }

    /* ======================================================= */
    /* PARTICLE MATERIAL                                       */
    /* ======================================================= */

    @Override
    public Material.Baked particleMaterial() {

        return fallback.particleMaterial();
    }

    @Override
    public Material.Baked particleMaterial(
            BlockAndTintGetter level,
            BlockPos pos,
            BlockState state
    ) {

        Map<Direction, ChalkFace> faces =
                getFaces(level, pos);

        for (Direction direction : Direction.values()) {

            if (!ChalkMarkBlock.isFacePresent(
                    state,
                    direction
            )) {
                continue;
            }

            ChalkFace face = faces.get(direction);

            if (face == null) {
                continue;
            }

            BlockStateModelPart model = models.get(

                    new ModelKey(
                            direction,
                            face.color(),
                            face.pattern()
                    )
            );

            if (model != null) {

                return model.particleMaterial();
            }
        }

        return particleMaterial();
    }

    /* ======================================================= */
    /* MATERIAL FLAGS                                          */
    /* ======================================================= */

    @Override
    public int materialFlags() {

        return flags;
    }

    @Override
    public int materialFlags(
            BlockAndTintGetter level,
            BlockPos pos,
            BlockState state
    ) {

        return flags;
    }

    /* ======================================================= */
    /* CREATE MODEL IDENTIFIER                                 */
    /* ======================================================= */

    private static Identifier modelId(
            ChalkColor color,
            ChalkPattern pattern
    ) {

        return Identifier.fromNamespaceAndPath(

                "vanillaadditions",

                "block/chalk_marks/"
                        + color.getSerializedName()
                        + "_"
                        + pattern.getSerializedName()
        );
    }

    /* ======================================================= */
    /* MODEL ROTATIONS                                         */
    /* ======================================================= */

    private static Variant createVariant(
            Direction direction,
            ChalkColor color,
            ChalkPattern pattern
    ) {

        Variant variant = new Variant(
                modelId(color, pattern)
        );

        return switch (direction) {

            // Floor
            case DOWN -> variant;

            // Ceiling
            case UP -> variant
                    .withXRot(Quadrant.R180);

            // Walls
            case SOUTH -> variant
                    .withXRot(Quadrant.R90);

            case WEST -> variant
                    .withXRot(Quadrant.R90)
                    .withYRot(Quadrant.R90);

            case NORTH -> variant
                    .withXRot(Quadrant.R90)
                    .withYRot(Quadrant.R180);

            case EAST -> variant
                    .withXRot(Quadrant.R90)
                    .withYRot(Quadrant.R270);
        };
    }

    /* ======================================================= */
    /* UNBAKED MODEL                                           */
    /* ======================================================= */

    public static class Unbaked
            implements CustomUnbakedBlockStateModel {

        public static final MapCodec<Unbaked> CODEC =
                MapCodec.unit(new Unbaked());

        @Override
        public MapCodec<? extends CustomUnbakedBlockStateModel>
        codec() {

            return CODEC;
        }

        /* =================================================== */
        /* REGISTER MODEL DEPENDENCIES                         */
        /* =================================================== */

        @Override
        public void resolveDependencies(
                ResolvableModel.Resolver resolver
        ) {

            for (ChalkColor color : ChalkColor.values()) {

                for (ChalkPattern pattern
                        : ChalkPattern.values()) {

                    resolver.markDependency(
                            modelId(color, pattern)
                    );
                }
            }
        }

        /* =================================================== */
        /* BAKE EVERY COLOR, PATTERN AND DIRECTION             */
        /* =================================================== */

        @Override
        public BlockStateModel bake(ModelBaker baker) {

            Map<ModelKey, BlockStateModelPart> models =
                    new HashMap<>();

            for (ChalkColor color : ChalkColor.values()) {

                for (ChalkPattern pattern
                        : ChalkPattern.values()) {

                    for (Direction direction
                            : Direction.values()) {

                        Variant variant = createVariant(
                                direction,
                                color,
                                pattern
                        );

                        BlockStateModelPart baked =
                                variant.bake(baker);

                        models.put(

                                new ModelKey(
                                        direction,
                                        color,
                                        pattern
                                ),

                                baked
                        );
                    }
                }
            }

            return new ChalkMarkModel(models);
        }
    }
}