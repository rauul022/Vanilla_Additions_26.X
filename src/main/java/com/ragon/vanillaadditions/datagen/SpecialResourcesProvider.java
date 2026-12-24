package com.ragon.vanillaadditions.datagen;

import com.google.gson.JsonParser;
import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/** Generates special resource shapes and component-driven models not covered by the normal model builders. */
public final class SpecialResourcesProvider implements DataProvider {
    private static final String ASSETS = "assets/vanillaadditions/";
    private static final String DATA = "data/vanillaadditions/";
    private static final Set<String> SPECIAL = Set.of("lead_bars", "lead_door", "lead_trapdoor", "glazed_terracotta", "raw_turkey", "cooked_turkey", "milk", "chocolate", "rail_crossing");
    private final Path root;
    private final List<CompletableFuture<?>> writes = new ArrayList<>();
    private final Set<String> paths = new HashSet<>();
    private CachedOutput cache;
    public SpecialResourcesProvider(PackOutput output) { root = output.getOutputFolder(); }
    @Override public String getName() { return "Vanilla Additions special models, pottery and loot"; }
    public static Block block(String id) {
        var key = Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, id);
        return BuiltInRegistries.BLOCK.getOptional(key).orElseThrow(() -> new IllegalStateException("Missing registered block: " + key));
    }
    private static boolean coral(String id) { return id.contains("_coral"); }
    private static boolean pot(String id) { return id.endsWith("_flower_pot") || id.endsWith("_decorated_pot") || id.contains("_potted_"); }
    private static boolean rail(String id) { return id.endsWith("_copper_rail") || id.equals("copper_rail") || id.equals("rail_crossing"); }
    private static final Set<String> METAL_MODELS = Set.of(
            "gold_bars",
            "gold_chain",
            "gold_door",
            "gold_trapdoor",
            "gold_lantern",
            "rosegold_bars",
            "rosegold_chain",
            "rosegold_door",
            "rosegold_trapdoor",
            "rosegold_lantern",
            "exposed_iron_block",
            "weathered_iron_block",
            "oxidized_iron_block",
            "waxed_iron_block",
            "waxed_exposed_iron_block",
            "waxed_weathered_iron_block",
            "waxed_oxidized_iron_block",
            "exposed_iron_bars",
            "weathered_iron_bars",
            "oxidized_iron_bars",
            "waxed_iron_bars",
            "waxed_exposed_iron_bars",
            "waxed_weathered_iron_bars",
            "waxed_oxidized_iron_bars",
            "exposed_iron_chain",
            "weathered_iron_chain",
            "oxidized_iron_chain",
            "waxed_iron_chain",
            "waxed_exposed_iron_chain",
            "waxed_weathered_iron_chain",
            "waxed_oxidized_iron_chain",
            "exposed_iron_door",
            "weathered_iron_door",
            "oxidized_iron_door",
            "waxed_iron_door",
            "waxed_exposed_iron_door",
            "waxed_weathered_iron_door",
            "waxed_oxidized_iron_door",
            "exposed_iron_trapdoor",
            "weathered_iron_trapdoor",
            "oxidized_iron_trapdoor",
            "waxed_iron_trapdoor",
            "waxed_exposed_iron_trapdoor",
            "waxed_weathered_iron_trapdoor",
            "waxed_oxidized_iron_trapdoor",
            "iron_grate",
            "exposed_iron_grate",
            "weathered_iron_grate",
            "oxidized_iron_grate",
            "waxed_iron_grate",
            "waxed_exposed_iron_grate",
            "waxed_weathered_iron_grate",
            "waxed_oxidized_iron_grate",
            "exposed_iron_pressure_plate",
            "weathered_iron_pressure_plate",
            "oxidized_iron_pressure_plate",
            "waxed_iron_pressure_plate",
            "waxed_exposed_iron_pressure_plate",
            "waxed_weathered_iron_pressure_plate",
            "waxed_oxidized_iron_pressure_plate",
            "copper_pressure_plate",
            "exposed_copper_pressure_plate",
            "weathered_copper_pressure_plate",
            "oxidized_copper_pressure_plate",
            "waxed_copper_pressure_plate",
            "waxed_exposed_copper_pressure_plate",
            "waxed_weathered_copper_pressure_plate",
            "waxed_oxidized_copper_pressure_plate");
    private static final List<String> IRON_CHEST_IDS = List.of(
            "iron_chest", "exposed_iron_chest", "weathered_iron_chest", "oxidized_iron_chest");

    private static boolean ironChest(String id) {
        return IRON_CHEST_IDS.contains(id.startsWith("waxed_") ? id.substring(6) : id);
    }

    private static boolean specialModel(String id) { return ironChest(id) || METAL_MODELS.contains(id) || SPECIAL.contains(id) || coral(id) || pot(id) || rail(id); }
    public static boolean handlesModel(Block block) { return ModBlocks.hasManualResources(block) && specialModel(BuiltInRegistries.BLOCK.getKey(block).getPath()); }
    public static boolean handlesModel(Item item) { return ModItems.hasManualResources(item) && specialModel(BuiltInRegistries.ITEM.getKey(item).getPath()); }
    public static boolean handlesLoot(Block block) {
        if (!ModBlocks.hasManualResources(block)) return false;
        String id = BuiltInRegistries.BLOCK.getKey(block).getPath();
        return coral(id) || pot(id) || id.equals("lead_door");
    }
    public static boolean noLoot(Block block) {
        return switch (BuiltInRegistries.BLOCK.getKey(block).getPath()) {
            case "milk", "chocolate", "raw_turkey", "cooked_turkey" -> true;
            default -> false;
        };
    }
    public static List<String> blockTags(String id) {
        if (ironChest(id)) return List.of("mineable/pickaxe", "needs_stone_tool");
        List<String> tags = new ArrayList<>();
        if (id.startsWith("bundled_")) tags.add("mineable/axe");
        if (Set.of(
                "polished_end_stone",
                "polished_end_stone_stairs",
                "polished_end_stone_slab",
                "polished_end_stone_wall",
                "polished_resin",
                "polished_resin_stairs",
                "polished_resin_slab",
                "polished_resin_wall",
                "purpur_wall",
                "prismarine_brick_wall",
                "cut_sandstone_stairs",
                "cut_sandstone_wall",
                "smooth_sandstone_wall",
                "cut_red_sandstone_stairs",
                "cut_red_sandstone_wall",
                "smooth_red_sandstone_wall",
                "smooth_quartz_wall",
                "quartz_brick_stairs",
                "quartz_brick_slab",
                "quartz_brick_wall",
                "smooth_basalt_stairs",
                "smooth_basalt_slab",
                "smooth_basalt_wall",
                "end_stone_stairs",
                "end_stone_slab",
                "end_stone_wall",
                "dark_prismarine_wall",
                "packed_mud_stairs",
                "packed_mud_slab",
                "packed_mud_wall",
                "packed_ice_stairs",
                "packed_ice_slab",
                "packed_ice_wall",
                "lapis_stairs",
                "lapis_slab",
                "lapis_wall",
                "lapis_brick_stairs",
                "lapis_brick_slab",
                "lapis_brick_wall",
                "lapis_tile_stairs",
                "lapis_tile_slab",
                "lapis_tile_wall",
                "netherrack_stairs",
                "netherrack_slab",
                "netherrack_wall",
                "polished_netherrack",
                "polished_netherrack_stairs",
                "polished_netherrack_slab",
                "polished_netherrack_wall",
                "netherrack_brick_stairs",
                "netherrack_brick_slab",
                "netherrack_brick_wall",
                "netherrack_tile_stairs",
                "netherrack_tile_slab",
                "netherrack_tile_wall",
                "netherrack_pillar",
                "cut_gold",
                "cut_gold_slab",
                "chiseled_gold",
                "gold_bars",
                "gold_chain",
                "gold_door",
                "gold_trapdoor",
                "gold_lantern",
                "cut_rosegold",
                "cut_rosegold_slab",
                "chiseled_rosegold",
                "rosegold_bars",
                "rosegold_chain",
                "rosegold_door",
                "rosegold_trapdoor",
                "rosegold_lantern",
                "exposed_iron_block",
                "weathered_iron_block",
                "oxidized_iron_block",
                "waxed_iron_block",
                "waxed_exposed_iron_block",
                "waxed_weathered_iron_block",
                "waxed_oxidized_iron_block",
                "exposed_iron_bars",
                "weathered_iron_bars",
                "oxidized_iron_bars",
                "waxed_iron_bars",
                "waxed_exposed_iron_bars",
                "waxed_weathered_iron_bars",
                "waxed_oxidized_iron_bars",
                "exposed_iron_chain",
                "weathered_iron_chain",
                "oxidized_iron_chain",
                "waxed_iron_chain",
                "waxed_exposed_iron_chain",
                "waxed_weathered_iron_chain",
                "waxed_oxidized_iron_chain",
                "exposed_iron_door",
                "weathered_iron_door",
                "oxidized_iron_door",
                "waxed_iron_door",
                "waxed_exposed_iron_door",
                "waxed_weathered_iron_door",
                "waxed_oxidized_iron_door",
                "exposed_iron_trapdoor",
                "weathered_iron_trapdoor",
                "oxidized_iron_trapdoor",
                "waxed_iron_trapdoor",
                "waxed_exposed_iron_trapdoor",
                "waxed_weathered_iron_trapdoor",
                "waxed_oxidized_iron_trapdoor",
                "iron_grate",
                "exposed_iron_grate",
                "weathered_iron_grate",
                "oxidized_iron_grate",
                "waxed_iron_grate",
                "waxed_exposed_iron_grate",
                "waxed_weathered_iron_grate",
                "waxed_oxidized_iron_grate",
                "exposed_iron_pressure_plate",
                "weathered_iron_pressure_plate",
                "oxidized_iron_pressure_plate",
                "waxed_iron_pressure_plate",
                "waxed_exposed_iron_pressure_plate",
                "waxed_weathered_iron_pressure_plate",
                "waxed_oxidized_iron_pressure_plate",
                "copper_pressure_plate",
                "exposed_copper_pressure_plate",
                "weathered_copper_pressure_plate",
                "oxidized_copper_pressure_plate",
                "waxed_copper_pressure_plate",
                "waxed_exposed_copper_pressure_plate",
                "waxed_weathered_copper_pressure_plate",
                "waxed_oxidized_copper_pressure_plate").contains(id)) tags.add("mineable/pickaxe");
        if (Set.of(
                "lapis_stairs",
                "lapis_slab",
                "lapis_wall",
                "lapis_bricks",
                "lapis_brick_stairs",
                "lapis_brick_slab",
                "lapis_brick_wall",
                "lapis_tiles",
                "lapis_tile_stairs",
                "lapis_tile_slab",
                "lapis_tile_wall",
                "exposed_iron_block",
                "weathered_iron_block",
                "oxidized_iron_block",
                "waxed_iron_block",
                "waxed_exposed_iron_block",
                "waxed_weathered_iron_block",
                "waxed_oxidized_iron_block",
                "iron_grate",
                "exposed_iron_grate",
                "weathered_iron_grate",
                "oxidized_iron_grate",
                "waxed_iron_grate",
                "waxed_exposed_iron_grate",
                "waxed_weathered_iron_grate",
                "waxed_oxidized_iron_grate",
                "copper_pressure_plate",
                "exposed_copper_pressure_plate",
                "weathered_copper_pressure_plate",
                "oxidized_copper_pressure_plate",
                "waxed_copper_pressure_plate",
                "waxed_exposed_copper_pressure_plate",
                "waxed_weathered_copper_pressure_plate",
                "waxed_oxidized_copper_pressure_plate").contains(id)) tags.add("needs_stone_tool");
        if (Set.of(
                "cut_gold",
                "cut_gold_slab",
                "chiseled_gold",
                "cut_rosegold",
                "cut_rosegold_slab",
                "chiseled_rosegold").contains(id)) tags.add("needs_iron_tool");
        if (Set.of(
                "gold_bars",
                "rosegold_bars",
                "exposed_iron_bars",
                "weathered_iron_bars",
                "oxidized_iron_bars",
                "waxed_iron_bars",
                "waxed_exposed_iron_bars",
                "waxed_weathered_iron_bars",
                "waxed_oxidized_iron_bars").contains(id)) tags.add("bars");
        if (Set.of(
                "gold_chain",
                "rosegold_chain",
                "exposed_iron_chain",
                "weathered_iron_chain",
                "oxidized_iron_chain",
                "waxed_iron_chain",
                "waxed_exposed_iron_chain",
                "waxed_weathered_iron_chain",
                "waxed_oxidized_iron_chain").contains(id)) tags.add("chains");
        if (Set.of(
                "gold_door",
                "rosegold_door",
                "exposed_iron_door",
                "weathered_iron_door",
                "oxidized_iron_door",
                "waxed_iron_door",
                "waxed_exposed_iron_door",
                "waxed_weathered_iron_door",
                "waxed_oxidized_iron_door").contains(id)) tags.add("doors");
        if (Set.of(
                "gold_trapdoor",
                "rosegold_trapdoor",
                "exposed_iron_trapdoor",
                "weathered_iron_trapdoor",
                "oxidized_iron_trapdoor",
                "waxed_iron_trapdoor",
                "waxed_exposed_iron_trapdoor",
                "waxed_weathered_iron_trapdoor",
                "waxed_oxidized_iron_trapdoor").contains(id)) tags.add("trapdoors");
        if (Set.of(
                "gold_lantern",
                "rosegold_lantern").contains(id)) tags.add("lanterns");
        if (Set.of(
                "exposed_iron_block",
                "weathered_iron_block",
                "oxidized_iron_block",
                "waxed_iron_block",
                "waxed_exposed_iron_block",
                "waxed_weathered_iron_block",
                "waxed_oxidized_iron_block").contains(id)) tags.add("beacon_base_blocks");
        if (Set.of(
                "exposed_iron_pressure_plate",
                "weathered_iron_pressure_plate",
                "oxidized_iron_pressure_plate",
                "waxed_iron_pressure_plate",
                "waxed_exposed_iron_pressure_plate",
                "waxed_weathered_iron_pressure_plate",
                "waxed_oxidized_iron_pressure_plate",
                "copper_pressure_plate",
                "exposed_copper_pressure_plate",
                "weathered_copper_pressure_plate",
                "oxidized_copper_pressure_plate",
                "waxed_copper_pressure_plate",
                "waxed_exposed_copper_pressure_plate",
                "waxed_weathered_copper_pressure_plate",
                "waxed_oxidized_copper_pressure_plate").contains(id)) tags.add("pressure_plates");

        if (id.endsWith("_slab")) tags.add("slabs");
        if (id.endsWith("_stairs")) tags.add("stairs");
        if (id.endsWith("_wall")) tags.add("walls");
        if (id.equals("lead_door")) tags.add("doors");
        if (id.equals("lead_trapdoor")) tags.add("trapdoors");
        if (rail(id)) tags.add("rails");
        if (id.endsWith("_flower_pot") || id.contains("_potted_")) tags.add("flower_pots");
        if (coral(id)) {
            boolean live = !id.startsWith("dead_");
            if (id.endsWith("_coral_block") && live) tags.add("coral_blocks");
            if (id.endsWith("_coral_wall_fan") && live) tags.add("wall_corals");
            if (id.endsWith("_coral_fan")) tags.add("coral_fans");
            if (id.endsWith("_coral") && live) tags.add("coral_plants");
            if (live && (id.endsWith("_coral") || id.endsWith("_coral_fan"))) tags.add("corals");
        }
        if (id.contains("_bricks") || id.contains("_tiles") || id.startsWith("lead_")
                || id.endsWith("_coral_block") || rail(id) || id.equals("glazed_terracotta")
                || id.equals("raw_rosegold_block") || id.equals("rosegold_block") || id.equals("raw_steel_block") || id.equals("steel_block")) tags.add("mineable/pickaxe");
        return tags;
    }
    public static List<String> itemTags(String id) {
        return blockTags(id).stream().filter(s -> Set.of("slabs","stairs","walls","doors","trapdoors","rails","bars","chains","lanterns").contains(s)).toList();
    }
    @Override public CompletableFuture<?> run(CachedOutput cache) {
        this.cache = cache;
        writes.clear(); paths.clear();
        singleModels(); singleLoot(); metalModels();
        for (String type : ModBlocks.CORAL_NAMES) { coralModels(type); coralLoot(type); }
        for (String id : List.of("copper_rail","exposed_copper_rail","weathered_copper_rail","oxidized_copper_rail")) railModels(id);
        for (DyeColor color : DyeColor.values()) {
            coloredPotModels(color.getName()); coloredPotLoot(color.getName());
        }
        for (var potted : ModBlocks.POTTED) {
            String color = potted.color().getName();
            String id = BuiltInRegistries.BLOCK.getKey(potted.block().get()).getPath();
            String plant = BuiltInRegistries.BLOCK.getKey(potted.plant()).toString();
            pottedModels(id, color, id.substring(color.length()+1));
            pottedLoot(id, color, plant);
        }
        for (String variant : List.of("blue","brown","cyan","yellow")) {
            emit(ASSETS + "models/item/axolotl_bucket_" + variant + ".json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:item/axolotl_bucket_@ID@\"}}", "@ID@", variant);
        }
        gilded();
        emit(DATA + "recipe/pot_dye.json", "{\"type\":\"vanillaadditions:pot_dye\"}");
        return CompletableFuture.allOf(writes.toArray(CompletableFuture[]::new));
    }
    /** Write via Minecraft's hash cache. Reject duplicate paths instead of silently overriding. */
    private void emit(String path, String json, String... substitutions) {
        for (int i=0;i<substitutions.length;i+=2) {
            path=path.replace(substitutions[i], substitutions[i+1]);
            json=json.replace(substitutions[i], substitutions[i+1]);
        }
        if (!paths.add(path)) throw new IllegalStateException("Duplicate datagen path: " + path);
        writes.add(DataProvider.saveStable(cache, JsonParser.parseString(json), root.resolve(path)));
    }

    // Waxed variants have separate states and drops but share the unwaxed models.
    private void chestUnlock(String recipe, String ingredient) {
        emit(DATA + "advancement/recipes/decorations/" + recipe + ".json", """
                {"parent":"minecraft:recipes/root","criteria":{
                  "has_material":{"trigger":"minecraft:inventory_changed","conditions":{"items":[{"items":"@ITEM@"}]}},
                  "has_the_recipe":{"trigger":"minecraft:recipe_unlocked","conditions":{"recipes":"vanillaadditions:@ID@"}}},
                 "requirements":[["has_the_recipe","has_material"]],
                 "rewards":{"recipes":["vanillaadditions:@ID@"]}}
                """, "@ID@", recipe, "@ITEM@", ingredient);
    }

    private void ironChests() {
        for (String base : IRON_CHEST_IDS) {
            String particle = base.equals("iron_chest") ? "minecraft:block/iron_block"
                    : "vanillaadditions:block/" + base.replace("_chest", "_block");
            emit(ASSETS + "models/block/" + base + ".json", """
                    {"textures":{"particle":"@P@"}}
                    """, "@P@", particle);
            emit(ASSETS + "models/item/" + base + ".json", """
                    {"parent":"minecraft:item/template_chest","textures":{"particle":"@P@"}}
                    """, "@P@", particle);
            for (String id : List.of(base, "waxed_" + base)) {
                emit(ASSETS + "blockstates/" + id + ".json", """
                        {"variants":{"":{"model":"vanillaadditions:block/@BASE@"}}}
                        """, "@BASE@", base);
                emit(ASSETS + "items/" + id + ".json", """
                        {"model":{"type":"minecraft:special","base":"vanillaadditions:item/@BASE@",
                        "model":{"type":"minecraft:chest","texture":"vanillaadditions:@BASE@"}}}
                        """, "@BASE@", base);
            }
            String recipe = "waxed_" + base + "_from_honeycomb";
            chestUnlock(recipe, "vanillaadditions:" + base);
            emit(DATA + "recipe/" + recipe + ".json", """
                    {"type":"minecraft:crafting_shapeless","category":"building","group":"waxed_iron_chest",
                     "ingredients":["vanillaadditions:@BASE@","minecraft:honeycomb"],
                     "result":{"id":"vanillaadditions:waxed_@BASE@"}}
                    """, "@BASE@", base);
        }
        chestUnlock("iron_chest", "minecraft:iron_ingot");
        emit(DATA + "recipe/iron_chest.json", """
                {"type":"minecraft:crafting_shaped","pattern":["###","#X#","###"],
                 "key":{"#":"minecraft:iron_ingot","X":"minecraft:chest"},
                 "result":{"id":"vanillaadditions:iron_chest"}}
                """);
    }

    private void metalModels() {
        ironChests();
        for (String id : List.of(
                "gold_bars",
                "rosegold_bars",
                "exposed_iron_bars",
                "weathered_iron_bars",
                "oxidized_iron_bars",
                "waxed_iron_bars",
                "waxed_exposed_iron_bars",
                "waxed_weathered_iron_bars",
                "waxed_oxidized_iron_bars")) metalModel(id, "bars");
        for (String id : List.of(
                "gold_chain",
                "rosegold_chain",
                "exposed_iron_chain",
                "weathered_iron_chain",
                "oxidized_iron_chain",
                "waxed_iron_chain",
                "waxed_exposed_iron_chain",
                "waxed_weathered_iron_chain",
                "waxed_oxidized_iron_chain")) metalModel(id, "chain");
        for (String id : List.of(
                "gold_door",
                "rosegold_door",
                "exposed_iron_door",
                "weathered_iron_door",
                "oxidized_iron_door",
                "waxed_iron_door",
                "waxed_exposed_iron_door",
                "waxed_weathered_iron_door",
                "waxed_oxidized_iron_door")) metalModel(id, "door");
        for (String id : List.of(
                "gold_trapdoor",
                "rosegold_trapdoor",
                "exposed_iron_trapdoor",
                "weathered_iron_trapdoor",
                "oxidized_iron_trapdoor",
                "waxed_iron_trapdoor",
                "waxed_exposed_iron_trapdoor",
                "waxed_weathered_iron_trapdoor",
                "waxed_oxidized_iron_trapdoor")) metalModel(id, "trapdoor");
        for (String id : List.of(
                "iron_grate",
                "exposed_iron_grate",
                "weathered_iron_grate",
                "oxidized_iron_grate",
                "waxed_iron_grate",
                "waxed_exposed_iron_grate",
                "waxed_weathered_iron_grate",
                "waxed_oxidized_iron_grate")) metalModel(id, "grate");
        for (String id : List.of(
                "exposed_iron_block",
                "weathered_iron_block",
                "oxidized_iron_block",
                "waxed_iron_block",
                "waxed_exposed_iron_block",
                "waxed_weathered_iron_block",
                "waxed_oxidized_iron_block")) metalModel(id, "block");
        for (String id : List.of(
                "gold_lantern",
                "rosegold_lantern")) metalModel(id, "lantern");
        for (String id : List.of(
                "exposed_iron_pressure_plate",
                "weathered_iron_pressure_plate",
                "oxidized_iron_pressure_plate",
                "waxed_iron_pressure_plate",
                "waxed_exposed_iron_pressure_plate",
                "waxed_weathered_iron_pressure_plate",
                "waxed_oxidized_iron_pressure_plate",
                "copper_pressure_plate",
                "exposed_copper_pressure_plate",
                "weathered_copper_pressure_plate",
                "oxidized_copper_pressure_plate",
                "waxed_copper_pressure_plate",
                "waxed_exposed_copper_pressure_plate",
                "waxed_weathered_copper_pressure_plate",
                "waxed_oxidized_copper_pressure_plate")) metalModel(id, "pressure_plate");
    }

    private void metalModel(String id, String kind) {
        boolean waxed = id.startsWith("waxed_");
        String base = waxed ? id.substring(6) : id;
        String modelNamespace = "vanillaadditions:";
        if (waxed && base.startsWith("iron_") && !base.equals("iron_grate")) {
            modelNamespace = "minecraft:";
            if (base.equals("iron_pressure_plate")) base = "heavy_weighted_pressure_plate";
        }
        String plate = "minecraft:block/iron_block";
        if (base.endsWith("_pressure_plate")) {
            String metal = base.substring(0, base.length() - "_pressure_plate".length());
            if (metal.endsWith("copper")) plate = "minecraft:block/" + (metal.equals("copper") ? "copper_block" : metal);
            else if (!metal.equals("iron")) plate = "vanillaadditions:block/" + metal + "_block";
        }
        switch (kind) {
            case "bars" -> {
                emit(ASSETS + "blockstates/@ID@.json", "{\"multipart\":[{\"apply\":{\"model\":\"@NS@block/@BASE@_post_ends\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_post\"},\"when\":{\"east\":\"false\",\"north\":\"false\",\"south\":\"false\",\"west\":\"false\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_cap\"},\"when\":{\"east\":\"false\",\"north\":\"true\",\"south\":\"false\",\"west\":\"false\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_cap\",\"y\":90},\"when\":{\"east\":\"true\",\"north\":\"false\",\"south\":\"false\",\"west\":\"false\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_cap_alt\"},\"when\":{\"east\":\"false\",\"north\":\"false\",\"south\":\"true\",\"west\":\"false\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_cap_alt\",\"y\":90},\"when\":{\"east\":\"false\",\"north\":\"false\",\"south\":\"false\",\"west\":\"true\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_side\"},\"when\":{\"north\":\"true\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_side\",\"y\":90},\"when\":{\"east\":\"true\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_side_alt\"},\"when\":{\"south\":\"true\"}},{\"apply\":{\"model\":\"@NS@block/@BASE@_side_alt\",\"y\":90},\"when\":{\"west\":\"true\"}}]}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                emit(ASSETS + "items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"@NS@item/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                if (!waxed) {
                    emit(ASSETS + "models/block/@BASE@_cap.json", "{\"parent\":\"minecraft:block/template_bars_cap\",\"textures\":{\"bars\":\"@NS@block/@BASE@\",\"edge\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_cap_alt.json", "{\"parent\":\"minecraft:block/template_bars_cap_alt\",\"textures\":{\"bars\":\"@NS@block/@BASE@\",\"edge\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_post.json", "{\"parent\":\"minecraft:block/template_bars_post\",\"textures\":{\"bars\":\"@NS@block/@BASE@\",\"edge\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_post_ends.json", "{\"parent\":\"minecraft:block/template_bars_post_ends\",\"textures\":{\"bars\":\"@NS@block/@BASE@\",\"edge\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_side.json", "{\"parent\":\"minecraft:block/template_bars_side\",\"textures\":{\"bars\":\"@NS@block/@BASE@\",\"edge\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_side_alt.json", "{\"parent\":\"minecraft:block/template_bars_side_alt\",\"textures\":{\"bars\":\"@NS@block/@BASE@\",\"edge\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/item/@BASE@.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                }
            }
            case "chain" -> {
                emit(ASSETS + "blockstates/@ID@.json", "{\"variants\":{\"axis=x\":{\"model\":\"@NS@block/@BASE@\",\"x\":90,\"y\":90},\"axis=y\":{\"model\":\"@NS@block/@BASE@\"},\"axis=z\":{\"model\":\"@NS@block/@BASE@\",\"x\":90}}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                emit(ASSETS + "items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"@NS@item/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                if (!waxed) {
                    emit(ASSETS + "models/block/@BASE@.json", "{\"parent\":\"minecraft:block/template_chain\",\"textures\":{\"texture\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/item/@BASE@.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"@NS@item/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                }
            }
            case "door" -> {
                emit(ASSETS + "blockstates/@ID@.json", "{\"variants\":{\"facing=east,half=lower,hinge=left,open=false\":{\"model\":\"@NS@block/@BASE@_bottom_left\"},\"facing=east,half=lower,hinge=left,open=true\":{\"model\":\"@NS@block/@BASE@_bottom_left_open\",\"y\":90},\"facing=east,half=lower,hinge=right,open=false\":{\"model\":\"@NS@block/@BASE@_bottom_right\"},\"facing=east,half=lower,hinge=right,open=true\":{\"model\":\"@NS@block/@BASE@_bottom_right_open\",\"y\":270},\"facing=east,half=upper,hinge=left,open=false\":{\"model\":\"@NS@block/@BASE@_top_left\"},\"facing=east,half=upper,hinge=left,open=true\":{\"model\":\"@NS@block/@BASE@_top_left_open\",\"y\":90},\"facing=east,half=upper,hinge=right,open=false\":{\"model\":\"@NS@block/@BASE@_top_right\"},\"facing=east,half=upper,hinge=right,open=true\":{\"model\":\"@NS@block/@BASE@_top_right_open\",\"y\":270},\"facing=north,half=lower,hinge=left,open=false\":{\"model\":\"@NS@block/@BASE@_bottom_left\",\"y\":270},\"facing=north,half=lower,hinge=left,open=true\":{\"model\":\"@NS@block/@BASE@_bottom_left_open\"},\"facing=north,half=lower,hinge=right,open=false\":{\"model\":\"@NS@block/@BASE@_bottom_right\",\"y\":270},\"facing=north,half=lower,hinge=right,open=true\":{\"model\":\"@NS@block/@BASE@_bottom_right_open\",\"y\":180},\"facing=north,half=upper,hinge=left,open=false\":{\"model\":\"@NS@block/@BASE@_top_left\",\"y\":270},\"facing=north,half=upper,hinge=left,open=true\":{\"model\":\"@NS@block/@BASE@_top_left_open\"},\"facing=north,half=upper,hinge=right,open=false\":{\"model\":\"@NS@block/@BASE@_top_right\",\"y\":270},\"facing=north,half=upper,hinge=right,open=true\":{\"model\":\"@NS@block/@BASE@_top_right_open\",\"y\":180},\"facing=south,half=lower,hinge=left,open=false\":{\"model\":\"@NS@block/@BASE@_bottom_left\",\"y\":90},\"facing=south,half=lower,hinge=left,open=true\":{\"model\":\"@NS@block/@BASE@_bottom_left_open\",\"y\":180},\"facing=south,half=lower,hinge=right,open=false\":{\"model\":\"@NS@block/@BASE@_bottom_right\",\"y\":90},\"facing=south,half=lower,hinge=right,open=true\":{\"model\":\"@NS@block/@BASE@_bottom_right_open\"},\"facing=south,half=upper,hinge=left,open=false\":{\"model\":\"@NS@block/@BASE@_top_left\",\"y\":90},\"facing=south,half=upper,hinge=left,open=true\":{\"model\":\"@NS@block/@BASE@_top_left_open\",\"y\":180},\"facing=south,half=upper,hinge=right,open=false\":{\"model\":\"@NS@block/@BASE@_top_right\",\"y\":90},\"facing=south,half=upper,hinge=right,open=true\":{\"model\":\"@NS@block/@BASE@_top_right_open\"},\"facing=west,half=lower,hinge=left,open=false\":{\"model\":\"@NS@block/@BASE@_bottom_left\",\"y\":180},\"facing=west,half=lower,hinge=left,open=true\":{\"model\":\"@NS@block/@BASE@_bottom_left_open\",\"y\":270},\"facing=west,half=lower,hinge=right,open=false\":{\"model\":\"@NS@block/@BASE@_bottom_right\",\"y\":180},\"facing=west,half=lower,hinge=right,open=true\":{\"model\":\"@NS@block/@BASE@_bottom_right_open\",\"y\":90},\"facing=west,half=upper,hinge=left,open=false\":{\"model\":\"@NS@block/@BASE@_top_left\",\"y\":180},\"facing=west,half=upper,hinge=left,open=true\":{\"model\":\"@NS@block/@BASE@_top_left_open\",\"y\":270},\"facing=west,half=upper,hinge=right,open=false\":{\"model\":\"@NS@block/@BASE@_top_right\",\"y\":180},\"facing=west,half=upper,hinge=right,open=true\":{\"model\":\"@NS@block/@BASE@_top_right_open\",\"y\":90}}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                emit(ASSETS + "items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"@NS@item/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                if (!waxed) {
                    emit(ASSETS + "models/block/@BASE@_bottom_left.json", "{\"parent\":\"minecraft:block/door_bottom_left\",\"textures\":{\"top\":\"@NS@block/@BASE@_top\",\"bottom\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_bottom_left_open.json", "{\"parent\":\"minecraft:block/door_bottom_left_open\",\"textures\":{\"top\":\"@NS@block/@BASE@_top\",\"bottom\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_bottom_right.json", "{\"parent\":\"minecraft:block/door_bottom_right\",\"textures\":{\"top\":\"@NS@block/@BASE@_top\",\"bottom\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_bottom_right_open.json", "{\"parent\":\"minecraft:block/door_bottom_right_open\",\"textures\":{\"top\":\"@NS@block/@BASE@_top\",\"bottom\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_top_left.json", "{\"parent\":\"minecraft:block/door_top_left\",\"textures\":{\"top\":\"@NS@block/@BASE@_top\",\"bottom\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_top_left_open.json", "{\"parent\":\"minecraft:block/door_top_left_open\",\"textures\":{\"top\":\"@NS@block/@BASE@_top\",\"bottom\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_top_right.json", "{\"parent\":\"minecraft:block/door_top_right\",\"textures\":{\"top\":\"@NS@block/@BASE@_top\",\"bottom\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_top_right_open.json", "{\"parent\":\"minecraft:block/door_top_right_open\",\"textures\":{\"top\":\"@NS@block/@BASE@_top\",\"bottom\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/item/@BASE@.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"@NS@item/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                }
            }
            case "trapdoor" -> {
                emit(ASSETS + "blockstates/@ID@.json", "{\"variants\":{\"facing=east,half=bottom,open=false\":{\"model\":\"@NS@block/@BASE@_bottom\"},\"facing=east,half=bottom,open=true\":{\"model\":\"@NS@block/@BASE@_open\",\"y\":90},\"facing=east,half=top,open=false\":{\"model\":\"@NS@block/@BASE@_top\"},\"facing=east,half=top,open=true\":{\"model\":\"@NS@block/@BASE@_open\",\"y\":90},\"facing=north,half=bottom,open=false\":{\"model\":\"@NS@block/@BASE@_bottom\"},\"facing=north,half=bottom,open=true\":{\"model\":\"@NS@block/@BASE@_open\"},\"facing=north,half=top,open=false\":{\"model\":\"@NS@block/@BASE@_top\"},\"facing=north,half=top,open=true\":{\"model\":\"@NS@block/@BASE@_open\"},\"facing=south,half=bottom,open=false\":{\"model\":\"@NS@block/@BASE@_bottom\"},\"facing=south,half=bottom,open=true\":{\"model\":\"@NS@block/@BASE@_open\",\"y\":180},\"facing=south,half=top,open=false\":{\"model\":\"@NS@block/@BASE@_top\"},\"facing=south,half=top,open=true\":{\"model\":\"@NS@block/@BASE@_open\",\"y\":180},\"facing=west,half=bottom,open=false\":{\"model\":\"@NS@block/@BASE@_bottom\"},\"facing=west,half=bottom,open=true\":{\"model\":\"@NS@block/@BASE@_open\",\"y\":270},\"facing=west,half=top,open=false\":{\"model\":\"@NS@block/@BASE@_top\"},\"facing=west,half=top,open=true\":{\"model\":\"@NS@block/@BASE@_open\",\"y\":270}}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                emit(ASSETS + "items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"@NS@block/@BASE@_bottom\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                if (!waxed) {
                    emit(ASSETS + "models/block/@BASE@_bottom.json", "{\"parent\":\"minecraft:block/template_trapdoor_bottom\",\"textures\":{\"texture\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_top.json", "{\"parent\":\"minecraft:block/template_trapdoor_top\",\"textures\":{\"texture\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_open.json", "{\"parent\":\"minecraft:block/template_trapdoor_open\",\"textures\":{\"texture\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                }
            }
            case "grate" -> {
                emit(ASSETS + "blockstates/@ID@.json", "{\"variants\":{\"\":{\"model\":\"@NS@block/@BASE@\"}}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                emit(ASSETS + "items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                if (!waxed) {
                    emit(ASSETS + "models/block/@BASE@.json", "{\"parent\":\"minecraft:block/cube_all\",\"textures\":{\"all\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                }
            }
            case "block" -> {
                emit(ASSETS + "blockstates/@ID@.json", "{\"variants\":{\"\":{\"model\":\"@NS@block/@BASE@\"}}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                emit(ASSETS + "items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                if (!waxed) {
                    emit(ASSETS + "models/block/@BASE@.json", "{\"parent\":\"minecraft:block/cube_all\",\"textures\":{\"all\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                }
            }
            case "lantern" -> {
                emit(ASSETS + "blockstates/@ID@.json", "{\"variants\":{\"hanging=false\":{\"model\":\"@NS@block/@BASE@\"},\"hanging=true\":{\"model\":\"@NS@block/@BASE@_hanging\"}}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                emit(ASSETS + "items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"@NS@item/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                if (!waxed) {
                    emit(ASSETS + "models/block/@BASE@.json", "{\"parent\":\"minecraft:block/template_lantern\",\"textures\":{\"lantern\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_hanging.json", "{\"parent\":\"minecraft:block/template_hanging_lantern\",\"textures\":{\"lantern\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/item/@BASE@.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"@NS@item/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                }
            }
            case "pressure_plate" -> {
                emit(ASSETS + "blockstates/@ID@.json", "{\"variants\":{\"power=0\":{\"model\":\"@NS@block/@BASE@\"},\"power=1\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=10\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=11\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=12\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=13\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=14\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=15\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=2\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=3\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=4\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=5\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=6\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=7\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=8\":{\"model\":\"@NS@block/@BASE@_down\"},\"power=9\":{\"model\":\"@NS@block/@BASE@_down\"}}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                emit(ASSETS + "items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"@NS@block/@BASE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                if (!waxed) {
                    emit(ASSETS + "models/block/@BASE@.json", "{\"parent\":\"minecraft:block/pressure_plate_up\",\"textures\":{\"texture\":\"@PLATE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                    emit(ASSETS + "models/block/@BASE@_down.json", "{\"parent\":\"minecraft:block/pressure_plate_down\",\"textures\":{\"texture\":\"@PLATE@\"}}", "@NS@", modelNamespace, "@ID@", id, "@BASE@", base, "@PLATE@", plate);
                }
            }
            default -> throw new IllegalArgumentException(kind);
        }
    }

    private void singleModels() {
        emit("assets/vanillaadditions/blockstates/chocolate.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/chocolate\"}}}");
        emit("assets/vanillaadditions/blockstates/cooked_turkey.json", "{\"variants\":{\"bites=0,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey\",\"y\":0},\"bites=1,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage1\",\"y\":0},\"bites=2,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage2\",\"y\":0},\"bites=3,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage3\",\"y\":0},\"bites=4,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage4\",\"y\":0},\"bites=0,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey\",\"y\":90},\"bites=1,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage1\",\"y\":90},\"bites=2,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage2\",\"y\":90},\"bites=3,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage3\",\"y\":90},\"bites=4,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage4\",\"y\":90},\"bites=0,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey\",\"y\":180},\"bites=1,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage1\",\"y\":180},\"bites=2,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage2\",\"y\":180},\"bites=3,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage3\",\"y\":180},\"bites=4,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage4\",\"y\":180},\"bites=0,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey\",\"y\":270},\"bites=1,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage1\",\"y\":270},\"bites=2,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage2\",\"y\":270},\"bites=3,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage3\",\"y\":270},\"bites=4,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage4\",\"y\":270}}}");
        emit("assets/vanillaadditions/blockstates/glazed_terracotta.json", "{\"variants\":{\"facing=south\":{\"model\":\"vanillaadditions:block/glazed_terracotta\",\"y\":0},\"facing=west\":{\"model\":\"vanillaadditions:block/glazed_terracotta\",\"y\":90},\"facing=north\":{\"model\":\"vanillaadditions:block/glazed_terracotta\",\"y\":180},\"facing=east\":{\"model\":\"vanillaadditions:block/glazed_terracotta\",\"y\":270}}}");
        emit("assets/vanillaadditions/blockstates/lead_bars.json", "{\"multipart\":[{\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_post_ends\"}},{\"when\":{\"north\":\"false\",\"east\":\"false\",\"south\":\"false\",\"west\":\"false\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_post\"}},{\"when\":{\"north\":\"true\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_side\",\"y\":0}},{\"when\":{\"east\":\"true\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_side\",\"y\":90}},{\"when\":{\"south\":\"true\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_side\",\"y\":180}},{\"when\":{\"west\":\"true\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_side\",\"y\":270}}]}");
        emit("assets/vanillaadditions/blockstates/lead_door.json", "{\"variants\":{\"facing=east,half=lower,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left\",\"y\":0},\"facing=south,half=lower,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left\",\"y\":90},\"facing=west,half=lower,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left\",\"y\":180},\"facing=north,half=lower,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left\",\"y\":270},\"facing=east,half=lower,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left_open\",\"y\":0},\"facing=south,half=lower,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left_open\",\"y\":90},\"facing=west,half=lower,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left_open\",\"y\":180},\"facing=north,half=lower,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left_open\",\"y\":270},\"facing=east,half=lower,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right\",\"y\":0},\"facing=south,half=lower,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right\",\"y\":90},\"facing=west,half=lower,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right\",\"y\":180},\"facing=north,half=lower,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right\",\"y\":270},\"facing=east,half=lower,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right_open\",\"y\":0},\"facing=south,half=lower,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right_open\",\"y\":90},\"facing=west,half=lower,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right_open\",\"y\":180},\"facing=north,half=lower,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right_open\",\"y\":270},\"facing=east,half=upper,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_left\",\"y\":0},\"facing=south,half=upper,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_left\",\"y\":90},\"facing=west,half=upper,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_left\",\"y\":180},\"facing=north,half=upper,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_left\",\"y\":270},\"facing=east,half=upper,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_left_open\",\"y\":0},\"facing=south,half=upper,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_left_open\",\"y\":90},\"facing=west,half=upper,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_left_open\",\"y\":180},\"facing=north,half=upper,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_left_open\",\"y\":270},\"facing=east,half=upper,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_right\",\"y\":0},\"facing=south,half=upper,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_right\",\"y\":90},\"facing=west,half=upper,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_right\",\"y\":180},\"facing=north,half=upper,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_right\",\"y\":270},\"facing=east,half=upper,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_right_open\",\"y\":0},\"facing=south,half=upper,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_right_open\",\"y\":90},\"facing=west,half=upper,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_right_open\",\"y\":180},\"facing=north,half=upper,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_right_open\",\"y\":270}}}");
        emit("assets/vanillaadditions/blockstates/lead_trapdoor.json", "{\"variants\":{\"facing=north,half=bottom,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\",\"y\":0},\"facing=east,half=bottom,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\",\"y\":90},\"facing=south,half=bottom,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\",\"y\":180},\"facing=west,half=bottom,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\",\"y\":270},\"facing=north,half=bottom,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":0},\"facing=east,half=bottom,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":90},\"facing=south,half=bottom,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":180},\"facing=west,half=bottom,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":270},\"facing=north,half=top,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_top\",\"y\":0},\"facing=east,half=top,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_top\",\"y\":90},\"facing=south,half=top,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_top\",\"y\":180},\"facing=west,half=top,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_top\",\"y\":270},\"facing=north,half=top,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":0},\"facing=east,half=top,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":90},\"facing=south,half=top,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":180},\"facing=west,half=top,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":270}}}");
        emit("assets/vanillaadditions/blockstates/milk.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/milk\"}}}");
        emit(
                ASSETS + "blockstates/rail_crossing.json",
                """
                {
                  "variants": {
                    "powered=false,shape=north_south": {
                      "model": "vanillaadditions:block/rail_crossing"
                    },
                    "powered=false,shape=east_west": {
                      "model": "vanillaadditions:block/rail_crossing",
                      "y": 90
                    },
                    "powered=true,shape=north_south": {
                      "model": "vanillaadditions:block/rail_crossing_on",
                      "y": 90
                    },
                    "powered=true,shape=east_west": {
                      "model": "vanillaadditions:block/rail_crossing_on"
                    }
                  }
                }
                """
        );
        emit("assets/vanillaadditions/blockstates/raw_turkey.json", "{\"variants\":{\"bites=0,facing=north\":{\"model\":\"vanillaadditions:block/raw_turkey\",\"y\":0},\"bites=1,facing=north\":{\"model\":\"vanillaadditions:block/raw_turkey_stage1\",\"y\":0},\"bites=2,facing=north\":{\"model\":\"vanillaadditions:block/raw_turkey_stage2\",\"y\":0},\"bites=3,facing=north\":{\"model\":\"vanillaadditions:block/raw_turkey_stage3\",\"y\":0},\"bites=4,facing=north\":{\"model\":\"vanillaadditions:block/raw_turkey_stage4\",\"y\":0},\"bites=0,facing=east\":{\"model\":\"vanillaadditions:block/raw_turkey\",\"y\":90},\"bites=1,facing=east\":{\"model\":\"vanillaadditions:block/raw_turkey_stage1\",\"y\":90},\"bites=2,facing=east\":{\"model\":\"vanillaadditions:block/raw_turkey_stage2\",\"y\":90},\"bites=3,facing=east\":{\"model\":\"vanillaadditions:block/raw_turkey_stage3\",\"y\":90},\"bites=4,facing=east\":{\"model\":\"vanillaadditions:block/raw_turkey_stage4\",\"y\":90},\"bites=0,facing=south\":{\"model\":\"vanillaadditions:block/raw_turkey\",\"y\":180},\"bites=1,facing=south\":{\"model\":\"vanillaadditions:block/raw_turkey_stage1\",\"y\":180},\"bites=2,facing=south\":{\"model\":\"vanillaadditions:block/raw_turkey_stage2\",\"y\":180},\"bites=3,facing=south\":{\"model\":\"vanillaadditions:block/raw_turkey_stage3\",\"y\":180},\"bites=4,facing=south\":{\"model\":\"vanillaadditions:block/raw_turkey_stage4\",\"y\":180},\"bites=0,facing=west\":{\"model\":\"vanillaadditions:block/raw_turkey\",\"y\":270},\"bites=1,facing=west\":{\"model\":\"vanillaadditions:block/raw_turkey_stage1\",\"y\":270},\"bites=2,facing=west\":{\"model\":\"vanillaadditions:block/raw_turkey_stage2\",\"y\":270},\"bites=3,facing=west\":{\"model\":\"vanillaadditions:block/raw_turkey_stage3\",\"y\":270},\"bites=4,facing=west\":{\"model\":\"vanillaadditions:block/raw_turkey_stage4\",\"y\":270}}}");
        emit("assets/vanillaadditions/items/glazed_terracotta.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:block/glazed_terracotta\"}}");
        emit("assets/vanillaadditions/items/lead_bars.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/lead_bars\"}}");
        emit("assets/vanillaadditions/items/lead_door.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/lead_door\"}}");
        emit("assets/vanillaadditions/items/lead_trapdoor.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\"}}");
        emit("assets/vanillaadditions/items/rail_crossing.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/rail_crossing\"}}");
        emit("assets/vanillaadditions/models/block/chocolate.json", "{\"parent\":\"minecraft:block/block\",\"textures\":{\"particle\":\"vanillaadditions:block/chocolate_still\"}}");
        emit("assets/vanillaadditions/models/block/glazed_terracotta.json", "{\"parent\":\"minecraft:block/template_glazed_terracotta\",\"textures\":{\"pattern\":\"vanillaadditions:block/glazed_terracotta\"}}");
        emit("assets/vanillaadditions/models/block/lead_bars_cap.json", "{\"parent\":\"minecraft:block/iron_bars_cap\",\"textures\":{\"particle\":\"vanillaadditions:block/lead_bars\",\"bars\":\"vanillaadditions:block/lead_bars\",\"edge\":\"vanillaadditions:block/lead_bars\"}}");
        emit("assets/vanillaadditions/models/block/lead_bars_cap_alt.json", "{\"parent\":\"minecraft:block/iron_bars_cap_alt\",\"textures\":{\"particle\":\"vanillaadditions:block/lead_bars\",\"bars\":\"vanillaadditions:block/lead_bars\",\"edge\":\"vanillaadditions:block/lead_bars\"}}");
        emit("assets/vanillaadditions/models/block/lead_bars_post.json", "{\"parent\":\"minecraft:block/iron_bars_post\",\"textures\":{\"particle\":\"vanillaadditions:block/lead_bars\",\"bars\":\"vanillaadditions:block/lead_bars\",\"edge\":\"vanillaadditions:block/lead_bars\"}}");
        emit("assets/vanillaadditions/models/block/lead_bars_post_ends.json", "{\"parent\":\"minecraft:block/iron_bars_post_ends\",\"textures\":{\"particle\":\"vanillaadditions:block/lead_bars\",\"bars\":\"vanillaadditions:block/lead_bars\",\"edge\":\"vanillaadditions:block/lead_bars\"}}");
        emit("assets/vanillaadditions/models/block/lead_bars_side.json", "{\"parent\":\"minecraft:block/iron_bars_side\",\"textures\":{\"particle\":\"vanillaadditions:block/lead_bars\",\"bars\":\"vanillaadditions:block/lead_bars\",\"edge\":\"vanillaadditions:block/lead_bars\"}}");
        emit("assets/vanillaadditions/models/block/lead_bars_side_alt.json", "{\"parent\":\"minecraft:block/iron_bars_side_alt\",\"textures\":{\"particle\":\"vanillaadditions:block/lead_bars\",\"bars\":\"vanillaadditions:block/lead_bars\",\"edge\":\"vanillaadditions:block/lead_bars\"}}");
        emit("assets/vanillaadditions/models/block/lead_door_bottom_left.json", "{\"parent\":\"minecraft:block/door_bottom_left\",\"textures\":{\"bottom\":\"vanillaadditions:block/lead_door_bottom\",\"top\":\"vanillaadditions:block/lead_door_top\"}}");
        emit("assets/vanillaadditions/models/block/lead_door_bottom_left_open.json", "{\"parent\":\"minecraft:block/door_bottom_left_open\",\"textures\":{\"bottom\":\"vanillaadditions:block/lead_door_bottom\",\"top\":\"vanillaadditions:block/lead_door_top\"}}");
        emit("assets/vanillaadditions/models/block/lead_door_bottom_right.json", "{\"parent\":\"minecraft:block/door_bottom_right\",\"textures\":{\"bottom\":\"vanillaadditions:block/lead_door_bottom\",\"top\":\"vanillaadditions:block/lead_door_top\"}}");
        emit("assets/vanillaadditions/models/block/lead_door_bottom_right_open.json", "{\"parent\":\"minecraft:block/door_bottom_right_open\",\"textures\":{\"bottom\":\"vanillaadditions:block/lead_door_bottom\",\"top\":\"vanillaadditions:block/lead_door_top\"}}");
        emit("assets/vanillaadditions/models/block/lead_door_top_left.json", "{\"parent\":\"minecraft:block/door_top_left\",\"textures\":{\"bottom\":\"vanillaadditions:block/lead_door_bottom\",\"top\":\"vanillaadditions:block/lead_door_top\"}}");
        emit("assets/vanillaadditions/models/block/lead_door_top_left_open.json", "{\"parent\":\"minecraft:block/door_top_left_open\",\"textures\":{\"bottom\":\"vanillaadditions:block/lead_door_bottom\",\"top\":\"vanillaadditions:block/lead_door_top\"}}");
        emit("assets/vanillaadditions/models/block/lead_door_top_right.json", "{\"parent\":\"minecraft:block/door_top_right\",\"textures\":{\"bottom\":\"vanillaadditions:block/lead_door_bottom\",\"top\":\"vanillaadditions:block/lead_door_top\"}}");
        emit("assets/vanillaadditions/models/block/lead_door_top_right_open.json", "{\"parent\":\"minecraft:block/door_top_right_open\",\"textures\":{\"bottom\":\"vanillaadditions:block/lead_door_bottom\",\"top\":\"vanillaadditions:block/lead_door_top\"}}");
        emit("assets/vanillaadditions/models/block/lead_trapdoor_bottom.json", "{\"parent\":\"minecraft:block/template_trapdoor_bottom\",\"textures\":{\"texture\":\"vanillaadditions:block/lead_trapdoor\"}}");
        emit("assets/vanillaadditions/models/block/lead_trapdoor_open.json", "{\"parent\":\"minecraft:block/template_trapdoor_open\",\"textures\":{\"texture\":\"vanillaadditions:block/lead_trapdoor\"}}");
        emit("assets/vanillaadditions/models/block/lead_trapdoor_top.json", "{\"parent\":\"minecraft:block/template_trapdoor_top\",\"textures\":{\"texture\":\"vanillaadditions:block/lead_trapdoor\"}}");
        emit("assets/vanillaadditions/models/block/milk.json", "{\"parent\":\"minecraft:block/block\",\"textures\":{\"particle\":\"vanillaadditions:block/milk_still\"}}");
        emit("assets/vanillaadditions/models/block/rail_crossing.json", "{\"parent\":\"minecraft:block/rail_flat\",\"textures\":{\"rail\":\"vanillaadditions:block/rail_crossing\"}}");
        emit("assets/vanillaadditions/models/block/rail_crossing_on.json", "{\"parent\":\"minecraft:block/rail_flat\",\"textures\":{\"rail\":\"vanillaadditions:block/rail_crossing_on\"}}");
        emit("assets/vanillaadditions/models/item/lead_bars.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:block/lead_bars\"}}");
        emit("assets/vanillaadditions/models/item/lead_door.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:item/lead_door\"}}");
        emit("assets/vanillaadditions/models/item/rail_crossing.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:block/rail_crossing\"}}");
        emit(
                "assets/minecraft/items/axolotl_bucket.json",
                """
                {
                  "model": {
                    "type": "minecraft:select",
                    "property": "minecraft:component",
                    "component": "minecraft:axolotl/variant",
                    "cases": [
                      {
                        "when": "lucy",
                        "model": {
                          "type": "minecraft:model",
                          "model": "minecraft:item/axolotl_bucket"
                        }
                      },
                      {
                        "when": "wild",
                        "model": {
                          "type": "minecraft:model",
                          "model": "vanillaadditions:item/axolotl_bucket_brown"
                        }
                      },
                      {
                        "when": "gold",
                        "model": {
                          "type": "minecraft:model",
                          "model": "vanillaadditions:item/axolotl_bucket_yellow"
                        }
                      },
                      {
                        "when": "cyan",
                        "model": {
                          "type": "minecraft:model",
                          "model": "vanillaadditions:item/axolotl_bucket_cyan"
                        }
                      },
                      {
                        "when": "blue",
                        "model": {
                          "type": "minecraft:model",
                          "model": "vanillaadditions:item/axolotl_bucket_blue"
                        }
                      }
                    ],
                    "fallback": {
                      "type": "minecraft:model",
                      "model": "minecraft:item/axolotl_bucket"
                    }
                  }
                }
                """
        );
        for (String id : List.of("raw_turkey", "cooked_turkey")) {

            emit(
                    ASSETS + "items/" + id + ".json",
                    "{\"model\":{\"type\":\"minecraft:model\","
                            + "\"model\":\"vanillaadditions:item/" + id + "\"}}"
            );

            emit(
                    ASSETS + "models/item/" + id + ".json",
                    "{\"parent\":\"minecraft:item/generated\","
                            + "\"textures\":{\"layer0\":\"vanillaadditions:item/"
                            + id + "\"}}"
            );
        }
    }
    private void coralModels(String id) {
        emit("assets/vanillaadditions/blockstates/@ID@_coral.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/@ID@_coral\"}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/@ID@_coral_block.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/@ID@_coral_block\"}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/@ID@_coral_fan.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/@ID@_coral_fan\"}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/@ID@_coral_wall_fan.json", "{\"variants\":{\"facing=north\":{\"model\":\"vanillaadditions:block/@ID@_coral_wall_fan\",\"y\":0},\"facing=east\":{\"model\":\"vanillaadditions:block/@ID@_coral_wall_fan\",\"y\":90},\"facing=south\":{\"model\":\"vanillaadditions:block/@ID@_coral_wall_fan\",\"y\":180},\"facing=west\":{\"model\":\"vanillaadditions:block/@ID@_coral_wall_fan\",\"y\":270}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/dead_@ID@_coral.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/dead_@ID@_coral\"}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/dead_@ID@_coral_block.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/dead_@ID@_coral_block\"}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/dead_@ID@_coral_fan.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/dead_@ID@_coral_fan\"}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/dead_@ID@_coral_wall_fan.json", "{\"variants\":{\"facing=north\":{\"model\":\"vanillaadditions:block/dead_@ID@_coral_wall_fan\",\"y\":0},\"facing=east\":{\"model\":\"vanillaadditions:block/dead_@ID@_coral_wall_fan\",\"y\":90},\"facing=south\":{\"model\":\"vanillaadditions:block/dead_@ID@_coral_wall_fan\",\"y\":180},\"facing=west\":{\"model\":\"vanillaadditions:block/dead_@ID@_coral_wall_fan\",\"y\":270}}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/@ID@_coral.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/@ID@_coral\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/@ID@_coral_block.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:block/@ID@_coral_block\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/@ID@_coral_fan.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/@ID@_coral_fan\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/dead_@ID@_coral.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/dead_@ID@_coral\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/dead_@ID@_coral_block.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:block/dead_@ID@_coral_block\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/dead_@ID@_coral_fan.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/dead_@ID@_coral_fan\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_coral.json", "{\"parent\":\"minecraft:block/cross\",\"textures\":{\"cross\":\"vanillaadditions:block/@ID@_coral\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_coral_block.json", "{\"parent\":\"minecraft:block/cube_all\",\"textures\":{\"all\":\"vanillaadditions:block/@ID@_coral_block\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_coral_fan.json", "{\"parent\":\"minecraft:block/coral_fan\",\"textures\":{\"fan\":\"vanillaadditions:block/@ID@_coral_fan\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_coral_wall_fan.json", "{\"parent\":\"minecraft:block/coral_wall_fan\",\"textures\":{\"fan\":\"vanillaadditions:block/@ID@_coral_fan\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/dead_@ID@_coral.json", "{\"parent\":\"minecraft:block/cross\",\"textures\":{\"cross\":\"vanillaadditions:block/dead_@ID@_coral\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/dead_@ID@_coral_block.json", "{\"parent\":\"minecraft:block/cube_all\",\"textures\":{\"all\":\"vanillaadditions:block/dead_@ID@_coral_block\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/dead_@ID@_coral_fan.json", "{\"parent\":\"minecraft:block/coral_fan\",\"textures\":{\"fan\":\"vanillaadditions:block/dead_@ID@_coral_fan\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/dead_@ID@_coral_wall_fan.json", "{\"parent\":\"minecraft:block/coral_wall_fan\",\"textures\":{\"fan\":\"vanillaadditions:block/dead_@ID@_coral_fan\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/item/@ID@_coral.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:block/@ID@_coral\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/item/@ID@_coral_fan.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:block/@ID@_coral_fan\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/item/dead_@ID@_coral.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:block/dead_@ID@_coral\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/item/dead_@ID@_coral_fan.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:block/dead_@ID@_coral_fan\"}}" , "@ID@", id);
    }
    private void railModels(String id) {
        emit("assets/vanillaadditions/blockstates/@ID@.json", "{\"variants\":{\"powered=false,shape=north_south\":{\"model\":\"vanillaadditions:block/@ID@\",\"y\":0},\"powered=false,shape=east_west\":{\"model\":\"vanillaadditions:block/@ID@\",\"y\":90},\"powered=false,shape=ascending_east\":{\"model\":\"vanillaadditions:block/@ID@_raised_ne\",\"y\":90},\"powered=false,shape=ascending_west\":{\"model\":\"vanillaadditions:block/@ID@_raised_sw\",\"y\":90},\"powered=false,shape=ascending_north\":{\"model\":\"vanillaadditions:block/@ID@_raised_ne\",\"y\":0},\"powered=false,shape=ascending_south\":{\"model\":\"vanillaadditions:block/@ID@_raised_sw\",\"y\":0},\"powered=true,shape=north_south\":{\"model\":\"vanillaadditions:block/@ID@_on\",\"y\":0},\"powered=true,shape=east_west\":{\"model\":\"vanillaadditions:block/@ID@_on\",\"y\":90},\"powered=true,shape=ascending_east\":{\"model\":\"vanillaadditions:block/@ID@_on_raised_ne\",\"y\":90},\"powered=true,shape=ascending_west\":{\"model\":\"vanillaadditions:block/@ID@_on_raised_sw\",\"y\":90},\"powered=true,shape=ascending_north\":{\"model\":\"vanillaadditions:block/@ID@_on_raised_ne\",\"y\":0},\"powered=true,shape=ascending_south\":{\"model\":\"vanillaadditions:block/@ID@_on_raised_sw\",\"y\":0}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/waxed_@ID@.json", "{\"variants\":{\"powered=false,shape=north_south\":{\"model\":\"vanillaadditions:block/@ID@\",\"y\":0},\"powered=false,shape=east_west\":{\"model\":\"vanillaadditions:block/@ID@\",\"y\":90},\"powered=false,shape=ascending_east\":{\"model\":\"vanillaadditions:block/@ID@_raised_ne\",\"y\":90},\"powered=false,shape=ascending_west\":{\"model\":\"vanillaadditions:block/@ID@_raised_sw\",\"y\":90},\"powered=false,shape=ascending_north\":{\"model\":\"vanillaadditions:block/@ID@_raised_ne\",\"y\":0},\"powered=false,shape=ascending_south\":{\"model\":\"vanillaadditions:block/@ID@_raised_sw\",\"y\":0},\"powered=true,shape=north_south\":{\"model\":\"vanillaadditions:block/@ID@_on\",\"y\":0},\"powered=true,shape=east_west\":{\"model\":\"vanillaadditions:block/@ID@_on\",\"y\":90},\"powered=true,shape=ascending_east\":{\"model\":\"vanillaadditions:block/@ID@_on_raised_ne\",\"y\":90},\"powered=true,shape=ascending_west\":{\"model\":\"vanillaadditions:block/@ID@_on_raised_sw\",\"y\":90},\"powered=true,shape=ascending_north\":{\"model\":\"vanillaadditions:block/@ID@_on_raised_ne\",\"y\":0},\"powered=true,shape=ascending_south\":{\"model\":\"vanillaadditions:block/@ID@_on_raised_sw\",\"y\":0}}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/@ID@\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/waxed_@ID@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/waxed_@ID@\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@.json", "{\"parent\":\"minecraft:block/rail_flat\",\"textures\":{\"rail\":\"vanillaadditions:block/@ID@\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_on.json", "{\"parent\":\"minecraft:block/rail_flat\",\"textures\":{\"rail\":\"vanillaadditions:block/@ID@_on\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_on_raised_ne.json", "{\"parent\":\"minecraft:block/template_rail_raised_ne\",\"textures\":{\"rail\":\"vanillaadditions:block/@ID@_on\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_on_raised_sw.json", "{\"parent\":\"minecraft:block/template_rail_raised_sw\",\"textures\":{\"rail\":\"vanillaadditions:block/@ID@_on\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_raised_ne.json", "{\"parent\":\"minecraft:block/template_rail_raised_ne\",\"textures\":{\"rail\":\"vanillaadditions:block/@ID@\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_raised_sw.json", "{\"parent\":\"minecraft:block/template_rail_raised_sw\",\"textures\":{\"rail\":\"vanillaadditions:block/@ID@\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/item/@ID@.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:block/@ID@\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/item/waxed_@ID@.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:block/@ID@\"}}" , "@ID@", id);
    }
    private void coloredPotModels(String id) {
        emit("assets/vanillaadditions/blockstates/@ID@_decorated_pot.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/@ID@_decorated_pot\"}}}" , "@ID@", id);
        emit("assets/vanillaadditions/blockstates/@ID@_flower_pot.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/@ID@_flower_pot\"}}}" , "@ID@", id);
        emit(
                ASSETS + "items/@ID@_decorated_pot.json",
                """
                {
                  "model": {
                    "type": "minecraft:special",
                    "base": "minecraft:item/decorated_pot",
                    "model": {
                      "type": "vanillaadditions:colored_decorated_pot",
                      "color": "@ID@"
                    }
                  }
                }
                """,
                "@ID@", id
        );
        emit("assets/vanillaadditions/items/@ID@_flower_pot.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/@ID@_flower_pot\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_decorated_pot.json", "{\"parent\":\"minecraft:block/decorated_pot\",\"textures\":{\"particle\":\"vanillaadditions:block/@ID@_flower_pot\"}}" , "@ID@", id);
        emit(
                ASSETS + "models/block/@ID@_flower_pot.json",
                """
                {
                  "parent": "minecraft:block/flower_pot",
                  "textures": {
                    "flowerpot": "vanillaadditions:block/@ID@_flower_pot",
                    "particle": "vanillaadditions:block/@ID@_flower_pot"
                  }
                }
                """,
                "@ID@", id
        );
        emit("assets/vanillaadditions/models/item/@ID@_flower_pot.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"vanillaadditions:item/@ID@_flower_pot\"}}" , "@ID@", id);
    }
    private void coralLoot(String id) {
        emit("data/vanillaadditions/loot_table/blocks/@ID@_coral.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:@ID@_coral\"}],\"condition\":{\"type\":\"minecraft:match_tool\",\"predicate\":{\"predicates\":{\"minecraft:enchantments\":[{\"enchantments\":\"minecraft:silk_touch\",\"levels\":{\"min\":1}}]}}}}],\"random_sequence\":\"vanillaadditions:blocks/@ID@_coral\"}" , "@ID@", id);
        emit("data/vanillaadditions/loot_table/blocks/@ID@_coral_block.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:alternatives\",\"children\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:@ID@_coral_block\",\"condition\":{\"type\":\"minecraft:match_tool\",\"predicate\":{\"predicates\":{\"minecraft:enchantments\":[{\"enchantments\":\"minecraft:silk_touch\",\"levels\":{\"min\":1}}]}}}},{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:dead_@ID@_coral_block\"}]}]}]}" , "@ID@", id);
        emit("data/vanillaadditions/loot_table/blocks/@ID@_coral_fan.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:@ID@_coral_fan\"}],\"condition\":{\"type\":\"minecraft:match_tool\",\"predicate\":{\"predicates\":{\"minecraft:enchantments\":[{\"enchantments\":\"minecraft:silk_touch\",\"levels\":{\"min\":1}}]}}}}],\"random_sequence\":\"vanillaadditions:blocks/@ID@_coral_fan\"}" , "@ID@", id);
        emit("data/vanillaadditions/loot_table/blocks/@ID@_coral_wall_fan.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:@ID@_coral_fan\"}],\"condition\":{\"type\":\"minecraft:match_tool\",\"predicate\":{\"predicates\":{\"minecraft:enchantments\":[{\"enchantments\":\"minecraft:silk_touch\",\"levels\":{\"min\":1}}]}}}}],\"random_sequence\":\"vanillaadditions:blocks/@ID@_coral_wall_fan\"}" , "@ID@", id);
        emit("data/vanillaadditions/loot_table/blocks/dead_@ID@_coral.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:dead_@ID@_coral\"}]}],\"random_sequence\":\"vanillaadditions:blocks/dead_@ID@_coral\"}" , "@ID@", id);
        emit("data/vanillaadditions/loot_table/blocks/dead_@ID@_coral_block.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:dead_@ID@_coral_block\"}]}],\"random_sequence\":\"vanillaadditions:blocks/dead_@ID@_coral_block\"}" , "@ID@", id);
        emit("data/vanillaadditions/loot_table/blocks/dead_@ID@_coral_fan.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:dead_@ID@_coral_fan\"}]}],\"random_sequence\":\"vanillaadditions:blocks/dead_@ID@_coral_fan\"}" , "@ID@", id);
        emit("data/vanillaadditions/loot_table/blocks/dead_@ID@_coral_wall_fan.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:dead_@ID@_coral_fan\"}]}],\"random_sequence\":\"vanillaadditions:blocks/dead_@ID@_coral_wall_fan\"}" , "@ID@", id);
    }
    private void coloredPotLoot(String id) {
        emit("data/vanillaadditions/loot_table/blocks/@ID@_decorated_pot.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:@ID@_decorated_pot\",\"modifier\":[{\"type\":\"minecraft:copy_components\",\"source\":\"block_entity\",\"include\":[\"minecraft:pot_decorations\"]}]}]}],\"random_sequence\":\"vanillaadditions:blocks/@ID@_decorated_pot\"}" , "@ID@", id);
        emit("data/vanillaadditions/loot_table/blocks/@ID@_flower_pot.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:@ID@_flower_pot\"}]}],\"random_sequence\":\"vanillaadditions:blocks/@ID@_flower_pot\"}" , "@ID@", id);
    }
    private void singleLoot() {
        emit("data/vanillaadditions/loot_table/blocks/lead_door.json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:lead_door\"}],\"condition\":{\"type\":\"minecraft:match_block\",\"blocks\":\"vanillaadditions:lead_door\",\"state\":{\"half\":\"lower\"}}}],\"random_sequence\":\"vanillaadditions:blocks/lead_door\"}");
    }
    private void pottedModels(
            String id,
            String color,
            String vanillaPot
    ) {

        // Blockstate
        emit(
                ASSETS + "blockstates/" + id + ".json",
                """
                {
                  "variants": {
                    "": {
                      "model": "vanillaadditions:block/@ID@"
                    }
                  }
                }
                """,
                "@ID@", id
        );

        // Inherit the original vanilla plant and pot geometry
        emit(
                ASSETS + "models/block/" + id + ".json",
                """
                {
                  "parent": "minecraft:block/@VANILLA_POT@",
                  "textures": {
                    "flowerpot": "vanillaadditions:block/@COLOR@_flower_pot",
                    "particle": "vanillaadditions:block/@COLOR@_flower_pot"
                  }
                }
                """,
                "@VANILLA_POT@", vanillaPot,
                "@COLOR@", color
        );
    }
    private void pottedLoot(String id, String color, String plant) {
        emit(DATA + "loot_table/blocks/" + id + ".json", "{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"vanillaadditions:@COLOR@_flower_pot\"}]},{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\",\"name\":\"@PLANT@\"}]}],\"random_sequence\":\"vanillaadditions:blocks/@ID@\"}", "@ID@", id, "@COLOR@", color, "@PLANT@", plant);
    }
    private record GildingMaterial(String id, String ingredient, int rgb) {}
    private static final java.util.List<GildingMaterial> GILDING_MATERIALS = java.util.List.of(
            new GildingMaterial("amethyst", "minecraft:amethyst_shard", 0x9A5CC6),
            new GildingMaterial("copper", "minecraft:copper_ingot", 0xB66D48),
            new GildingMaterial("diamond", "minecraft:diamond", 0x6EECD2),
            new GildingMaterial("emerald", "minecraft:emerald", 0x19C969),
            new GildingMaterial("gold", "minecraft:gold_ingot", 0xF5C744),
            new GildingMaterial("iron", "minecraft:iron_ingot", 0xD4D4D4),
            new GildingMaterial("lapis", "minecraft:lapis_lazuli", 0x4168B8),
            new GildingMaterial("netherite", "minecraft:netherite_ingot", 0x51474D),
            new GildingMaterial("quartz", "minecraft:quartz", 0xE7D7C8),
            new GildingMaterial("redstone", "minecraft:redstone", 0xBE2724),
            new GildingMaterial("resin", "minecraft:resin_brick", 0xEE831E));
    private static final java.util.List<String> SHERDS = java.util.List.of("angler", "archer", "arms_up", "blade", "brewer", "burn", "danger", "explorer", "flow", "friend", "guster", "heart", "heartbreak", "howl", "miner", "mourner", "plenty", "prize", "scrape", "sheaf", "shelter", "skull", "snort");
    private void gilded() {
        for (var material : GILDING_MATERIALS) for (String sherd : SHERDS) {
            String id = "gilded/" + material.id() + "/" + sherd;
            emit("assets/vanillaadditions/items/@GILD@.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/@GILD@\",\"tints\":[{\"type\":\"minecraft:constant\",\"value\":16777215},{\"type\":\"minecraft:constant\",\"value\":@RGB@}]}}", "@GILD@", id, "@SHERD@", sherd, "@ING@", material.ingredient(), "@RGB@", Integer.toString(material.rgb()));
            emit("assets/vanillaadditions/models/item/@GILD@.json", "{\"parent\":\"minecraft:item/generated\",\"textures\":{\"layer0\":\"minecraft:item/@SHERD@_pottery_sherd\",\"layer1\":\"vanillaadditions:item/gilded/@SHERD@_mask\"}}", "@GILD@", id, "@SHERD@", sherd, "@ING@", material.ingredient(), "@RGB@", Integer.toString(material.rgb()));
            emit("data/vanillaadditions/recipe/@GILD@.json", "{\"type\":\"minecraft:crafting_shapeless\",\"category\":\"misc\",\"ingredients\":[\"minecraft:@SHERD@_pottery_sherd\",\"@ING@\"],\"result\":{\"id\":\"minecraft:@SHERD@_pottery_sherd\",\"components\":{\"minecraft:provides_pottery_pattern\":\"vanillaadditions:@GILD@\",\"minecraft:item_model\":\"vanillaadditions:@GILD@\"}}}", "@GILD@", id, "@SHERD@", sherd, "@ING@", material.ingredient(), "@RGB@", Integer.toString(material.rgb()));
            emit("data/vanillaadditions/decorated_pot_pattern/@GILD@.json", "{\"asset_id\":\"vanillaadditions:@GILD@\"}", "@GILD@", id, "@SHERD@", sherd, "@ING@", material.ingredient(), "@RGB@", Integer.toString(material.rgb()));
        }
    }
}
