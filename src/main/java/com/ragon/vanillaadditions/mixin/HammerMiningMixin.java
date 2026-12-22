package com.ragon.vanillaadditions.mixin;

import com.ragon.vanillaadditions.VanillaAdditions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerGameMode.class)
public abstract class HammerMiningMixin {
    @Shadow @Final protected ServerPlayer player;
    @Unique private static final TagKey<Item> VA_HAMMERS = TagKey.create(Registries.ITEM,
            Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, "hammers"));
    @Unique private static final ResourceKey<Enchantment> VA_EXPANSION = ResourceKey.create(
            Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, "expansion"));
    @Unique private Direction.Axis va$axis;
    @Unique private BlockPos va$target;
    @Unique private ItemStack va$tool;
    @Unique private boolean va$mining;

    // STOP_DESTROY_BLOCK does not always carry the original face.
    @Inject(method = "handleBlockBreakAction", at = @At("HEAD"))
    private void va$rememberFace(BlockPos pos, ServerboundPlayerActionPacket.Action action,
                                 Direction face, int maxY, int sequence, CallbackInfo ci) {
        if (action == ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK) {
            va$target = pos.immutable();
            va$axis = face.getAxis();
        } else if (action == ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK) {
            va$target = null;
        }
    }

    @Inject(method = "destroyBlock", at = @At("HEAD"))
    private void va$prepare(BlockPos pos, CallbackInfoReturnable<Boolean> ci) {
        if (va$mining) return;
        va$tool = null;
        if (!pos.equals(va$target) || player.isShiftKeyDown() || player.isSpectator()) return;
        va$target = null;
        var tool = player.getMainHandItem();
        if (!tool.is(VA_HAMMERS)) return;
        var state = player.level().getBlockState(pos);
        if (state.is(BlockTags.MINEABLE_WITH_PICKAXE) && tool.isCorrectToolForDrops(state)) va$tool = tool;
    }

    @Inject(method = "destroyBlock", at = @At("RETURN"))
    private void va$minePlane(BlockPos center, CallbackInfoReturnable<Boolean> ci) {
        if (va$mining || va$tool == null) return;
        var tool = va$tool;
        va$tool = null;
        var level = player.level();
        if (!ci.getReturnValue() || tool.isEmpty() || !level.getBlockState(center).isAir()
                && level.getFluidState(center).isEmpty()) return;
        int radius = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(VA_EXPANSION)
                .map(e -> tool.getEnchantmentLevel(e) > 0 ? 2 : 1).orElse(1);
        va$mining = true;
        try {
            for (int u = -radius; u <= radius; u++) {
                for (int v = -radius; v <= radius; v++) {
                    if (u == 0 && v == 0) continue;
                    if (tool.isEmpty() || player.getMainHandItem() != tool) return;
                    BlockPos pos = switch (va$axis) {
                        case X -> center.offset(0, v, u);
                        case Y -> center.offset(u, 0, v);
                        case Z -> center.offset(u, v, 0);
                    };
                    if (!level.isInWorldBounds(pos) || !level.hasChunkAt(pos)
                            || !level.getWorldBorder().isWithinBounds(pos)) continue;
                    var state = level.getBlockState(pos);
                    if (!state.is(BlockTags.MINEABLE_WITH_PICKAXE) || state.hasBlockEntity()
                            || state.getDestroySpeed(level, pos) < 0 || !tool.isCorrectToolForDrops(state)) continue;
                    // Go through NeoForge's break event, normal loot, tool damage and XP for every neighbour.
                    player.gameMode.destroyBlock(pos);
                }
            }
        } finally {
            va$mining = false;
        }
    }
}
