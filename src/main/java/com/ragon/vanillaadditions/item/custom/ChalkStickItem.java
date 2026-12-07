package com.ragon.vanillaadditions.item.custom;

import com.ragon.vanillaadditions.block.custom.ChalkMarkBlock;
import com.ragon.vanillaadditions.block.custom.ChalkPattern;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class ChalkStickItem extends Item {

    private final Supplier<? extends ChalkMarkBlock> chalkMark;

    public ChalkStickItem(
            Properties properties,
            Supplier<? extends ChalkMarkBlock> chalkMark
    ) {
        super(properties);
        this.chalkMark = chalkMark;
    }

    public ChalkMarkBlock getChalkMarkBlock() {
        return chalkMark.get();
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {

        Level level = context.getLevel();
        Player player = context.getPlayer();

        if (player == null) {
            return InteractionResult.PASS;
        }

        BlockPos clickedPos = context.getClickedPos();
        Direction clickedFace = context.getClickedFace();

        BlockState clickedState =
                level.getBlockState(clickedPos);

        /* =================================================== */
        /* EXISTING CHALK MARK                                 */
        /* =================================================== */

        if (clickedState.getBlock() instanceof ChalkMarkBlock mark) {

            if (mark == getChalkMarkBlock()) {

                return mark.cyclePattern(
                        clickedState,
                        level,
                        clickedPos,
                        player,
                        context.isSecondaryUseActive()
                );
            }

            return InteractionResult.FAIL;
        }

        /* =================================================== */
        /* PLACEMENT POSITION                                  */
        /* =================================================== */

        BlockPos placePos =
                clickedPos.relative(clickedFace);

        if (!level.isInWorldBounds(placePos)) {
            return InteractionResult.FAIL;
        }

        if (!player.mayUseItemAt(
                placePos,
                clickedFace,
                context.getItemInHand()
        )) {
            return InteractionResult.FAIL;
        }

        if (!level.mayInteract(player, placePos)) {
            return InteractionResult.FAIL;
        }

        if (!level.getBlockState(placePos).isAir()) {
            return InteractionResult.FAIL;
        }

        /* =================================================== */
        /* CREATE CHALK MARK                                   */
        /* =================================================== */

        BlockState markState =
                getChalkMarkBlock()
                        .defaultBlockState()
                        .setValue(
                                ChalkMarkBlock.PATTERN,
                                ChalkPattern.DOT
                        )
                        .setValue(
                                ChalkMarkBlock.FACING,
                                clickedFace
                        );

        if (!markState.canSurvive(level, placePos)) {
            return InteractionResult.FAIL;
        }

        /* =================================================== */
        /* PLACE AND DAMAGE ITEM                               */
        /* =================================================== */

        if (!level.isClientSide()) {

            boolean placed = level.setBlock(
                    placePos,
                    markState,
                    Block.UPDATE_ALL
            );

            if (!placed) {
                return InteractionResult.FAIL;
            }

            if (!player.isCreative()) {
                context.getItemInHand().hurtAndBreak(
                        1,
                        player,
                        context.getHand()
                );
            }
        }

        return InteractionResult.SUCCESS;
    }
}
