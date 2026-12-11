package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.block.entity.PedestalBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.util.Prediction;

public class PedestalBlock extends Block implements EntityBlock {

    public static final VoxelShape SHAPE =
            Block.box(2, 0, 2, 14, 13, 14);

    public PedestalBlock(Properties properties) {
        super(properties);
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

        return SHAPE;
    }

    /* ======================================================= */
    /* BLOCK ENTITY                                            */
    /* ======================================================= */

    @Override
    public BlockEntity newBlockEntity(
            BlockPos pos,
            BlockState state) {

        return new PedestalBlockEntity(pos, state);
    }

    /* ======================================================= */
    /* INSERT / SWAP ITEM                                      */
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

        if (stack.isEmpty()) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }

        if (level.getBlockEntity(pos)
                instanceof PedestalBlockEntity pedestal) {

            if (!level.isClientSide()) {

                // Extract previous item
                ItemStack previousItem = pedestal.removeItem();

                // Insert new item
                pedestal.setItem(stack);

                // Consume one item from player's hand
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }

                // Return previous item to player
                if (!previousItem.isEmpty()) {

                    if (stack.isEmpty()) {

                        // Return directly to player's hand
                        player.setItemInHand(hand, previousItem);

                    } else {

                        // Return to inventory or drop on ground
                        player.getInventory()
                                .placeItemBackInInventory(
                                        previousItem,
                                        Prediction.SERVER_ONLY
                                );
                    }
                }
            }

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    /* ======================================================= */
    /* REMOVE ITEM                                             */
    /* ======================================================= */

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult) {

        if (!player.getMainHandItem().isEmpty()) {
            return InteractionResult.PASS;
        }

        if (level.getBlockEntity(pos)
                instanceof PedestalBlockEntity pedestal) {

            if (!pedestal.isEmpty()) {

                if (!level.isClientSide()) {

                    // Extract item from pedestal
                    ItemStack previousItem = pedestal.removeItem();

                    // Return item directly to player's hand
                    player.setItemInHand(
                            InteractionHand.MAIN_HAND,
                            previousItem
                    );
                }

                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.PASS;
    }
}
