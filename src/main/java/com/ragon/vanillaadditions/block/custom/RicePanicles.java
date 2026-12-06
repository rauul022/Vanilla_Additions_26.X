package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.item.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RicePanicles extends CropBase {

    public static final MapCodec<RicePanicles> CODEC =
            simpleCodec(RicePanicles::new);

    public static final IntegerProperty AGE =
            IntegerProperty.create("age", 0, 3);

    public RicePanicles(Properties properties) {
        super(properties);

        registerDefaultState(
                stateDefinition.any()
                        .setValue(AGE, 0)
        );
    }

    @Override
    public MapCodec<RicePanicles> codec() {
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
        return 3;
    }

    /* ======================================================= */
    /* SURVIVAL                                                */
    /* ======================================================= */

    @Override
    protected boolean canSurvive(
            BlockState state,
            LevelReader level,
            BlockPos pos
    ) {

        BlockState below =
                level.getBlockState(pos.below());

        return below.is(ModBlocks.RICE_CROP.get())
                && below.getValue(RiceRoot.AGE) == 4;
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

        if (age(state) == 3) {

            return harvest(level, pos);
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

        if (age(state) == 3) {

            return harvest(level, pos);
        }

        return InteractionResult.PASS;
    }

    /* ======================================================= */
    /* HARVEST                                                 */
    /* ======================================================= */

    private InteractionResult harvest(
            Level level,
            BlockPos pos
    ) {

        if (level instanceof ServerLevel server) {

            /* Remove only upper half */

            server.setBlock(
                    pos,
                    Blocks.AIR.defaultBlockState(),
                    UPDATE_ALL
            );

            /* Between 1 and 2 rice panicles */

            int amount =
                    1 + server.getRandom().nextInt(2);

            drop(
                    server,
                    pos,
                    ModItems.RICE_PANICLE.get(),
                    amount
            );
        }

        return InteractionResult.SUCCESS;
    }

    /* ======================================================= */
    /* SHAPE                                                   */
    /* ======================================================= */

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {

        int height = switch (age(state)) {
            case 0 -> 4;
            case 1 -> 8;
            case 2 -> 12;
            default -> 16;
        };

        return Block.box(
                2, 0, 2,
                14, height, 14
        );
    }
}
