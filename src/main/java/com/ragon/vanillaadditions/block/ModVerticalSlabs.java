package com.ragon.vanillaadditions.block;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.custom.VerticalSlabBlock;
import com.ragon.vanillaadditions.item.custom.VerticalSlabItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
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

    private static final Map<SlabBlock, VerticalSlabBlock> ENTRIES = new LinkedHashMap<>();

    public static Map<SlabBlock, VerticalSlabBlock> entries() {
        return Collections.unmodifiableMap(ENTRIES);
    }

    public static Collection<VerticalSlabBlock> blocks() {
        return Collections.unmodifiableCollection(ENTRIES.values());
    }

    public static Identifier id(SlabBlock source) {
        Identifier original = BuiltInRegistries.BLOCK.getKey(source);
        return Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID,
                "vertical_slab/" + original.getNamespace() + "/" + original.getPath());
    }

    public static void register(IEventBus bus) {
        // Call after both ModBlocks.register and ModItems.register.
        bus.addListener(EventPriority.LOWEST, ModVerticalSlabs::onRegister);
    }

    // Filtro que controla los mods soportados
    private static boolean supported(SlabBlock source) {
        if (source instanceof VerticalSlabBlock) return false;
        String namespace = BuiltInRegistries.BLOCK.getKey(source).getNamespace();
        // Deliberately deterministic: unrelated installed mods do not change our registry.
        return namespace.equals("minecraft") || namespace.equals(VanillaAdditions.MOD_ID);
    }

    private static void onRegister(RegisterEvent event) {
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
                                                Registries.ITEM, id
                                        ))
                                        .useBlockDescriptionPrefix()
                        )
                );
            });
        }

        if (event.getRegistryKey().equals(Registries.ITEM)) {
            ENTRIES.forEach((source, vertical) -> {
                Identifier id = id(source);
                event.register(Registries.ITEM, id, () -> new BlockItem(vertical,
                        new Item.Properties()
                                .setId(ResourceKey.create(Registries.ITEM, id))
                                .useBlockDescriptionPrefix()
                                .component(DataComponents.ITEM_NAME, vertical.getName())));
            });
        }
    }
}
