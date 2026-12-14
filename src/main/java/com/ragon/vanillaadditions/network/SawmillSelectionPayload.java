package com.ragon.vanillaadditions.network;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.menu.SawmillMenu;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SawmillSelectionPayload(
        int containerId,
        int recipeIndex
) implements CustomPacketPayload {

    public static final Type<SawmillSelectionPayload> TYPE =
            new Type<>(
                    Identifier.fromNamespaceAndPath(
                            VanillaAdditions.MOD_ID,
                            "sawmill_selection"
                    )
            );

    public static final StreamCodec<
            RegistryFriendlyByteBuf,
            SawmillSelectionPayload
            > STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT,
            SawmillSelectionPayload::containerId,
            ByteBufCodecs.VAR_INT,
            SawmillSelectionPayload::recipeIndex,
            SawmillSelectionPayload::new
    );

    @Override
    public Type<SawmillSelectionPayload> type() {
        return TYPE;
    }

    public static void register(
            RegisterPayloadHandlersEvent event
    ) {

        event.registrar("1")
                .playToServer(
                        TYPE,
                        STREAM_CODEC,
                        SawmillSelectionPayload::handle
                );
    }

    private static void handle(
            SawmillSelectionPayload payload,
            IPayloadContext context
    ) {

        context.enqueueWork(() -> {

            VanillaAdditions.LOGGER.info(
                    "[SAWMILL SERVER] Received: {} | Container: {}",
                    payload.recipeIndex(),
                    payload.containerId()
            );

            if (!(context.player() instanceof ServerPlayer player)) {

                VanillaAdditions.LOGGER.warn(
                        "[SAWMILL SERVER] Rejected: not ServerPlayer"
                );

                return;
            }

            if (player.isSpectator()) {

                VanillaAdditions.LOGGER.warn(
                        "[SAWMILL SERVER] Rejected: spectator"
                );

                return;
            }

            if (!(player.containerMenu instanceof SawmillMenu menu)) {

                VanillaAdditions.LOGGER.warn(
                        "[SAWMILL SERVER] Rejected: wrong menu"
                );

                return;
            }

            if (menu.containerId != payload.containerId()) {

                VanillaAdditions.LOGGER.warn(
                        "[SAWMILL SERVER] Rejected: container ID mismatch"
                );

                return;
            }

            if (!menu.stillValid(player)) {

                VanillaAdditions.LOGGER.warn(
                        "[SAWMILL SERVER] Rejected: menu not valid"
                );

                return;
            }

            boolean accepted = menu.clickMenuButton(
                    player,
                    payload.recipeIndex()
            );

            VanillaAdditions.LOGGER.info(
                    "[SAWMILL SERVER] Accepted: {}",
                    accepted
            );
        });
    }
}