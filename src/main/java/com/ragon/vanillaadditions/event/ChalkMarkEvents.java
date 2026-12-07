package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.block.custom.ChalkMarkBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = "vanillaadditions")
public class ChalkMarkEvents {

    @SubscribeEvent
    public static void onLeftClickBlock(
            PlayerInteractEvent.LeftClickBlock event
    ) {

        Level level = event.getLevel();

        Player player = event.getEntity();

        BlockPos pos = event.getPos();

        BlockState state = level.getBlockState(pos);

        /* =================================================== */
        /* ONLY CHALK MARKS                                    */
        /* =================================================== */

        if (!(state.getBlock()
                instanceof ChalkMarkBlock)) {

            return;
        }

        /* =================================================== */
        /* CANCEL NORMAL BLOCK DESTRUCTION                     */
        /* =================================================== */

        event.setCanceled(true);

        /* =================================================== */
        /* ONLY HANDLE INITIAL LEFT CLICK                      */
        /* =================================================== */

        if (event.getAction()
                != PlayerInteractEvent.LeftClickBlock.Action.START) {

            return;
        }

        /* =================================================== */
        /* SERVER SIDE ONLY                                    */
        /* =================================================== */

        if (level.isClientSide()) {

            return;
        }

        if (player.isSpectator()
                || !player.mayBuild()
                || !level.mayInteract(player, pos)) {

            return;
        }

        /* =================================================== */
        /* DETERMINE WHICH FACE IS TARGETED                    */
        /* =================================================== */

        HitResult hit = player.pick(

                player.blockInteractionRange(),

                1.0F,

                false
        );

        if (!(hit instanceof BlockHitResult blockHit)) {

            return;
        }

        if (hit.getType() != HitResult.Type.BLOCK) {

            return;
        }

        if (!blockHit.getBlockPos().equals(pos)) {

            return;
        }

        Direction face = ChalkMarkBlock.getTargetFace(

                state,

                pos,

                blockHit.getDirection(),

                blockHit.getLocation()
        );

        if (face == null) {

            return;
        }

        /* =================================================== */
        /* ERASE ONLY THE SELECTED FACE                        */
        /* =================================================== */

        ChalkMarkBlock.eraseFace(

                level,

                pos,

                face
        );
    }
}