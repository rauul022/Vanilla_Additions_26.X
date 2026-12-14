package com.ragon.vanillaadditions.block.head;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.item.ModItems;
import com.ragon.vanillaadditions.event.MobHeadDrops;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.WallSkullBlock;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.EnumMap;
import java.util.Map;

public final class ModMobHeads {
    private ModMobHeads() {}

    public static final Map<ModSkullType, DeferredBlock<SkullBlock>> HEADS = new EnumMap<>(ModSkullType.class);
    public static final Map<ModSkullType, DeferredBlock<WallSkullBlock>> WALL_HEADS = new EnumMap<>(ModSkullType.class);
    public static final Map<ModSkullType, DeferredItem<StandingAndWallBlockItem>> ITEMS = new EnumMap<>(ModSkullType.class);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, VanillaAdditions.MOD_ID);
    private static boolean initialized;

    /** Call once, before ModItems.register and ModBlocks.register. */
    public static void register(IEventBus bus) {
        if (initialized) return;
        initialized = true;
        ModSkullType.registerTypes();
        // The existing mod initializes its item registry before its block registry.
        var itemRegistry = ModItems.ITEMS;
        var blockRegistry = ModBlocks.BLOCKS;
        for (ModSkullType type : ModSkullType.values()) {
            DeferredBlock<SkullBlock> head = blockRegistry.registerBlock(type.headId(),
                    p -> new MobHeadBlock(type, p),
                    p -> p.strength(1.0F).noOcclusion().pushReaction(PushReaction.POPPED));
            DeferredBlock<WallSkullBlock> wall = blockRegistry.registerBlock(type.wallId(),
                    p -> new MobWallHeadBlock(type, p),
                    p -> p.strength(1.0F).noOcclusion().pushReaction(PushReaction.POPPED));
            var item = itemRegistry.registerItem(type.headId(),
                    p -> new StandingAndWallBlockItem(head.get(), wall.get(), Direction.DOWN,
                            p.useBlockDescriptionPrefix().equippableUnswappable(EquipmentSlot.HEAD)));
            HEADS.put(type, head);
            WALL_HEADS.put(type, wall);
            ITEMS.put(type, item);
        }
        TABS.register("mob_heads", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.vanillaadditions.mob_heads"))
                .icon(() -> ITEMS.get(ModSkullType.COW).get().getDefaultInstance())
                .displayItems((parameters, output) -> ITEMS.values().forEach(item -> output.accept(item.get())))
                .build());
        TABS.register(bus);
        bus.addListener(ModMobHeads::addSkullBlocks);
        NeoForge.EVENT_BUS.addListener(MobHeadDrops::onLivingDrops);
    }

    private static void addSkullBlocks(BlockEntityTypeAddBlocksEvent event) {

        for (ModSkullType type : ModSkullType.values()) {

            event.modify(
                    BlockEntityTypes.SKULL,
                    HEADS.get(type).get(),
                    WALL_HEADS.get(type).get()
            );
        }
    }
}
