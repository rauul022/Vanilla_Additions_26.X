package com.ragon.vanillaadditions.item.custom;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.custom.ChalkColor;
import com.ragon.vanillaadditions.block.custom.ChalkFace;
import com.ragon.vanillaadditions.block.custom.ChalkMarkBlock;
import com.ragon.vanillaadditions.block.custom.ChalkPattern;
import com.ragon.vanillaadditions.block.entity.ChalkMarkBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ChalkStickItem extends Item {

    private final ChalkColor color;

    public ChalkStickItem(
            Properties properties,
            ChalkColor color
    ) {

        super(properties);

        this.color = color;
    }

    public ChalkColor getColor() {
        return color;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {

        Level level = context.getLevel();
        Player player = context.getPlayer();

        if (player == null) {
            return InteractionResult.PASS;
        }

        if (!player.mayBuild()) {
            return InteractionResult.FAIL;
        }

        BlockPos clickedPos = context.getClickedPos();

        Direction clickedFace = context.getClickedFace();

        BlockState clickedState =
                level.getBlockState(clickedPos);

        /* =================================================== */
        /* EXISTING CHALK MARK                                 */
        /* =================================================== */

        if (clickedState.getBlock()
                instanceof ChalkMarkBlock chalk) {

            Direction targetFace =
                    ChalkMarkBlock.getTargetFace(
                            clickedState,
                            clickedPos,
                            clickedFace,
                            context.getClickLocation()
                    );

            return chalk.cyclePattern(
                    clickedState,
                    level,
                    clickedPos,
                    player,
                    targetFace,
                    color,
                    context.isSecondaryUseActive()
            );
        }

        /* =================================================== */
        /* PLACEMENT POSITION                                  */
        /* =================================================== */

        BlockPos placePos =
                clickedPos.relative(clickedFace);

        Direction supportDirection =
                clickedFace.getOpposite();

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

        if (!level.mayInteract(player, placePos)
                || !level.mayInteract(player, clickedPos)) {

            return InteractionResult.FAIL;
        }

        /* =================================================== */
        /* CHECK SUPPORT                                       */
        /* =================================================== */

        if (!MultifaceBlock.canAttachTo(
                level,
                placePos,
                supportDirection
        )) {
            return InteractionResult.FAIL;
        }

        /* =================================================== */
        /* GET EXISTING BLOCK STATE                            */
        /* =================================================== */

        BlockState existingState =
                level.getBlockState(placePos);

        BlockState newState;

        /* =================================================== */
        /* ADD A FACE TO AN EXISTING CHALK BLOCK                */
        /* =================================================== */

        if (existingState.getBlock()
                instanceof ChalkMarkBlock) {

            // The selected face already has a mark

            if (ChalkMarkBlock.isFacePresent(
                    existingState,
                    supportDirection
            )) {

                return InteractionResult.FAIL;
            }

            // Preserve all existing faces and add the new one

            newState = existingState.setValue(

                    MultifaceBlock.getFaceProperty(
                            supportDirection
                    ),

                    true
            );

            /* =================================================== */
            /* CREATE A NEW CHALK BLOCK                            */
            /* =================================================== */

        } else if (existingState.isAir()) {

            newState = ModBlocks.CHALK_MARK.get()

                    .defaultBlockState()

                    .setValue(

                            MultifaceBlock.getFaceProperty(
                                    supportDirection
                            ),

                            true
                    );

        } else {

            return InteractionResult.FAIL;
        }

        /* =================================================== */
        /* VALIDATE NEW STATE                                  */
        /* =================================================== */

        if (!newState.canSurvive(level, placePos)) {

            return InteractionResult.FAIL;
        }

        /* =================================================== */
        /* PLACE NEW FACE                                      */
        /* =================================================== */

        if (!level.isClientSide()) {

            boolean placed = level.setBlock(
                    placePos,
                    newState,
                    Block.UPDATE_ALL
            );

            if (!placed) {
                return InteractionResult.FAIL;
            }

            if (!(level.getBlockEntity(placePos)
                    instanceof ChalkMarkBlockEntity chalk)) {

                return InteractionResult.FAIL;
            }

            if (!ChalkMarkBlock.isFacePresent(
                    level.getBlockState(placePos),
                    supportDirection
            )) {

                return InteractionResult.FAIL;
            }

            /* =============================================== */
            /* STORE COLOR AND PATTERN                         */
            /* =============================================== */

            chalk.setFace(

                    supportDirection,

                    new ChalkFace(
                            color,
                            ChalkPattern.DOT
                    )
            );

            /* =============================================== */
            /* CONSUME DURABILITY                              */
            /* =============================================== */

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