package com.ragon.vanillaadditions.block;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.custom.VerticalSlabBlock;
import com.ragon.vanillaadditions.item.custom.VerticalSlabItem;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class ModVerticalSlabs {

    private ModVerticalSlabs() {}

    private static final Map<SlabBlock, VerticalSlabBlock> ENTRIES =
            new LinkedHashMap<>();

    /* ======================================================= */
    /* ACCESSORS                                               */
    /* ======================================================= */

    public static Map<SlabBlock, VerticalSlabBlock> entries() {
        return Collections.unmodifiableMap(ENTRIES);
    }

    public static Collection<VerticalSlabBlock> blocks() {
        return Collections.unmodifiableCollection(ENTRIES.values());
    }

    /* ======================================================= */
    /* IDENTIFIERS                                             */
    /* ======================================================= */

    public static Identifier id(SlabBlock source) {

        Identifier original =
                BuiltInRegistries.BLOCK.getKey(source);

        return Identifier.fromNamespaceAndPath(
                VanillaAdditions.MOD_ID,
                "vertical_slab/"
                        + original.getNamespace()
                        + "/"
                        + original.getPath()
        );
    }

    /* ======================================================= */
    /* REGISTRATION                                            */
    /* ======================================================= */

    public static void register(IEventBus bus) {

        bus.addListener(
                EventPriority.LOWEST,
                ModVerticalSlabs::onRegister
        );
    }

    /* ======================================================= */
    /* SUPPORTED SLABS                                         */
    /* ======================================================= */

    private static boolean supported(SlabBlock source) {

        if (ModTerrain.owns(source)) {
            return source instanceof com.ragon.vanillaadditions.block.custom.TerrainSlabBlock
                    && source != ModTerrain.Soil.PATH.slab.get();
        }

        if (source instanceof VerticalSlabBlock) {
            return false;
        }

        String namespace = BuiltInRegistries.BLOCK
                .getKey(source)
                .getNamespace();

        return namespace.equals("minecraft")
                || namespace.equals(VanillaAdditions.MOD_ID);
    }

    /* ======================================================= */
    /* REGISTER EVENTS                                         */
    /* ======================================================= */

    private static void onRegister(RegisterEvent event) {

        /* =================================================== */
        /* BLOCKS                                              */
        /* =================================================== */

        if (event.getRegistryKey().equals(Registries.BLOCK)) {

            var sources = BuiltInRegistries.BLOCK.stream()
                    .filter(SlabBlock.class::isInstance)
                    .map(SlabBlock.class::cast)
                    .filter(ModVerticalSlabs::supported)
                    .sorted(Comparator.comparing(
                            source -> BuiltInRegistries.BLOCK
                                    .getKey(source)
                                    .toString()
                    ))
                    .toList();

            for (SlabBlock source : sources) {

                Identifier id = id(source);

                event.register(
                        Registries.BLOCK,
                        id,
                        () -> {

                            var properties =
                                    BlockBehaviour.Properties
                                            .ofFullCopy(source)
                                            .setId(ResourceKey.create(
                                                    Registries.BLOCK,
                                                    id
                                            ))
                                            .overrideLootTable(
                                                    Optional.of(
                                                            ResourceKey.create(
                                                                    Registries.LOOT_TABLE,
                                                                    Identifier.fromNamespaceAndPath(
                                                                            id.getNamespace(),
                                                                            "blocks/" + id.getPath()
                                                                    )
                                                            )
                                                    )
                                            );

                            VerticalSlabBlock vertical =
                                    new VerticalSlabBlock(
                                            source,
                                            properties
                                    );

                            ENTRIES.put(source, vertical);

                            return vertical;
                        }
                );
            }

            VanillaAdditions.LOGGER.info(
                    "Registered {} vertical slab blocks",
                    ENTRIES.size()
            );
        }

        /* =================================================== */
        /* ITEMS                                               */
        /* =================================================== */

        if (event.getRegistryKey().equals(Registries.ITEM)) {

            ENTRIES.forEach((source, vertical) -> {

                Identifier id = id(source);

                event.register(
                        Registries.ITEM,
                        id,
                        () -> new VerticalSlabItem(
                                vertical,
                                new Item.Properties()
                                        .setId(ResourceKey.create(
                                                Registries.ITEM,
                                                id
                                        ))
                                        .useBlockDescriptionPrefix()
                        )
                );
            });

            VanillaAdditions.LOGGER.info(
                    "Registered {} vertical slab items",
                    ENTRIES.size()
            );
        }
    }
}
