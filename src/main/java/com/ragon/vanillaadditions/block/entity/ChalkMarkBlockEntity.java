package com.ragon.vanillaadditions.block.entity;

import com.ragon.vanillaadditions.block.custom.ChalkColor;
import com.ragon.vanillaadditions.block.custom.ChalkFace;
import com.ragon.vanillaadditions.block.custom.ChalkMarkBlock;
import com.ragon.vanillaadditions.block.custom.ChalkPattern;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import net.neoforged.neoforge.model.data.ModelData;
import net.neoforged.neoforge.model.data.ModelProperty;
import net.minecraft.core.HolderGetter;

import java.util.EnumMap;
import java.util.Map;

public class ChalkMarkBlockEntity extends BlockEntity {

    /* ======================================================= */
    /* MODEL DATA                                              */
    /* ======================================================= */

    public static final ModelProperty<Map<Direction, ChalkFace>>
            CHALK_FACES = new ModelProperty<>();

    /* ======================================================= */
    /* STORED FACES                                            */
    /* ======================================================= */

    private final Map<Direction, ChalkFace> faces =
            new EnumMap<>(Direction.class);

    private volatile Map<Direction, ChalkFace> renderFaces =
            Map.of();

    public ChalkMarkBlockEntity(
            BlockPos pos,
            BlockState state
    ) {
        super(
                ModBlockEntities.CHALK_MARK_BE.get(),
                pos,
                state
        );
    }

    /* ======================================================= */
    /* GETTERS                                                 */
    /* ======================================================= */

    public ChalkFace getFace(Direction direction) {

        if (!ChalkMarkBlock.isFacePresent(
                getBlockState(),
                direction
        )) {
            return null;
        }

        return faces.get(direction);
    }

    public Map<Direction, ChalkFace> getFaces() {

        return Map.copyOf(faces);
    }

    /* ======================================================= */
    /* MODIFY FACES                                            */
    /* ======================================================= */

    public void setFace(
            Direction direction,
            ChalkFace face
    ) {

        // Clean old faces whose support has disappeared

        faces.keySet().removeIf(
                storedDirection ->
                        !ChalkMarkBlock.isFacePresent(
                                getBlockState(),
                                storedDirection
                        )
        );

        faces.put(direction, face);

        updateChalk();
    }

    public void removeFace(Direction direction) {

        faces.remove(direction);

        updateChalk();
    }

    /* ======================================================= */
    /* UPDATE                                                  */
    /* ======================================================= */

    private void updateChalk() {

        renderFaces = Map.copyOf(faces);

        setChanged();

        if (level != null) {

            if (level.isClientSide()) {

                requestModelDataUpdate();

            } else {

                level.sendBlockUpdated(
                        worldPosition,
                        getBlockState(),
                        getBlockState(),
                        Block.UPDATE_CLIENTS
                );
            }
        }
    }

    /* ======================================================= */
    /* MODEL DATA                                              */
    /* ======================================================= */

    @Override
    public ModelData getModelData() {

        return ModelData.builder()

                .with(
                        CHALK_FACES,
                        renderFaces
                )

                .build();
    }

    /* ======================================================= */
    /* SAVE DATA                                               */
    /* ======================================================= */

    @Override
    protected void saveAdditional(ValueOutput output) {

        super.saveAdditional(output);

        for (Direction direction : Direction.values()) {

            ChalkFace face = getFace(direction);

            if (face == null) {
                continue;
            }

            String prefix =
                    direction.getSerializedName();

            output.putString(
                    prefix + "_color",
                    face.color().getSerializedName()
            );

            output.putString(
                    prefix + "_pattern",
                    face.pattern().getSerializedName()
            );
        }
    }

    /* ======================================================= */
    /* LOAD DATA                                               */
    /* ======================================================= */

    @Override
    protected void loadAdditional(ValueInput input) {

        super.loadAdditional(input);

        faces.clear();

        for (Direction direction : Direction.values()) {

            String prefix =
                    direction.getSerializedName();

            String colorName = input.getStringOr(
                    prefix + "_color",
                    ""
            );

            String patternName = input.getStringOr(
                    prefix + "_pattern",
                    ""
            );

            if (colorName.isEmpty()
                    || patternName.isEmpty()) {

                continue;
            }

            ChalkColor color =
                    ChalkColor.fromName(colorName);

            ChalkPattern pattern =
                    getPatternFromName(patternName);

            faces.put(
                    direction,
                    new ChalkFace(color, pattern)
            );
        }

        renderFaces = Map.copyOf(faces);

        if (level != null && level.isClientSide()) {
            requestModelDataUpdate();
        }
    }

    private ChalkPattern getPatternFromName(String name) {

        for (ChalkPattern pattern : ChalkPattern.values()) {

            if (pattern.getSerializedName().equals(name)) {
                return pattern;
            }
        }

        return ChalkPattern.DOT;
    }

    /* ======================================================= */
    /* CLIENT SYNCHRONIZATION                                  */
    /* ======================================================= */

    @Override
    public CompoundTag getUpdateTag(
            HolderGetter.Provider registries
    ) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {

        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void onDataPacket(
            Connection connection,
            ValueInput input
    ) {

        super.onDataPacket(connection, input);

        requestModelDataUpdate();

        if (level != null && level.isClientSide()) {

            level.sendBlockUpdated(
                    worldPosition,
                    getBlockState(),
                    getBlockState(),
                    Block.UPDATE_CLIENTS
            );
        }
    }
}
