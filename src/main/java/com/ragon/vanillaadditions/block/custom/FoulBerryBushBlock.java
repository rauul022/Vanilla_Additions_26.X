package com.ragon.vanillaadditions.block.custom;

import com.mojang.serialization.MapCodec;
import com.ragon.vanillaadditions.item.ModItems;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FoulBerryBushBlock extends DoublePlantBlock
        implements BonemealableBlock {

    /* ======================================================= */
    /* CONSTANTS AND PROPERTIES                                */
    /* ======================================================= */

    public static final MapCodec<FoulBerryBushBlock> CODEC =
            simpleCodec(FoulBerryBushBlock::new);

    public static final int MAX_AGE = 5;
    public static final int DOUBLE_HEIGHT_AGE = 2;
    public static final int HARVEST_AGE = 4;
    public static final int RESET_AGE = 2;

    public static final IntegerProperty AGE =
            IntegerProperty.create("age", 0, MAX_AGE);

    /* ======================================================= */
    /* VOXEL SHAPES                                            */
    /* ======================================================= */

    private static final VoxelShape STAGE_0_SHAPE =
            Block.box(3, 0, 3, 13, 6, 13);

    private static final VoxelShape STAGE_1_SHAPE =
            Block.box(2, 0, 2, 14, 11, 14);

    private static final VoxelShape LOWER_SHAPE =
            Block.box(1, 0, 1, 15, 16, 15);

    private static final VoxelShape UPPER_SHAPE =
            Block.box(1, 0, 1, 15, 16, 15);

    /* ======================================================= */
    /* CONSTRUCTOR AND CODEC                                   */
    /* ======================================================= */

    public FoulBerryBushBlock(Properties properties) {
        super(properties);

        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(AGE, 0)
                        .setValue(HALF, DoubleBlockHalf.LOWER)
        );
    }

    @Override
    public MapCodec<FoulBerryBushBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder) {

        super.createBlockStateDefinition(builder);

        builder.add(AGE);
    }

    /* ======================================================= */
    /* BLOCK STATE UTILITIES                                   */
    /* ======================================================= */

    private static boolean isLower(BlockState state) {

        return state.getValue(HALF)
                == DoubleBlockHalf.LOWER;
    }

    private static boolean isDoubleHeight(int age) {

        return age >= DOUBLE_HEIGHT_AGE;
    }

    private static BlockPos getLowerPos(
            BlockPos pos,
            BlockState state) {

        return isLower(state) ? pos : pos.below();
    }

    private boolean isLowerHalf(BlockState state) {

        return state.is(this)
                && state.getValue(HALF)
                == DoubleBlockHalf.LOWER;
    }

    private boolean isUpperHalf(BlockState state) {

        return state.is(this)
                && state.getValue(HALF)
                == DoubleBlockHalf.UPPER;
    }

    /* ======================================================= */
    /* BLOCK PLACEMENT                                         */
    /* ======================================================= */

    @Override
    public BlockState getStateForPlacement(
            BlockPlaceContext context) {

        BlockState state = this.defaultBlockState()
                .setValue(AGE, 0)
                .setValue(HALF, DoubleBlockHalf.LOWER);

        return state.canSurvive(
                context.getLevel(),
                context.getClickedPos()
        ) ? state : null;
    }

    @Override
    public void setPlacedBy(
            Level level,
            BlockPos pos,
            BlockState state,
            LivingEntity placer,
            ItemStack stack) {

        // Only the lower half is placed initially.
        // The upper half appears at stage 2.
    }

    /* ======================================================= */
    /* BLOCK SHAPE                                             */
    /* ======================================================= */

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context) {

        if (!isLower(state)) {
            return UPPER_SHAPE;
        }

        return switch (state.getValue(AGE)) {

            case 0 -> STAGE_0_SHAPE;

            case 1 -> STAGE_1_SHAPE;

            default -> LOWER_SHAPE;
        };
    }

    /* ======================================================= */
    /* SURVIVAL                                                */
    /* ======================================================= */

    @Override
    protected boolean canSurvive(
            BlockState state,
            LevelReader level,
            BlockPos pos) {

        // Check the ground below the lower half.
        if (isLower(state)) {
            return super.canSurvive(state, level, pos);
        }

        // The upper half requires a valid lower half.
        BlockState lowerState =
                level.getBlockState(pos.below());

        return isDoubleHeight(state.getValue(AGE))
                && isLowerHalf(lowerState)
                && isDoubleHeight(lowerState.getValue(AGE));
    }

    private boolean isStructureValid(
            LevelReader level,
            BlockPos pos,
            BlockState state) {

        if (!canSurvive(state, level, pos)) {
            return false;
        }

        // Validate both halves of a double-height bush.
        if (isLower(state)
                && isDoubleHeight(state.getValue(AGE))) {

            BlockState upperState =
                    level.getBlockState(pos.above());

            return isUpperHalf(upperState)
                    && upperState.getValue(AGE)
                    == state.getValue(AGE);
        }

        // Validate the age of the upper half.
        if (!isLower(state)) {

            BlockState lowerState =
                    level.getBlockState(pos.below());

            return lowerState.getValue(AGE)
                    == state.getValue(AGE);
        }

        return true;
    }

    /* ======================================================= */
    /* NEIGHBOUR UPDATES                                       */
    /* ======================================================= */

    @Override
    protected BlockState updateShape(
            BlockState state,
            LevelReader level,
            ScheduledTickAccess ticks,
            BlockPos pos,
            Direction direction,
            BlockPos neighbourPos,
            BlockState neighbourState,
            RandomSource random) {

        // Remove an unsupported upper half.
        if (!isLower(state)
                && !canSurvive(state, level, pos)) {

            return Blocks.AIR.defaultBlockState();
        }

        // Delay structure validation to avoid destroying
        // the bush while both halves are being updated.
        if (!isStructureValid(level, pos, state)) {

            ticks.scheduleTick(pos, this, 1);
        }

        return state;
    }

    @Override
    protected void tick(
            BlockState state,
            ServerLevel level,
            BlockPos pos,
            RandomSource random) {

        BlockState currentState = level.getBlockState(pos);

        if (currentState.is(this)
                && !isStructureValid(level, pos, currentState)) {

            level.destroyBlock(
                    pos,
                    isLower(currentState)
            );
        }
    }

    /* ======================================================= */
    /* GROWTH CONDITIONS                                       */
    /* ======================================================= */

    private boolean canGrow(
            LevelReader level,
            BlockPos lowerPos,
            BlockState lowerState) {

        if (!isLowerHalf(lowerState)) {
            return false;
        }

        int age = lowerState.getValue(AGE);

        if (age >= MAX_AGE) {
            return false;
        }

        if (!isStructureValid(level, lowerPos, lowerState)) {
            return false;
        }

        // Stage 1 -> Stage 2 requires free space above.
        if (age == DOUBLE_HEIGHT_AGE - 1) {

            BlockPos upperPos = lowerPos.above();

            return !level.isOutsideBuildHeight(upperPos)
                    && level.getBlockState(upperPos).isAir();
        }

        return true;
    }

    /* ======================================================= */
    /* UPDATE PLANT AGE                                        */
    /* ======================================================= */

    private void setPlantAge(
            Level level,
            BlockPos lowerPos,
            BlockState lowerState,
            int newAge) {

        BlockPos upperPos = lowerPos.above();

        BlockState newLowerState = lowerState
                .setValue(AGE, newAge)
                .setValue(HALF, DoubleBlockHalf.LOWER);

        // Update the lower half.
        level.setBlock(
                lowerPos,
                newLowerState,
                Block.UPDATE_ALL
        );

        if (isDoubleHeight(newAge)) {

            // Create or update the upper half.
            BlockState newUpperState = this.defaultBlockState()
                    .setValue(AGE, newAge)
                    .setValue(HALF, DoubleBlockHalf.UPPER);

            level.setBlock(
                    upperPos,
                    newUpperState,
                    Block.UPDATE_ALL
            );

        } else {

            // Remove the upper half if the plant returns
            // to a single-height stage.
            if (isUpperHalf(level.getBlockState(upperPos))) {

                level.setBlock(
                        upperPos,
                        Blocks.AIR.defaultBlockState(),
                        Block.UPDATE_ALL
                                | Block.UPDATE_SUPPRESS_DROPS
                );
            }
        }
    }

    /* ======================================================= */
    /* GROWTH                                                  */
    /* ======================================================= */

    private void grow(
            ServerLevel level,
            BlockPos lowerPos,
            BlockState lowerState) {

        if (!canGrow(level, lowerPos, lowerState)) {
            return;
        }

        int newAge = lowerState.getValue(AGE) + 1;

        setPlantAge(
                level,
                lowerPos,
                lowerState,
                newAge
        );
    }

    /* ======================================================= */
    /* NATURAL GROWTH                                          */
    /* ======================================================= */

    @Override
    protected boolean isRandomlyTicking(BlockState state) {

        return isLower(state)
                && state.getValue(AGE) < MAX_AGE;
    }

    @Override
    protected void randomTick(
            BlockState state,
            ServerLevel level,
            BlockPos pos,
            RandomSource random) {

        if (isLower(state)
                && random.nextInt(5) == 0
                && level.getMaxLocalRawBrightness(pos.above()) >= 9) {

            grow(level, pos, state);
        }
    }

    /* ======================================================= */
    /* BONE MEAL                                               */
    /* ======================================================= */

    @Override
    public boolean isValidBonemealTarget(
            LevelReader level,
            BlockPos pos,
            BlockState state) {

        BlockPos lowerPos = getLowerPos(pos, state);

        BlockState lowerState =
                level.getBlockState(lowerPos);

        return canGrow(level, lowerPos, lowerState);
    }

    @Override
    public boolean isBonemealSuccess(
            Level level,
            RandomSource random,
            BlockPos pos,
            BlockState state) {

        return true;
    }

    @Override
    public void performBonemeal(
            ServerLevel level,
            RandomSource random,
            BlockPos pos,
            BlockState state) {

        BlockPos lowerPos = getLowerPos(pos, state);

        BlockState lowerState =
                level.getBlockState(lowerPos);

        grow(level, lowerPos, lowerState);
    }

    /* ======================================================= */
    /* PICK BLOCK                                              */
    /* ======================================================= */

    @Override
    protected ItemStack getCloneItemStack(
            LevelReader level,
            BlockPos pos,
            BlockState state,
            boolean includeData) {

        return new ItemStack(ModItems.FOUL_BERRIES.get());
    }

    /* ======================================================= */
    /* ITEM INTERACTION                                        */
    /* ======================================================= */

    @Override
    protected InteractionResult useItemOn(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hitResult) {

        BlockPos lowerPos = getLowerPos(pos, state);

        BlockState lowerState =
                level.getBlockState(lowerPos);

        if (!isLowerHalf(lowerState)) {
            return InteractionResult.PASS;
        }

        int age = lowerState.getValue(AGE);

        // Prioritize bone meal until the bush is fully grown.
        if (stack.is(Items.BONE_MEAL) && age < MAX_AGE) {

            return InteractionResult.PASS;
        }

        // Allow harvesting even when holding an item.
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    /* ======================================================= */
    /* HARVESTING                                              */
    /* ======================================================= */

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult) {

        // Find the lower half regardless of the clicked half.
        BlockPos lowerPos = getLowerPos(pos, state);

        BlockState lowerState =
                level.getBlockState(lowerPos);

        // Validate the lower half.
        if (!isLowerHalf(lowerState)) {

            return InteractionResult.PASS;
        }

        int age = lowerState.getValue(AGE);

        // Check growth stage and structure.
        if (age < HARVEST_AGE
                || !isStructureValid(level, lowerPos, lowerState)) {

            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {

            // Stage 4: 2-4 berries.
            // Stage 5: 4-6 berries.
            int berries = age == MAX_AGE
                    ? 4 + level.getRandom().nextInt(3)
                    : 2 + level.getRandom().nextInt(3);

            // Reset both halves to RESET_AGE.
            setPlantAge(
                    level,
                    lowerPos,
                    lowerState,
                    RESET_AGE
            );

            // Drop all berries only once.
            Block.popResource(
                    level,
                    pos,
                    new ItemStack(
                            ModItems.FOUL_BERRIES.get(),
                            berries
                    )
            );

            // Harvesting sound.
            level.playSound(
                    null,
                    lowerPos,
                    SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES,
                    SoundSource.BLOCKS,
                    1.0F,
                    0.8F + level.getRandom().nextFloat() * 0.4F
            );

            // Notify the game of the block change.
            level.gameEvent(
                    GameEvent.BLOCK_CHANGE,
                    lowerPos,
                    GameEvent.Context.of(
                            player,
                            level.getBlockState(lowerPos)
                    )
            );
        }

        return InteractionResult.SUCCESS;
    }
}
