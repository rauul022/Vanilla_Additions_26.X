package com.ragon.vanillaadditions.event;

import com.ragon.vanillaadditions.block.ModTerrain;
import com.ragon.vanillaadditions.block.ModTerrain.Soil;
import com.ragon.vanillaadditions.block.custom.FarmlandSlabBlock;
import com.ragon.vanillaadditions.block.custom.TerrainRules;
import com.ragon.vanillaadditions.block.custom.TerrainSlabBlock;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class TerrainToolEvents {
    private TerrainToolEvents() {}

    public static void interact(PlayerInteractEvent.RightClickBlock event) {
        var world = event.getLevel();
        var pos = event.getPos();
        var from = world.getBlockState(pos);
        Soil soil = TerrainRules.soil(from);
        if (soil == null) return;
        var player = event.getEntity();
        if (player.isSpectator() || !player.mayBuild() || event.getFace() == Direction.DOWN) return;
        var tool = event.getItemStack();
        boolean shovel = tool.is(ItemTags.SHOVELS);
        if (!shovel && !tool.is(ItemTags.HOES)) return;
        if (!world.isEmptyBlock(pos.above())) return;
        BlockState to;
        if (shovel) {
            switch (soil) {
                case GRASS, DIRT, ROOTED, COARSE, PODZOL, MYCELIUM -> to = Soil.PATH.matching(from);
                default -> { return; }
            }
        } else if (soil == Soil.ROOTED || soil == Soil.COARSE) {
            to = Soil.DIRT.matching(from);
        } else if (from.getBlock() instanceof TerrainSlabBlock &&
                (soil == Soil.DIRT || soil == Soil.GRASS || soil == Soil.PATH)) {
            to = FarmlandSlabBlock.hydrate(ModTerrain.FARM.get().withPropertiesOf(from));
        } else return;

        if (!world.mayInteract(player, pos)) return;
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        if (!(world instanceof ServerLevel server) || !server.setBlockAndUpdate(pos, to)) return;
        server.playSound(null, pos, (shovel ? SoundEvents.SHOVEL_FLATTEN : SoundEvents.HOE_TILL).value(),
                SoundSource.BLOCKS, 1.0F, 1.0F);
        if (!shovel && soil == Soil.ROOTED)
            Block.popResource(server, pos, new ItemStack(Items.HANGING_ROOTS));
        server.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
        tool.hurtAndBreak(1, player, event.getHand());
    }
}
