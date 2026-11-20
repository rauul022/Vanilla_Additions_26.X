package com.ragon.vanillaadditions.block.custom;


import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;

public class AlloyFurnaceBlock extends HorizontalDirectionalBlock {

    // ========================================
    // CODEC
    // ========================================

    public static final MapCodec<AlloyFurnaceBlock> CODEC =
            simpleCodec(AlloyFurnaceBlock::new);

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }


    // ========================================
    // CONSTRUCTOR
    // ========================================

    public AlloyFurnaceBlock(BlockBehaviour.Properties properties) {
        super(properties);

        // Estado inicial: el frontal mira al norte
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(FACING, Direction.NORTH)
        );
    }


    // ========================================
    // BLOCKSTATE
    // ========================================

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(FACING);
    }


    // ========================================
    // COLOCACIÓN
    // ========================================

    @Override
    public BlockState getStateForPlacement(
            BlockPlaceContext context
    ) {
        return this.defaultBlockState()
                .setValue(
                        FACING,
                        context.getHorizontalDirection().getOpposite()
                );
    }


    // ========================================
    // ROTACIÓN
    // ========================================

    @Override
    protected BlockState rotate(
            BlockState state,
            Rotation rotation
    ) {
        return state.setValue(
                FACING,
                rotation.rotate(state.getValue(FACING))
        );
    }


    // ========================================
    // MIRROR
    // ========================================

    @Override
    protected BlockState mirror(
            BlockState state,
            Mirror mirror
    ) {
        return state.rotate(
                mirror.getRotation(state.getValue(FACING))
        );
    }
}

