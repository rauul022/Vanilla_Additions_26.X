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
    private static boolean specialModel(String id) { return SPECIAL.contains(id) || coral(id) || pot(id) || rail(id); }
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
        List<String> tags = new ArrayList<>();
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
        return blockTags(id).stream().filter(s -> Set.of("slabs","stairs","walls","doors","trapdoors","rails").contains(s)).toList();
    }
    @Override public CompletableFuture<?> run(CachedOutput cache) {
        this.cache = cache;
        writes.clear(); paths.clear();
        singleModels(); singleLoot();
        for (String type : ModBlocks.CORAL_NAMES) { coralModels(type); coralLoot(type); }
        for (String id : List.of("copper_rail","exposed_copper_rail","weathered_copper_rail","oxidized_copper_rail")) railModels(id);
        for (DyeColor color : DyeColor.values()) {
            coloredPotModels(color.getName()); coloredPotLoot(color.getName());
        }
        emit(ASSETS + "models/block/potted_plant_template.json", POTTED_TEMPLATE);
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
    private static final String POTTED_TEMPLATE = "{\"textures\":{\"particle\":\"#pot\"},\"elements\":[{\"from\":[5,0,5],\"to\":[11,1,11],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[5,1,5],\"to\":[6,6,11],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[10,1,5],\"to\":[11,6,11],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[6,1,5],\"to\":[10,6,6],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[6,1,10],\"to\":[10,6,11],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[4,5,8],\"to\":[12,15,8],\"rotation\":{\"origin\":[8,5,8],\"axis\":\"y\",\"angle\":45,\"rescale\":false},\"faces\":{\"north\":{\"texture\":\"#plant\"},\"south\":{\"texture\":\"#plant\"}}},{\"from\":[8,5,4],\"to\":[8,15,12],\"rotation\":{\"origin\":[8,5,8],\"axis\":\"y\",\"angle\":45,\"rescale\":false},\"faces\":{\"east\":{\"texture\":\"#plant\"},\"west\":{\"texture\":\"#plant\"}}}]}";
    private void singleModels() {
        emit("assets/vanillaadditions/blockstates/chocolate.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/chocolate\"}}}");
        emit("assets/vanillaadditions/blockstates/cooked_turkey.json", "{\"variants\":{\"bites=0,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey\",\"y\":0},\"bites=1,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage1\",\"y\":0},\"bites=2,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage2\",\"y\":0},\"bites=3,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage3\",\"y\":0},\"bites=4,facing=north\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage4\",\"y\":0},\"bites=0,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey\",\"y\":90},\"bites=1,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage1\",\"y\":90},\"bites=2,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage2\",\"y\":90},\"bites=3,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage3\",\"y\":90},\"bites=4,facing=east\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage4\",\"y\":90},\"bites=0,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey\",\"y\":180},\"bites=1,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage1\",\"y\":180},\"bites=2,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage2\",\"y\":180},\"bites=3,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage3\",\"y\":180},\"bites=4,facing=south\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage4\",\"y\":180},\"bites=0,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey\",\"y\":270},\"bites=1,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage1\",\"y\":270},\"bites=2,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage2\",\"y\":270},\"bites=3,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage3\",\"y\":270},\"bites=4,facing=west\":{\"model\":\"vanillaadditions:block/cooked_turkey_stage4\",\"y\":270}}}");
        emit("assets/vanillaadditions/blockstates/glazed_terracotta.json", "{\"variants\":{\"facing=south\":{\"model\":\"vanillaadditions:block/glazed_terracotta\",\"y\":0},\"facing=west\":{\"model\":\"vanillaadditions:block/glazed_terracotta\",\"y\":90},\"facing=north\":{\"model\":\"vanillaadditions:block/glazed_terracotta\",\"y\":180},\"facing=east\":{\"model\":\"vanillaadditions:block/glazed_terracotta\",\"y\":270}}}");
        emit("assets/vanillaadditions/blockstates/lead_bars.json", "{\"multipart\":[{\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_post_ends\"}},{\"when\":{\"north\":\"false\",\"east\":\"false\",\"south\":\"false\",\"west\":\"false\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_post\"}},{\"when\":{\"north\":\"true\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_side\",\"y\":0}},{\"when\":{\"east\":\"true\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_side\",\"y\":90}},{\"when\":{\"south\":\"true\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_side\",\"y\":180}},{\"when\":{\"west\":\"true\"},\"apply\":{\"model\":\"vanillaadditions:block/lead_bars_side\",\"y\":270}}]}");
        emit("assets/vanillaadditions/blockstates/lead_door.json", "{\"variants\":{\"facing=east,half=lower,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left\",\"y\":0},\"facing=south,half=lower,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left\",\"y\":90},\"facing=west,half=lower,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left\",\"y\":180},\"facing=north,half=lower,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left\",\"y\":270},\"facing=east,half=lower,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left_open\",\"y\":0},\"facing=south,half=lower,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left_open\",\"y\":90},\"facing=west,half=lower,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left_open\",\"y\":180},\"facing=north,half=lower,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_left_open\",\"y\":270},\"facing=east,half=lower,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right\",\"y\":0},\"facing=south,half=lower,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right\",\"y\":90},\"facing=west,half=lower,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right\",\"y\":180},\"facing=north,half=lower,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right\",\"y\":270},\"facing=east,half=lower,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right_open\",\"y\":0},\"facing=south,half=lower,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right_open\",\"y\":90},\"facing=west,half=lower,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right_open\",\"y\":180},\"facing=north,half=lower,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_bottom_right_open\",\"y\":270},\"facing=east,half=upper,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_left\",\"y\":0},\"facing=south,half=upper,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_left\",\"y\":90},\"facing=west,half=upper,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_left\",\"y\":180},\"facing=north,half=upper,hinge=left,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_left\",\"y\":270},\"facing=east,half=upper,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_left_open\",\"y\":0},\"facing=south,half=upper,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_left_open\",\"y\":90},\"facing=west,half=upper,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_left_open\",\"y\":180},\"facing=north,half=upper,hinge=left,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_left_open\",\"y\":270},\"facing=east,half=upper,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_right\",\"y\":0},\"facing=south,half=upper,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_right\",\"y\":90},\"facing=west,half=upper,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_right\",\"y\":180},\"facing=north,half=upper,hinge=right,open=false\":{\"model\":\"vanillaadditions:block/lead_door_top_right\",\"y\":270},\"facing=east,half=upper,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_right_open\",\"y\":0},\"facing=south,half=upper,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_right_open\",\"y\":90},\"facing=west,half=upper,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_right_open\",\"y\":180},\"facing=north,half=upper,hinge=right,open=true\":{\"model\":\"vanillaadditions:block/lead_door_top_right_open\",\"y\":270}}}");
        emit("assets/vanillaadditions/blockstates/lead_trapdoor.json", "{\"variants\":{\"facing=north,half=bottom,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\",\"y\":0},\"facing=east,half=bottom,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\",\"y\":90},\"facing=south,half=bottom,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\",\"y\":180},\"facing=west,half=bottom,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_bottom\",\"y\":270},\"facing=north,half=bottom,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":0},\"facing=east,half=bottom,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":90},\"facing=south,half=bottom,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":180},\"facing=west,half=bottom,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":270},\"facing=north,half=top,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_top\",\"y\":0},\"facing=east,half=top,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_top\",\"y\":90},\"facing=south,half=top,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_top\",\"y\":180},\"facing=west,half=top,open=false\":{\"model\":\"vanillaadditions:block/lead_trapdoor_top\",\"y\":270},\"facing=north,half=top,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":0},\"facing=east,half=top,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":90},\"facing=south,half=top,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":180},\"facing=west,half=top,open=true\":{\"model\":\"vanillaadditions:block/lead_trapdoor_open\",\"y\":270}}}");
        emit("assets/vanillaadditions/blockstates/milk.json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/milk\"}}}");
        emit("assets/vanillaadditions/blockstates/rail_crossing.json", "{\"variants\":{\"powered=false,shape=north_south\":{\"model\":\"vanillaadditions:block/rail_crossing\",\"y\":0},\"powered=false,shape=east_west\":{\"model\":\"vanillaadditions:block/rail_crossing\",\"y\":90},\"powered=true,shape=north_south\":{\"model\":\"vanillaadditions:block/rail_crossing_on\",\"y\":0},\"powered=true,shape=east_west\":{\"model\":\"vanillaadditions:block/rail_crossing_on\",\"y\":90}}}");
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
        emit("assets/minecraft/items/axolotl_bucket.json", "{\"model\":{\"type\":\"minecraft:select\",\"property\":\"minecraft:component\",\"component\":\"minecraft:axolotl/variant\",\"cases\":[{\"when\":\"minecraft:wild\",\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/axolotl_bucket_brown\"}},{\"when\":\"minecraft:gold\",\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/axolotl_bucket_yellow\"}},{\"when\":\"minecraft:cyan\",\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/axolotl_bucket_cyan\"}},{\"when\":\"minecraft:blue\",\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/axolotl_bucket_blue\"}}],\"fallback\":{\"type\":\"minecraft:model\",\"model\":\"minecraft:item/axolotl_bucket\"}}}");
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
        emit("assets/vanillaadditions/items/@ID@_decorated_pot.json", "{\"model\":{\"type\":\"minecraft:special\",\"base\":\"minecraft:item/decorated_pot\",\"model\":{\"type\":\"minecraft:decorated_pot\"}}}" , "@ID@", id);
        emit("assets/vanillaadditions/items/@ID@_flower_pot.json", "{\"model\":{\"type\":\"minecraft:model\",\"model\":\"vanillaadditions:item/@ID@_flower_pot\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_decorated_pot.json", "{\"parent\":\"minecraft:block/decorated_pot\",\"textures\":{\"particle\":\"vanillaadditions:block/@ID@_flower_pot\"}}" , "@ID@", id);
        emit("assets/vanillaadditions/models/block/@ID@_flower_pot.json", "{\"textures\":{\"pot\":\"vanillaadditions:block/@ID@_flower_pot\",\"particle\":\"vanillaadditions:block/@ID@_flower_pot\"},\"elements\":[{\"from\":[5,0,5],\"to\":[11,1,11],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[5,1,5],\"to\":[6,6,11],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[10,1,5],\"to\":[11,6,11],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[6,1,5],\"to\":[10,6,6],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}},{\"from\":[6,1,10],\"to\":[10,6,11],\"faces\":{\"north\":{\"texture\":\"#pot\"},\"south\":{\"texture\":\"#pot\"},\"east\":{\"texture\":\"#pot\"},\"west\":{\"texture\":\"#pot\"},\"up\":{\"texture\":\"#pot\"},\"down\":{\"texture\":\"#pot\"}}}]}" , "@ID@", id);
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
    private void pottedModels(String id, String color, String vanillaPot) {
        String plant = switch (vanillaPot) {
            case "potted_acacia_sapling" -> "minecraft:block/acacia_sapling";
            case "potted_allium" -> "minecraft:block/allium";
            case "potted_azalea_bush" -> "minecraft:block/azalea";
            case "potted_azure_bluet" -> "minecraft:block/azure_bluet";
            case "potted_bamboo" -> "minecraft:block/bamboo";
            case "potted_birch_sapling" -> "minecraft:block/birch_sapling";
            case "potted_blue_orchid" -> "minecraft:block/blue_orchid";
            case "potted_brown_mushroom" -> "minecraft:block/brown_mushroom";
            case "potted_cactus" -> "minecraft:block/cactus";
            case "potted_cherry_sapling" -> "minecraft:block/cherry_sapling";
            case "potted_closed_eyeblossom" -> "minecraft:block/closed_eyeblossom";
            case "potted_cornflower" -> "minecraft:block/cornflower";
            case "potted_crimson_fungus" -> "minecraft:block/crimson_fungus";
            case "potted_crimson_roots" -> "minecraft:block/crimson_roots";
            case "potted_dandelion" -> "minecraft:block/dandelion";
            case "potted_dark_oak_sapling" -> "minecraft:block/dark_oak_sapling";
            case "potted_dead_bush" -> "minecraft:block/dead_bush";
            case "potted_fern" -> "minecraft:block/fern";
            case "potted_flowering_azalea_bush" -> "minecraft:block/flowering_azalea";
            case "potted_jungle_sapling" -> "minecraft:block/jungle_sapling";
            case "potted_lily_of_the_valley" -> "minecraft:block/lily_of_the_valley";
            case "potted_mangrove_propagule" -> "minecraft:block/mangrove_propagule";
            case "potted_oak_sapling" -> "minecraft:block/oak_sapling";
            case "potted_open_eyeblossom" -> "minecraft:block/open_eyeblossom";
            case "potted_orange_tulip" -> "minecraft:block/orange_tulip";
            case "potted_oxeye_daisy" -> "minecraft:block/oxeye_daisy";
            case "potted_pale_oak_sapling" -> "minecraft:block/pale_oak_sapling";
            case "potted_pink_tulip" -> "minecraft:block/pink_tulip";
            case "potted_poppy" -> "minecraft:block/poppy";
            case "potted_red_mushroom" -> "minecraft:block/red_mushroom";
            case "potted_red_tulip" -> "minecraft:block/red_tulip";
            case "potted_spruce_sapling" -> "minecraft:block/spruce_sapling";
            case "potted_torchflower" -> "minecraft:block/torchflower";
            case "potted_warped_fungus" -> "minecraft:block/warped_fungus";
            case "potted_warped_roots" -> "minecraft:block/warped_roots";
            case "potted_white_tulip" -> "minecraft:block/white_tulip";
            case "potted_wither_rose" -> "minecraft:block/wither_rose";
            default -> "minecraft:block/" + vanillaPot.replaceFirst("^potted_", "");
        };
        emit(ASSETS + "blockstates/" + id + ".json", "{\"variants\":{\"\":{\"model\":\"vanillaadditions:block/@ID@\"}}}", "@ID@", id);
        emit(ASSETS + "models/block/" + id + ".json", "{\"parent\":\"vanillaadditions:block/potted_plant_template\",\"textures\":{\"pot\":\"vanillaadditions:block/@COLOR@_flower_pot\",\"plant\":\"@PLANT@\",\"particle\":\"vanillaadditions:block/@COLOR@_flower_pot\"}}", "@COLOR@", color, "@PLANT@", plant);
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
