package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.item.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

public class TomatoCrop extends CropBase {

    public static final MapCodec<TomatoCrop> CODEC =
            simpleCodec(TomatoCrop::new);

    public static final IntegerProperty AGE =
            IntegerProperty.create("age", 0, 7);

    public TomatoCrop(Properties properties) {
        super(properties);

        registerDefaultState(
                stateDefinition.any()
                        .setValue(AGE, 0)
        );
    }

    @Override
    public MapCodec<TomatoCrop> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(AGE);
    }

    @Override
    protected IntegerProperty ageProperty() {
        return AGE;
    }

    @Override
    protected int maxAge() {
        return 7;
    }

    /* ======================================================= */
    /* RIGHT CLICK - WITH ITEM                                 */
    /* ======================================================= */

    @Override
    protected InteractionResult useItemOn(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit
    ) {
        if (age(state) == 7) {
            return harvest(state, level, pos);
        }

        return super.useItemOn(
                stack,
                state,
                level,
                pos,
                player,
                hand,
                hit
        );
    }

    /* ======================================================= */
    /* RIGHT CLICK - EMPTY HAND                                */
    /* ======================================================= */

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hit
    ) {
        if (age(state) == 7) {
            return harvest(state, level, pos);
        }

        return InteractionResult.PASS;
    }

    /* ======================================================= */
    /* HARVEST                                                 */
    /* ======================================================= */

    private InteractionResult harvest(
            BlockState state,
            Level level,
            BlockPos pos
    ) {
        if (level instanceof ServerLevel server) {

            /* Return to AGE 4 */

            server.setBlock(
                    pos,
                    state.setValue(AGE, 4),
                    UPDATE_ALL
            );

            /* Between 2 and 4 tomatoes */

            int amount =
                    2 + server.getRandom().nextInt(3);

            for (int i = 0; i < amount; i++) {

                boolean rotten =
                        server.getRandom().nextFloat() < 0.01f;

                if (rotten) {

                    drop(
                            server,
                            pos,
                            ModItems.ROTTEN_TOMATO.get(),
                            1
                    );

                } else {

                    drop(
                            server,
                            pos,
                            ModItems.TOMATO.get(),
                            1
                    );
                }
            }
        }

        return InteractionResult.SUCCESS;
    }
}
