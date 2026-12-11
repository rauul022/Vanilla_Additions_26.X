package com.ragon.vanillaadditions.block.custom;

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
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CoffeePlantBlock extends DoublePlantBlock implements BonemealableBlock {
    public static final int MAX_AGE = 6, DOUBLE_HEIGHT_AGE = 3, RESET_AGE = 3;
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, MAX_AGE);
    private static final VoxelShape SMALL = Block.box(3, 0, 3, 13, 8, 13);
    private static final VoxelShape MEDIUM = Block.box(1, 0, 1, 15, 13, 15);
    private static final VoxelShape FULL = Block.box(0, 0, 0, 16, 16, 16);

    public CoffeePlantBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(AGE, 0).setValue(HALF, DoubleBlockHalf.LOWER));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder); builder.add(AGE);
    }
    private static boolean lower(BlockState s) { return s.getValue(HALF) == DoubleBlockHalf.LOWER; }
    private boolean isLower(BlockState s) { return s.is(this) && lower(s); }
    private boolean isUpper(BlockState s) { return s.is(this) && !lower(s); }
    private static BlockPos root(BlockPos p, BlockState s) { return lower(s) ? p : p.below(); }
    @Override public BlockState getStateForPlacement(BlockPlaceContext c) {
        BlockState s = defaultBlockState();
        return s.canSurvive(c.getLevel(), c.getClickedPos()) ? s : null;
    }
    @Override public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        // Unlike DoublePlantBlock, no upper half at initial placement.
    }
    @Override protected VoxelShape getShape(BlockState s, BlockGetter level, BlockPos p, CollisionContext c) {
        return switch (s.getValue(AGE)) { case 0 -> SMALL; case 1 -> MEDIUM; default -> FULL; };
    }
    @Override protected boolean canSurvive(BlockState s, LevelReader level, BlockPos p) {
        if (lower(s)) return super.canSurvive(s, level, p);
        BlockState below = level.getBlockState(p.below());
        return s.getValue(AGE) >= DOUBLE_HEIGHT_AGE && isLower(below) && below.getValue(AGE) >= DOUBLE_HEIGHT_AGE;
    }
    private boolean valid(LevelReader l, BlockPos p, BlockState s) {
        if (!canSurvive(s,l,p)) return false;
        int age = s.getValue(AGE);
        if (lower(s) && age < DOUBLE_HEIGHT_AGE) return true;
        BlockState other = l.getBlockState(lower(s) ? p.above() : p.below());
        return (lower(s) ? isUpper(other) : isLower(other)) && other.getValue(AGE) == age;
    }
    @Override protected BlockState updateShape(BlockState s, LevelReader l, ScheduledTickAccess ticks, BlockPos p,
            Direction d, BlockPos otherPos, BlockState other, RandomSource random) {
        if (!lower(s) && !canSurvive(s,l,p)) return Blocks.AIR.defaultBlockState();
        if (!valid(l,p,s)) ticks.scheduleTick(p,this,1);
        return s;
    }
    @Override protected void tick(BlockState s, ServerLevel l, BlockPos p, RandomSource random) {
        BlockState now = l.getBlockState(p);
        if (now.is(this) && !valid(l,p,now)) l.destroyBlock(p, lower(now));
    }
    private boolean canGrow(LevelReader l, BlockPos p, BlockState s) {
        if (!isLower(s) || !valid(l,p,s) || s.getValue(AGE) >= MAX_AGE) return false;
        return s.getValue(AGE) != DOUBLE_HEIGHT_AGE - 1 || (!l.isOutsideBuildHeight(p.above()) && l.getBlockState(p.above()).isAir());
    }
    private void setAge(Level l, BlockPos p, BlockState s, int age) {
        l.setBlock(p,s.setValue(AGE,age),Block.UPDATE_ALL);
        if (age >= DOUBLE_HEIGHT_AGE) l.setBlock(p.above(),defaultBlockState().setValue(AGE,age).setValue(HALF,DoubleBlockHalf.UPPER),Block.UPDATE_ALL);
    }
    private void grow(ServerLevel l, BlockPos p, BlockState s) {
        if (canGrow(l,p,s)) setAge(l,p,s,s.getValue(AGE)+1);
    }
    @Override protected boolean isRandomlyTicking(BlockState s) { return lower(s) && s.getValue(AGE)<MAX_AGE; }
    @Override protected void randomTick(BlockState s, ServerLevel l, BlockPos p, RandomSource r) {
        if (lower(s) && r.nextInt(5)==0 && l.getMaxLocalRawBrightness(p.above())>=9) grow(l,p,s);
    }

    @Override
    public boolean isValidBonemealTarget(
            LevelReader l, BlockPos p, BlockState s,
            BonemealSource source
    ) {
        BlockPos r = root(p, s);
        return canGrow(l, r, l.getBlockState(r));
    }

    @Override
    public boolean isBonemealSuccess(
            Level l, RandomSource random,
            BlockPos p, BlockState s,
            BonemealSource source
    ) {
        return true;
    }

    @Override
    public void performBonemeal(
            ServerLevel l, RandomSource random,
            BlockPos p, BlockState s,
            BonemealSource source
    ) {
        BlockPos r = root(p, s);
        grow(l, r, l.getBlockState(r));
    }

    @Override protected ItemStack getCloneItemStack(LevelReader l, BlockPos p, BlockState s, boolean includeData) {
        return new ItemStack(ModItems.COFFEE_CHERRY.get());
    }
    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState s, Level l, BlockPos p, Player player, InteractionHand hand, BlockHitResult hit) {
        BlockState r=l.getBlockState(root(p,s));
        if (!isLower(r) || (stack.is(Items.BONE_MEAL) && r.getValue(AGE)<MAX_AGE)) return InteractionResult.PASS;
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }
    @Override protected InteractionResult useWithoutItem(BlockState s, Level l, BlockPos p, Player player, BlockHitResult hit) {
        BlockPos r=root(p,s); BlockState rs=l.getBlockState(r);
        if (!isLower(rs) || rs.getValue(AGE)!=MAX_AGE || !valid(l,r,rs)) return InteractionResult.PASS;
        if (!l.isClientSide()) {
            setAge(l,r,rs,RESET_AGE);
            Block.popResource(l,p,new ItemStack(ModItems.COFFEE_CHERRY.get(),2+l.getRandom().nextInt(3)));
            l.playSound(null,r,SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES,SoundSource.BLOCKS,1f,0.8f+l.getRandom().nextFloat()*0.4f);
            l.gameEvent(GameEvent.BLOCK_CHANGE,r,GameEvent.Context.of(player,l.getBlockState(r)));
        }
        return InteractionResult.SUCCESS;
    }
}
