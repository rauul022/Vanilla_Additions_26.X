package com.ragon.vanillaadditions.menu;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import java.util.*;

/** A deterministic, server-validated cutting catalogue; no stonecutting recipes are registered. */
public final class SawmillRecipes {
    public record Cut(Item item, int count) { public ItemStack stack() { return new ItemStack(item, count); } }
    private SawmillRecipes() {}
    private static final class Catalogue {
        static final Map<Item, List<Cut>> CUTS = build();
    }
    public static List<Cut> forInput(ItemStack input) {
        return input.isEmpty() ? List.of() : Catalogue.CUTS.getOrDefault(input.getItem(), List.of());
    }
    private static void add(Map<Item,List<Cut>> map, Item in, Item out, int count) {
        if (in == null || out == null || in == out || in == Items.AIR || out == Items.AIR) return;
        var entries = map.computeIfAbsent(in, ignored -> new ArrayList<>());
        if (entries.stream().noneMatch(r -> r.item() == out)) entries.add(new Cut(out, count));
    }
    private static Map<Item,List<Cut>> build() {
        Map<String,Item> vanilla = new TreeMap<>();
        BuiltInRegistries.ITEM.stream().forEach(item -> {
            var id = BuiltInRegistries.ITEM.getKey(item);
            if (id.getNamespace().equals("minecraft")) vanilla.put(id.getPath(), item);
        });
        Map<Item,List<Cut>> cuts = new HashMap<>();
        vanilla.forEach((name, plank) -> {
            if (!name.endsWith("_planks")) return;
            String wood = name.substring(0, name.length() - "_planks".length());
            for (String suffix : List.of("_slab", "_stairs", "_fence", "_fence_gate", "_door", "_trapdoor", "_button", "_pressure_plate", "_sign", "_shelf")) {
                add(cuts, plank, vanilla.get(wood + suffix), suffix.equals("_slab") ? 2 : 1);
            }
            add(cuts, plank, Items.STICK, 2);
            for (String suffix : List.of("_log", "_wood", "_stem", "_hyphae", "_block")) {
                Item raw = vanilla.get(wood + suffix), stripped = vanilla.get("stripped_" + wood + suffix);
                // _block is only bamboo; do not treat unrelated blocks as logs.
                if (suffix.equals("_block") && !wood.equals("bamboo")) continue;
                add(cuts, raw, plank, wood.equals("bamboo") ? 2 : 4);
                add(cuts, stripped, plank, wood.equals("bamboo") ? 2 : 4);
                add(cuts, raw, stripped, 1);
                if (suffix.equals("_log")) {
                    add(cuts, raw, vanilla.get(wood + "_wood"), 1);
                    add(cuts, stripped, vanilla.get("stripped_" + wood + "_wood"), 1);
                }
                if (suffix.equals("_stem")) {
                    add(cuts, raw, vanilla.get(wood + "_hyphae"), 1);
                    add(cuts, stripped, vanilla.get("stripped_" + wood + "_hyphae"), 1);
                }
                // One log is four planks, so these one-log cuts do not underprice generic items.
                if (!wood.equals("bamboo")) {
                    for (String generic : List.of("crafting_table", "bowl", "ladder")) {
                        add(cuts, raw, vanilla.get(generic), generic.equals("bowl") ? 4 : 1);
                        add(cuts, stripped, vanilla.get(generic), generic.equals("bowl") ? 4 : 1);
                    }
                }
                add(cuts, raw, vanilla.get(wood + "_hanging_sign"), 1);
                add(cuts, stripped, vanilla.get(wood + "_hanging_sign"), 1);
            }
            if (wood.equals("bamboo")) {
                add(cuts, plank, vanilla.get("bamboo_mosaic"), 1);
                add(cuts, vanilla.get("bamboo_mosaic"), vanilla.get("bamboo_mosaic_slab"), 2);
                add(cuts, vanilla.get("bamboo_mosaic"), vanilla.get("bamboo_mosaic_stairs"), 1);
            }
        });
        ModBlocks.LOG_WALLS.forEach((log, wall) -> add(cuts, log.asItem(), wall.get().asItem(), 1));
        ModVerticalSlabs.entries().forEach((slab, vertical) -> {
            var id = BuiltInRegistries.BLOCK.getKey(slab);
            if (!id.getNamespace().equals("minecraft") || !id.getPath().endsWith("_slab")) return;
            String name = id.getPath().substring(0,id.getPath().length()-4);
            Item plank = vanilla.get(name + "planks");
            if (name.equals("bamboo_mosaic_")) plank = vanilla.get("bamboo_mosaic");
            if (plank == null) return;
            add(cuts, plank, vertical.asItem(), 2);
            add(cuts, slab.asItem(), vertical.asItem(), 1);
        });
        cuts.replaceAll((key, entries) -> entries.stream().sorted(Comparator.comparing(r -> BuiltInRegistries.ITEM.getKey(r.item()).toString())).toList());
        return Map.copyOf(cuts);
    }
}
