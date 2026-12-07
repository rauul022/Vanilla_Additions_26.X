package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.block.entity.ChalkMarkBlockEntity;
import com.ragon.vanillaadditions.item.custom.ChalkStickItem;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class ChalkMarkBlock extends MultifaceBlock
        implements EntityBlock {

    public static final MapCodec<ChalkMarkBlock> CODEC =
            simpleCodec(ChalkMarkBlock::new);

    public ChalkMarkBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<ChalkMarkBlock> codec() {
        return CODEC;
    }

    /* ======================================================= */
    /* BLOCK ENTITY                                            */
    /* ======================================================= */

    @Override
    public BlockEntity newBlockEntity(
            BlockPos pos,
            BlockState state
    ) {
        return new ChalkMarkBlockEntity(pos, state);
    }

    /* ======================================================= */
    /* FACE MANAGEMENT                                         */
    /* ======================================================= */

    public static boolean isFacePresent(
            BlockState state,
            Direction direction
    ) {
        return state.getBlock() instanceof ChalkMarkBlock
                && state.getValue(getFaceProperty(direction));
    }

    public static boolean hasMarks(BlockState state) {

        for (Direction direction : Direction.values()) {

            if (isFacePresent(state, direction)) {
                return true;
            }
        }

        return false;
    }

    /* ======================================================= */
    /* PREVENT REPLACEMENT BY NORMAL BLOCK ITEMS               */
    /* ======================================================= */

    @Override
    protected boolean canBeReplaced(
            BlockState state,
            BlockPlaceContext context
    ) {
        return false;
    }

    /* ======================================================= */
    /* FACE SELECTION                                          */
    /* ======================================================= */

    public static Direction getTargetFace(
            BlockState state,
            BlockPos pos,
            Direction hitDirection,
            Vec3 hitLocation
    ) {

        double x = hitLocation.x - pos.getX();
        double y = hitLocation.y - pos.getY();
        double z = hitLocation.z - pos.getZ();

        Direction preferred = hitDirection.getOpposite();

        final double tolerance = 0.075;

        // Prefer the face directly targeted by the player

        if (isFacePresent(state, preferred)
                && distanceToFace(preferred, x, y, z)
                <= tolerance) {

            return preferred;
        }

        // Fallback for clicks near edges and corners

        Direction closest = null;
        double minimumDistance = tolerance;

        for (Direction direction : Direction.values()) {

            if (!isFacePresent(state, direction)) {
                continue;
            }

            double distance =
                    distanceToFace(direction, x, y, z);

            if (distance <= minimumDistance) {

                minimumDistance = distance;
                closest = direction;
            }
        }

        return closest;
    }

    private static double distanceToFace(
            Direction direction,
            double x,
            double y,
            double z
    ) {

        return Math.abs(switch (direction) {

            case DOWN -> y;
            case UP -> 1.0 - y;

            case NORTH -> z;
            case SOUTH -> 1.0 - z;

            case WEST -> x;
            case EAST -> 1.0 - x;
        });
    }

    /* ======================================================= */
    /* CHANGE PATTERN                                          */
    /* ======================================================= */

    public InteractionResult cyclePattern(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            Direction face,
            ChalkColor color,
            boolean backwards
    ) {

        if (face == null) {
            return InteractionResult.FAIL;
        }

        if (!player.mayBuild()
                || !level.mayInteract(player, pos)) {

            return InteractionResult.FAIL;
        }

        if (!isFacePresent(state, face)) {
            return InteractionResult.FAIL;
        }

        if (!(level.getBlockEntity(pos)
                instanceof ChalkMarkBlockEntity chalk)) {

            return InteractionResult.FAIL;
        }

        ChalkFace current = chalk.getFace(face);

        if (current == null || current.color() != color) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide()) {

            ChalkFace next = backwards
                    ? current.previous()
                    : current.next();

            chalk.setFace(face, next);
        }

        return InteractionResult.SUCCESS;
    }

    /* ======================================================= */
    /* RIGHT CLICK WITH ITEM                                   */
    /* ======================================================= */

    @Override
    protected InteractionResult useItemOn(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hitResult
    ) {

        if (!(stack.getItem() instanceof ChalkStickItem chalk)) {
            return InteractionResult.PASS;
        }

        Direction face = getTargetFace(
                state,
                pos,
                hitResult.getDirection(),
                hitResult.getLocation()
        );

        return cyclePattern(
                state,
                level,
                pos,
                player,
                face,
                chalk.getColor(),
                player.isShiftKeyDown()
        );
    }

    /* ======================================================= */
    /* RIGHT CLICK WITHOUT ITEM                                */
    /* ======================================================= */

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult
    ) {
        return InteractionResult.PASS;
    }

    /* ======================================================= */
    /* REMOVE INDIVIDUAL FACE                                  */
    /* ======================================================= */

    public static boolean eraseFace(
            Level level,
            BlockPos pos,
            Direction face
    ) {

        if (level.isClientSide() || face == null) {
            return false;
        }

        BlockState state = level.getBlockState(pos);

        if (!isFacePresent(state, face)) {
            return false;
        }

        BlockState newState = state.setValue(
                getFaceProperty(face),
                false
        );

        // Remove the entire block if no marks remain

        if (!hasMarks(newState)) {

            BlockState replacement =
                    state.getValue(WATERLOGGED)
                            ? Blocks.WATER.defaultBlockState()
                            : Blocks.AIR.defaultBlockState();

            return level.setBlock(
                    pos,
                    replacement,
                    Block.UPDATE_ALL
            );
        }

        // Remove only the selected face

        if (!level.setBlock(
                pos,
                newState,
                Block.UPDATE_ALL
        )) {
            return false;
        }

        if (level.getBlockEntity(pos)
                instanceof ChalkMarkBlockEntity chalk) {

            chalk.removeFace(face);
        }

        return true;
    }
}