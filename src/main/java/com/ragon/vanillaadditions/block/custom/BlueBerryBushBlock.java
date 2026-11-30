package com.ragon.vanillaadditions.block.custom;

import com.ragon.vanillaadditions.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;

public class BlueBerryBushBlock extends SweetBerryBushBlock {

    public BlueBerryBushBlock(Properties properties) {
        super(properties);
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

        return new ItemStack(ModItems.BLUE_BERRIES.get());
    }

    /* ======================================================= */
    /* HARVEST BERRIES                                         */
    /* ======================================================= */

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult) {

        int age = state.getValue(AGE);

        // The bush is not ready to harvest
        if (age < 2) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {

            // Number of berries depending on growth stage
            int berries = level.getRandom().nextInt(2) + age - 1;

            // Drop blueberries
            Block.popResource(
                    level,
                    pos,
                    new ItemStack(ModItems.BLUE_BERRIES.get(), berries)
            );

            // Play harvesting sound
            level.playSound(
                    null,
                    pos,
                    SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES,
                    SoundSource.BLOCKS,
                    1.0F,
                    0.8F + level.getRandom().nextFloat() * 0.4F
            );

            // Reset growth stage
            BlockState newState = state.setValue(AGE, 1);

            level.setBlock(pos, newState, Block.UPDATE_CLIENTS);

            level.gameEvent(
                    GameEvent.BLOCK_CHANGE,
                    pos,
                    GameEvent.Context.of(player, newState)
            );
        }

        return InteractionResult.SUCCESS;
    }
}
