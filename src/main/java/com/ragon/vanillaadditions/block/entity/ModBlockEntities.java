package com.ragon.vanillaadditions.block.entity;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>>
            BLOCK_ENTITIES = DeferredRegister.create(
            Registries.BLOCK_ENTITY_TYPE,
            VanillaAdditions.MOD_ID
    );

    /* ======================================================= */
    /* PEDESTAL                                                */
    /* ======================================================= */

    public static final DeferredHolder<
            BlockEntityType<?>,
            BlockEntityType<PedestalBlockEntity>> PEDESTAL_BE =

            BLOCK_ENTITIES.register(
                    "pedestal_be",
                    () -> new BlockEntityType<>(
                            PedestalBlockEntity::new,
                            ModBlocks.PEDESTAL.get()
                    )
            );

    /* ======================================================= */
    /* CHALK MARK BLOCK ENTITY                                 */
    /* ======================================================= */

    public static final Supplier<BlockEntityType<ChalkMarkBlockEntity>>
            CHALK_MARK_BE = BLOCK_ENTITIES.register(

            "chalk_mark_be",

            () -> new BlockEntityType<>(
                    ChalkMarkBlockEntity::new,
                    false,
                    ModBlocks.CHALK_MARK.get()
            )
    );

    /* ======================================================= */
    /* REGISTER                                                */
    /* ======================================================= */

    public static void register(IEventBus eventBus) {

        BLOCK_ENTITIES.register(eventBus);
    }
}