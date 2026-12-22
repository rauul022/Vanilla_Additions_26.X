package com.ragon.vanillaadditions.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import com.ragon.vanillaadditions.block.custom.VerticalSlabBlock;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.properties.SlabType;

import java.util.EnumMap;
import java.util.Map;

public final class VerticalSlabModels {
    private VerticalSlabModels() {}

    public static void generate(BlockModelGenerators models) {
        ModVerticalSlabs.entries().forEach((source, vertical) -> generate(models, source, vertical));
    }

    private static void generate(BlockModelGenerators models, SlabBlock source, VerticalSlabBlock vertical) {
        Identifier id = ModVerticalSlabs.id(source);
        Identifier parent = sourceModel(source);
        boolean grass = source == com.ragon.vanillaadditions.block.ModTerrain.Soil.GRASS.slab.get();
        Map<Direction, Identifier> halves = new EnumMap<>(Direction.class);
        for (Direction side : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
            Identifier modelId = modelId(id, "_" + side.getSerializedName());
            halves.put(side, modelId);
            models.modelOutput.accept(modelId, () -> geometry(parent, side, grass));
        }
        Identifier full = modelId(id, "_double");
        models.modelOutput.accept(full, () -> geometry(parent, null, grass));

        models.blockStateOutput.accept(MultiVariantGenerator.dispatch(vertical)
                .with(PropertyDispatch.initial(VerticalSlabBlock.FACING, SlabBlock.TYPE)
                        .generate((side, type) -> BlockModelGenerators.plainVariant(
                                type == SlabType.DOUBLE ? full : halves.get(side)))));

        /* ======================================================= */
        /* CENTERED VERTICAL SLAB INVENTORY MODEL                  */
        /* ======================================================= */

        Identifier item = modelId(id, "_inventory");

        models.modelOutput.accept(item, () -> {

            JsonObject model = geometry(parent, Direction.NORTH, grass);

            for (var entry : model.getAsJsonArray("elements")) {

                JsonObject part = entry.getAsJsonObject();

                // Center the vertical slab
                part.add("from", coordinates(0, 0, 4));
                part.add("to", coordinates(16, 16, 12));

                // Remove face culling for the inventory model
                // Inventory face UV mapping
                for (var face : part.getAsJsonObject("faces").entrySet()) {

                    JsonObject data = face.getValue().getAsJsonObject();

                    data.remove("cullface");

                    data.add("uv", switch (face.getKey()) {

                        case "west" -> uv(0, 0, 8, 16);

                        case "east" -> uv(8, 0, 16, 16);

                        case "up" -> uv(0, 0, 16, 8);

                        case "down" -> uv(0, 8, 16, 16);

                        default -> uv(0, 0, 16, 16);
                    });
                }
            }

            return model;
        });

        /* REGISTER ITEM MODEL */

        if (grass) {
            models.registerSimpleTintedItemModel(
                    vertical,
                    item,
                    new net.minecraft.client.color.item.GrassColorSource(
                            0.5F, 1.0F
                    )
            );
        } else {
            models.registerSimpleItemModel(vertical, item);
        }
    }

    private static Identifier modelId(Identifier id, String suffix) {
        return Identifier.fromNamespaceAndPath(id.getNamespace(), "block/" + id.getPath() + suffix);
    }

    private static Identifier sourceModel(SlabBlock source) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(source);
        String path = id.getPath();
        if (id.getNamespace().equals("minecraft") && path.startsWith("waxed_") && path.contains("copper")) {
            path = path.substring("waxed_".length());
        }
        return Identifier.fromNamespaceAndPath(id.getNamespace(), "block/" + path);
    }

    /** Inherit the original slab's texture slots and display transforms, replace only geometry. */
    private static JsonObject geometry(Identifier parent, Direction half, boolean grass) {
        int x0 = 0, z0 = 0, x1 = 16, z1 = 16;
        if (half != null) {
            switch (half) {
                case NORTH -> z1 = 8;
                case SOUTH -> z0 = 8;
                case WEST -> x1 = 8;
                case EAST -> x0 = 8;
                default -> throw new IllegalArgumentException("Expected horizontal direction");
            }
        }

        JsonObject model = new JsonObject();
        model.addProperty("parent", parent.toString());
        JsonObject element = new JsonObject();
        element.add("from", coordinates(x0, 0, z0));
        element.add("to", coordinates(x1, 16, z1));
        JsonObject faces = new JsonObject();
        for (Direction face : Direction.values()) {
            JsonObject data = new JsonObject();
            data.addProperty("texture", switch (face) {
                case UP -> "#top";
                case DOWN -> "#bottom";
                default -> "#side";
            });
            // Only boundary faces have cullface. The face at the centre of the
            // block must remain visible even if a neighbour exists.
            if (half == null || face != half.getOpposite()) {
                data.addProperty("cullface", face.getSerializedName());
            }
            if (grass && face == Direction.UP) data.addProperty("tintindex", 0);
            faces.add(face.getSerializedName(), data);
        }
        element.add("faces", faces);
        JsonArray elements = new JsonArray();
        elements.add(element);
        if (grass) {
            JsonObject overlay = element.deepCopy();
            JsonObject sides = overlay.getAsJsonObject("faces");
            sides.remove("up");
            sides.remove("down");
            for (String name : sides.keySet()) {
                JsonObject data = sides.getAsJsonObject(name);
                data.addProperty("texture", "#overlay");
                data.addProperty("tintindex", 0);
            }
            elements.add(overlay);
        }
        model.add("elements", elements);
        return model;
    }

    private static JsonArray uv(int u0, int v0, int u1, int v1) {

        JsonArray result = new JsonArray();

        result.add(u0);
        result.add(v0);
        result.add(u1);
        result.add(v1);

        return result;
    }

    private static JsonArray coordinates(int x, int y, int z) {
        JsonArray result = new JsonArray();
        result.add(x);
        result.add(y);
        result.add(z);
        return result;
    }
}

