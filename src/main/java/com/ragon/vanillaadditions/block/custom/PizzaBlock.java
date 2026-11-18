package com.ragon.vanillaadditions.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class PizzaBlock extends HorizontalDirectionalBlock {

    public static final MapCodec<PizzaBlock> CODEC =
            simpleCodec(PizzaBlock::new);

    // ========================================
    // BLOCK STATES
    // ========================================

    // Número de porciones consumidas: 0, 1, 2 o 3
    public static final IntegerProperty BITES =
            IntegerProperty.create("bites", 0, 3);

    // Orientación horizontal de la pizza
    public static final EnumProperty<Direction> FACING =
            HorizontalDirectionalBlock.FACING;


    // ========================================
    // VOXEL SHAPES
    // ========================================

    // Pizza de 16x16x4 unidades.
    // Cada cuarto ocupa 8x8x4.

    private static final VoxelShape NW =
            Block.box(0, 0, 0, 8, 4, 8);

    private static final VoxelShape NE =
            Block.box(8, 0, 0, 16, 4, 8);

    private static final VoxelShape SW =
            Block.box(0, 0, 8, 8, 4, 16);

    private static final VoxelShape SE =
            Block.box(8, 0, 8, 16, 4, 16);


    // ========================================
    // SHAPES SEGÚN FACING
    // ========================================

    // Orientación NORTH
    private static final VoxelShape[] NORTH_SHAPES = {
            Shapes.or(NW, NE, SW, SE),
            Shapes.or(NW, SW, SE),
            Shapes.or(SW, SE),
            SE
    };

    // Orientación EAST
    private static final VoxelShape[] EAST_SHAPES = {
            Shapes.or(NW, NE, SW, SE),
            Shapes.or(NW, NE, SW),
            Shapes.or(NW, SW),
            SW
    };

    // Orientación SOUTH
    private static final VoxelShape[] SOUTH_SHAPES = {
            Shapes.or(NW, NE, SW, SE),
            Shapes.or(NW, NE, SE),
            Shapes.or(NW, NE),
            NW
    };

    // Orientación WEST
    private static final VoxelShape[] WEST_SHAPES = {
            Shapes.or(NW, NE, SW, SE),
            Shapes.or(NE, SW, SE),
            Shapes.or(NE, SE),
            NE
    };


    // ========================================
    // CONSTRUCTOR
    // ========================================

    public PizzaBlock(BlockBehaviour.Properties properties) {
        super(properties);

        // Estado inicial de la pizza:
        // Completa y orientada al norte.
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(BITES, 0)
                        .setValue(FACING, Direction.NORTH)
        );
    }


    // ========================================
    // BLOCKSTATE PROPERTIES
    // ========================================

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder
    ) {
        builder.add(BITES, FACING);
    }


    // ========================================
    // COLOCACIÓN DEL BLOQUE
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
    // ROTACIÓN Y MIRROR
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

    @Override
    protected BlockState mirror(
            BlockState state,
            Mirror mirror
    ) {
        return state.rotate(
                mirror.getRotation(state.getValue(FACING))
        );
    }


    // ========================================
    // SELECCIÓN DE VOXEL SHAPE
    // ========================================

    private VoxelShape getPizzaShape(BlockState state) {

        int bites = state.getValue(BITES);
        Direction facing = state.getValue(FACING);

        return switch (facing) {
            case NORTH -> NORTH_SHAPES[bites];
            case EAST  -> EAST_SHAPES[bites];
            case SOUTH -> SOUTH_SHAPES[bites];
            case WEST  -> WEST_SHAPES[bites];
            default -> NORTH_SHAPES[bites];
        };
    }


    // ========================================
    // FORMA DE SELECCIÓN
    // ========================================

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {
        return getPizzaShape(state);
    }


    // ========================================
    // FORMA DE COLISIÓN
    // ========================================

    @Override
    protected VoxelShape getCollisionShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {
        return getPizzaShape(state);
    }


    // ========================================
    // INTERACCIÓN: COMER PIZZA
    // ========================================

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult
    ) {

        // No comer si el jugador tiene el hambre llena.
        if (!player.canEat(false)) {
            return InteractionResult.PASS;
        }

        // Las modificaciones se realizan en el servidor.
        if (!level.isClientSide()) {

            // Recuperar 2 puntos de hambre.
            player.getFoodData().eat(2, 0.1f);

            // Número actual de porciones consumidas.
            int bites = state.getValue(BITES);

            if (bites == 3) {

                // Cuarto consumo:
                // Eliminamos completamente la pizza.
                level.removeBlock(pos, false);

            } else {

                // Pasamos al siguiente estado.
                // FACING se mantiene automáticamente.
                level.setBlock(
                        pos,
                        state.setValue(BITES, bites + 1),
                        Block.UPDATE_ALL
                );
            }
        }

        return InteractionResult.SUCCESS;
    }
    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }
}

