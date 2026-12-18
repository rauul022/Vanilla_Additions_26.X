package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.block.custom.CopperRailBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import static com.ragon.vanillaadditions.event.ItemInteractionHelper.accept;

public final class CopperRailEvents {

    private CopperRailEvents() {}

    public static void interactBlock(
            PlayerInteractEvent.RightClickBlock event
    ) {

        Player player = event.getEntity();
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        ItemStack stack = event.getItemStack();

        if (!(state.getBlock() instanceof CopperRailBlock rail)) {
            return;
        }

        boolean wax = stack.is(Items.HONEYCOMB)
                && !rail.waxed;

        boolean axe = stack.is(ItemTags.AXES)
                && (rail.waxed || rail.oxidation > 0);

        if (!wax && !axe) {
            return;
        }

        if (!level.isClientSide()) {

            // Determine the new oxidation and waxing state
            int newOxidation = rail.oxidation;
            boolean newWaxed = rail.waxed;

            if (wax) {
                newWaxed = true;
            } else if (rail.waxed) {
                newWaxed = false;
            } else {
                newOxidation--;
            }

            // Replace the rail while preserving its properties
            level.setBlock(
                    pos,
                    rail.variant(
                            state,
                            newOxidation,
                            newWaxed
                    ),
                    Block.UPDATE_ALL
            );

            // Consume honeycomb
            if (wax && !player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            // Damage the axe
            if (axe && !player.getAbilities().instabuild) {

                EquipmentSlot slot =
                        event.getHand() == InteractionHand.MAIN_HAND
                                ? EquipmentSlot.MAINHAND
                                : EquipmentSlot.OFFHAND;

                stack.hurtAndBreak(1, player, slot);
            }
        }

        accept(event);
    }
}