/*
 * Geometry adapted from Pastel (Pastel-feat-1.2.x, mob_head/client/models).
 * Copyright: Pastel authors and contributors. LGPL v3 + Commons Clause 1.0.
 * Modified for Vanilla Additions, 2026-12-12: geometry only; namespaced
 * registration, renderer, textures and variant routing are separate.
 * See META-INF/licenses/pastel/LICENSE.md and GPL-3.txt.
 */
package com.ragon.vanillaadditions.client.head.geometry;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.model.object.skull.SkullModel;

public final class PastelHeadGeometry {
    private PastelHeadGeometry() {}

    public static LayerDefinition Allay() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-2.5F, -5.0F, -2.5F, 5.0F, 5.0F, 5.0F, CubeDeformation.NONE),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 32, 32);
    }

    public static LayerDefinition Armadillo() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition modelPartData3 = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, -4.0F, 0.0F)
            );
        modelPartData3
            .addOrReplaceChild(
                "head_cube",
                CubeListBuilder
                    .create()
                    .texOffs(43, 15)
                    .addBox(
                        -1.5F,
                        -1.0F,
                        -1.0F,
                        3.0F,
                        5.0F,
                        2.0F,
                        new CubeDeformation(0.0F)
                    ),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
            );
        PartDefinition modelPartData4 = modelPartData3
            .addOrReplaceChild(
                "right_ear",
                CubeListBuilder.create(),
                PartPose.offset(-1.0F, -1.0F, 0.0F)
            );
        modelPartData4
            .addOrReplaceChild(
                "right_ear_cube",
                CubeListBuilder
                    .create()
                    .texOffs(43, 10)
                    .addBox(
                        -2.0F,
                        -3.0F,
                        0.0F,
                        2.0F,
                        5.0F,
                        0.0F,
                        new CubeDeformation(0.0F)
                    ),
                PartPose.offsetAndRotation(-0.5F, 0.0F, -0.6F, 0.1886F, -0.3864F, -0.0718F)
            );
        PartDefinition modelPartData5 = modelPartData3
            .addOrReplaceChild(
                "left_ear",
                CubeListBuilder.create(),
                PartPose.offset(1.0F, -2.0F, 0.0F)
            );
        modelPartData5
            .addOrReplaceChild(
                "left_ear_cube",
                CubeListBuilder
                    .create()
                    .texOffs(47, 10)
                    .addBox(
                        0.0F,
                        -3.0F,
                        0.0F,
                        2.0F,
                        5.0F,
                        0.0F,
                        new CubeDeformation(0.0F)
                    ),
                PartPose.offsetAndRotation(0.5F, 1.0F, -0.6F, 0.1886F, 0.3864F, 0.0718F)
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Axolotl() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        CubeDeformation dilation = new CubeDeformation(0.001F);
        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 1)
                    .addBox(-4.0F, -5.0F, -3.0F, 8.0F, 5.0F, 5.0F, dilation),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "top_gills",
                CubeListBuilder
                    .create()
                    .texOffs(3, 37)
                    .addBox(-4.0F, -8.0F, 1.0F, 8.0F, 3.0F, 0.0F, dilation),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "left_gills",
                CubeListBuilder
                    .create()
                    .texOffs(0, 40)
                    .addBox(-7.0F, -7.0F, 1.0F, 3.0F, 7.0F, 0.0F, dilation),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "right_gills",
                CubeListBuilder
                    .create()
                    .texOffs(11, 40)
                    .addBox(4.0F, -7.0F, 1.0F, 3.0F, 7.0F, 0.0F, dilation),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Bat() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -3.0F,
                        -6.0F,
                        -3.0F,
                        6.0F,
                        6.0F,
                        6.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "right_ear",
                CubeListBuilder
                    .create()
                    .texOffs(24, 0)
                    .addBox(-4.0F, -9.0F, -2.0F, 3.0F, 4.0F, 1.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "left_ear",
                CubeListBuilder
                    .create()
                    .texOffs(24, 0)
                    .mirror()
                    .addBox(1.0F, -9.0F, -2.0F, 3.0F, 4.0F, 1.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Bear() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-3.5F, -7.0F, -3.5F, 7.0F, 7.0F, 7.0F)
                    .texOffs(0, 44)
                    .addBox(-2.5F, -3.0F, -6.5F, 5.0F, 3.0F, 3.0F)
                    .texOffs(26, 0)
                    .addBox(-4.5F, -8.0F, -1.5F, 2.0F, 2.0F, 1.0F)
                    .texOffs(26, 0)
                    .mirror()
                    .addBox(2.5F, -8.0F, -1.5F, 2.0F, 2.0F, 1.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 128, 64);
    }

    public static LayerDefinition Bee() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-3.5F, -7.0F, -5.0F, 7.0F, 7.0F, 10.0F)
                    .texOffs(2, 0)
                    .addBox(-1.5F, -7.0F, -8.0F, 0.0F, 2.0F, 3.0F)
                    .texOffs(3, 3)
                    .addBox(-1.5F, -7.0F, -8.0F, 0.0F, 2.0F, 3.0F)
                    .texOffs(3, 3)
                    .addBox(1.5F, -7.0F, -8.0F, 0.0F, 2.0F, 3.0F)
                    .texOffs(2, 0)
                    .addBox(1.5F, -7.0F, -8.0F, 0.0F, 2.0F, 3.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Blaze() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Breeze() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 32, 32);
    }

    public static LayerDefinition Camel() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(21, 0)
                    .addBox(-3.5F, -14.0F, -3.5F, 7.0F, 14.0F, 7.0F)
                    .texOffs(21, 0)
                    .addBox(-3.5F, 0.0F, -3.5F, 7.0F, 0.0F, 7.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "nose",
                CubeListBuilder
                    .create()
                    .texOffs(50, 0)
                    .addBox(-2.5F, -14.0F, -9.5F, 5.0F, 5.0F, 6.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "left_ear",
                CubeListBuilder
                    .create()
                    .texOffs(45, 0)
                    .addBox(-0.5F, 0.5F, -1.0F, 3.0F, 1.0F, 2.0F),
                PartPose.offset(3.0F, -14.0F, 2.0F)
            );
        head
            .addOrReplaceChild(
                "right_ear",
                CubeListBuilder
                    .create()
                    .texOffs(67, 0)
                    .addBox(-2.5F, 0.5F, -1.0F, 3.0F, 1.0F, 2.0F),
                PartPose.offset(-3.0F, -14.0F, 2.0F)
            );

        return LayerDefinition.create(modelData, 128, 128);
    }

    public static LayerDefinition Cat() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        CubeDeformation dilation = new CubeDeformation(0.01F);
        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .addBox(-2.5F, -4.0F, -2.5F, 5.0F, 4.0F, 5.0F, dilation)
                    .addBox(-1.5F, -2.001F, -3.5F, 3, 2, 2, dilation, 0, 24)
                    .addBox(-2.0F, -5.0F, 0.5F, 1, 1, 2, dilation, 0, 10)
                    .addBox(1.0F, -5.0F, 0.5F, 1, 1, 2, dilation, 6, 10),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Cow() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-4.0F, -8.0F, -3.0F, 8.0F, 8.0F, 6.0F)
                    .texOffs(22, 0)
                    .addBox(-5.0F, -9.0F, -1.0F, 1.0F, 3.0F, 1.0F)
                    .texOffs(22, 0)
                    .addBox(4.0F, -9.0F, -1.0F, 1.0F, 3.0F, 1.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Dolphin() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -4.0F,
                        -7.0F,
                        -3.0F,
                        8.0F,
                        7.0F,
                        6.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "nose",
                CubeListBuilder
                    .create()
                    .texOffs(0, 13)
                    .addBox(-1.0F, 2.0F, -7.0F, 2.0F, 2.0F, 4.0F),
                PartPose.offset(0.0F, -4.0F, 0.0F)
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Drowned() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        CubeDeformation dilation = new CubeDeformation(0.01F);
        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, dilation),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Enderman() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -4.0F,
                        -8.0F,
                        -4.0F,
                        8.0F,
                        8.0F,
                        8.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "jaw",
                CubeListBuilder
                    .create()
                    .texOffs(0, 16)
                    .addBox(
                        -4.0F,
                        -8.0F,
                        -4.0F,
                        8.0F,
                        8.0F,
                        8.0F,
                        new CubeDeformation(-0.5F)
                    ),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Endermite() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-2.0F, -3.0F, -3.0F, 4.0F, 3.0F, 2.0F)
                    .texOffs(0, 5)
                    .addBox(-3.0F, -4.0F, -1.0F, 6.0F, 4.0F, 5.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Fox() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(1, 5)
                    .addBox(-4.0F, -6.0F, -3.0F, 8.0F, 6.0F, 6.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "right_ear",
                CubeListBuilder
                    .create()
                    .texOffs(8, 1)
                    .addBox(-4.0F, -8.0F, -2.0F, 2.0F, 2.0F, 1.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "left_ear",
                CubeListBuilder
                    .create()
                    .texOffs(15, 1)
                    .addBox(2.0F, -8.0F, -2.0F, 2.0F, 2.0F, 1.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "nose",
                CubeListBuilder
                    .create()
                    .texOffs(6, 18)
                    .addBox(-2.0F, -1.99F, -6.0F, 4.0F, 2.0F, 3.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 48, 32);
    }

    public static LayerDefinition Frog() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(3, 1)
                    .addBox(-3.5F, -3.0F, -4.5F, 7.0F, 3.0F, 9.0F)
                    .texOffs(23, 22)
                    .addBox(-3.5F, -2.0F, -4.5F, 7.0F, 0.0F, 9.0F),
                PartPose.ZERO
            );

        PartDefinition face = head
            .addOrReplaceChild(
                "face",
                CubeListBuilder
                    .create()
                    .texOffs(23, 13)
                    .addBox(-3.5F, -1.0F, -7.0F, 7.0F, 0.0F, 9.0F)
                    .texOffs(0, 13)
                    .addBox(-3.5F, -2.0F, -7.0F, 7.0F, 3.0F, 9.0F),
                PartPose.offset(0.0F, -3.0F, 2.5F)
            );
        head
            .addOrReplaceChild(
                "tongue",
                CubeListBuilder
                    .create()
                    .texOffs(17, 13)
                    .addBox(-2.0F, 0.0F, -7.1F, 4.0F, 0.0F, 7.0F),
                PartPose.offset(0.0F, -2.01F, 4.5F)
            );
        face
            .addOrReplaceChild(
                "right_eye",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F),
                PartPose.offset(-2.0F, -3.0F, -4.5F)
            );
        face
            .addOrReplaceChild(
                "left_eye",
                CubeListBuilder
                    .create()
                    .texOffs(0, 5)
                    .addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F),
                PartPose.offset(2.0F, -3.0F, -4.5F)
            );
        head
            .addOrReplaceChild(
                "croaking_body",
                CubeListBuilder
                    .create()
                    .texOffs(26, 5)
                    .addBox(
                        -3.5F,
                        -0.1F,
                        -2.9F,
                        7.0F,
                        2.0F,
                        3.0F,
                        new CubeDeformation(-0.1F)
                    ),
                PartPose.offset(0.0F, -3.0F, -1.5F)
            );

        return LayerDefinition.create(modelData, 48, 48);
    }

    public static LayerDefinition Ghast() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-8.0F, -16.0F, -8.0F, 16.0F, 16.0F, 16.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Goat() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(12, 55)
                    .addBox(0.25F, -14.0F, -1.0F, 2.0F, 7.0F, 2.0F)
                    .texOffs(12, 55)
                    .addBox(-2.25F, -14.0F, -1.0F, 2.0F, 7.0F, 2.0F)
                    .texOffs(2, 61)
                    .addBox(-5.5F, -9.0F, -1.0F, 3.0F, 2.0F, 1.0F)
                    .texOffs(2, 61)
                    .addBox(2.5F, -9.0F, -1.0F, 3.0F, 2.0F, 1.0F, true)
                    .texOffs(23, 52)
                    .addBox(0.0F, -2.0F, -7.0F, 0.0F, 7.0F, 5.0F),
                PartPose.ZERO
            );

        head
            .addOrReplaceChild(
                "cube_r1",
                CubeListBuilder
                    .create()
                    .texOffs(34, 46)
                    .addBox(-2.0F, -4.0F, -5.0F, 5.0F, 7.0F, 10.0F),
                PartPose.offsetAndRotation(-0.5F, -3.5F, -2.0F, 0.7854F, 0.0F, 0.0F)
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Guardian() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder.create(),
                PartPose.ZERO
            );

        head
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-6.0F, -14.0F, -8.0F, 12.0F, 12.0F, 16.0F)
                    .texOffs(0, 28)
                    .addBox(-8.0F, -14.0F, -6.0F, 2.0F, 12.0F, 12.0F)
                    .texOffs(0, 28)
                    .addBox(6.0F, -14.0F, -6.0F, 2.0F, 12.0F, 12.0F, true)
                    .texOffs(16, 40)
                    .addBox(-6.0F, -16.0F, -6.0F, 12.0F, 2.0F, 12.0F)
                    .texOffs(16, 40)
                    .addBox(-6.0F, -2.0F, -6.0F, 12.0F, 2.0F, 12.0F),
                PartPose.ZERO
            );

        head
            .addOrReplaceChild(
                "eyes",
                CubeListBuilder
                    .create()
                    .texOffs(8, 0)
                    .addBox(-1.0F, 15.0F, 0.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, -24.0F, -8.25F)
            );

        PartDefinition spikes = head
            .addOrReplaceChild(
                "spikes",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, -8.0F, 0.0F)
            );
        spikes
            .addOrReplaceChild(
                "spike_r1",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.0F, -17.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.rotation(0.0F, 0.0F, -0.7854F)
            );
        spikes
            .addOrReplaceChild(
                "spike_r2",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.0F, -17.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.rotation(0.7854F, 0.0F, 0.0F)
            );
        spikes
            .addOrReplaceChild(
                "spike_r3",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.0F, -17.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.rotation(2.3562F, 0.0F, 0.0F)
            );
        spikes
            .addOrReplaceChild(
                "spike_r4",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.0F, -17.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.rotation(0.0F, 0.0F, 2.3562F)
            );
        spikes
            .addOrReplaceChild(
                "spike_r5",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.0F, -17.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.rotation(0.0F, 0.0F, -2.3562F)
            );
        spikes
            .addOrReplaceChild(
                "spike_r6",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.0F, -17.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.rotation(-2.3562F, 0.0F, 0.0F)
            );
        spikes
            .addOrReplaceChild(
                "spike_r7",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.0F, -17.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.rotation(-0.7854F, 0.0F, 0.0F)
            );
        spikes
            .addOrReplaceChild(
                "spike_r8",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.0F, -17.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.rotation(0.0F, 0.0F, 0.7854F)
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Hoglin() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder.create(),
                PartPose.offset(0, -1, 0)
            );
        head
            .addOrReplaceChild(
                "left_horn",
                CubeListBuilder
                    .create()
                    .texOffs(1, 13)
                    .addBox(1.0F, -11.0F, -8.0F, 2.0F, 11.0F, 2.0F),
                PartPose.offsetAndRotation(5.0F, -3.0F, 1.0F, 0.7854F, 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "right_horn",
                CubeListBuilder
                    .create()
                    .texOffs(10, 13)
                    .addBox(1.0F, -11.0F, -3.0F, 2.0F, 11.0F, 2.0F),
                PartPose.offsetAndRotation(-9.0F, 0.0F, -3.0F, 0.7854F, 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "left_ear",
                CubeListBuilder
                    .create()
                    .texOffs(1, 1)
                    .addBox(0.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F),
                PartPose.offsetAndRotation(7.0F, -9.0F, 2.0F, 0.7854F, -0.5236F, 0.5236F)
            );
        head
            .addOrReplaceChild(
                "right_ear",
                CubeListBuilder
                    .create()
                    .texOffs(1, 6)
                    .addBox(-6.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F),
                PartPose.offsetAndRotation(-7.0F, -9.0F, 2.0F, 0.7854F, 0.5236F, -0.5236F)
            );
        head
            .addOrReplaceChild(
                "skull",
                CubeListBuilder
                    .create()
                    .texOffs(61, 1)
                    .addBox(-9.0F, -6.0F, -8.0F, 14.0F, 6.0F, 19.0F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F)
            );

        return LayerDefinition.create(modelData, 128, 64);
    }

    public static LayerDefinition Horse() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 35)
                    .addBox(
                        -2.0F,
                        -6.0F,
                        -3.5F,
                        4.0F,
                        6.0F,
                        7.0F
                    ),
                PartPose.ZERO
            );
        PartDefinition face = head
            .addOrReplaceChild(
                "face",
                CubeListBuilder
                    .create()
                    .texOffs(0, 13)
                    .addBox(-3.0F, -11.0F, -3.5F, 6.0F, 5.0F, 7.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "mane",
                CubeListBuilder
                    .create()
                    .texOffs(56, 36)
                    .addBox(-1.0F, -11.0F, 3.51F, 2.0F, 10.0F, 2.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "upper_mouth",
                CubeListBuilder
                    .create()
                    .texOffs(0, 25)
                    .addBox(-2.0F, -11.0F, -8.5F, 4.0F, 5.0F, 5.0F),
                PartPose.ZERO
            );
        face
            .addOrReplaceChild(
                "left_ear",
                CubeListBuilder
                    .create()
                    .texOffs(19, 16)
                    .addBox(
                        0.55F,
                        -13.0F,
                        2.5F,
                        2.0F,
                        3.0F,
                        1.0F,
                        new CubeDeformation(-0.001F)
                    ),
                PartPose.ZERO
            );
        face
            .addOrReplaceChild(
                "right_ear",
                CubeListBuilder
                    .create()
                    .texOffs(19, 16)
                    .addBox(
                        -2.55F,
                        -13.0F,
                        2.5F,
                        2.0F,
                        3.0F,
                        1.0F,
                        new CubeDeformation(-0.001F)
                    ),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Illager() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "hat",
                CubeListBuilder
                    .create()
                    .texOffs(32, 0)
                    .addBox(
                        -4.0F,
                        -10.0F,
                        -4.0F,
                        8.0F,
                        12.0F,
                        8.0F,
                        new CubeDeformation(0.45F)
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "nose",
                CubeListBuilder
                    .create()
                    .texOffs(24, 0)
                    .addBox(-1.0F, -1.0F, -6.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offset(0.0F, -2.0F, 0.0F)
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition IronGolem() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F)
                    .texOffs(24, 0)
                    .addBox(-1.0F, -3.0F, -6.0F, 2.0F, 4.0F, 2.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 128, 128);
    }

    public static LayerDefinition Llama() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-2.0F, -8.0F, -7.0F, 4.0F, 4.0F, 9.0F)
                    .texOffs(17, 0)
                    .addBox(1.0F, -13.0F, -1.0F, 3.0F, 3.0F, 2.0F)
                    .texOffs(17, 0)
                    .addBox(-4.0F, -13.0F, -1.0F, 3.0F, 3.0F, 2.0F)
                    .texOffs(0, 14)
                    .addBox(-4.0F, -10.0F, -3.0F, 8.0F, 10.0F, 6.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 128, 64);
    }

    public static LayerDefinition Panda() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 6)
                    .addBox(-6.5F, -10.0F, -4.5F, 13.0F, 10.0F, 9.0F)
                    .texOffs(45, 16)
                    .addBox(-3.5F, -5.0F, -6.5F, 7.0F, 5.0F, 2.0F)
                    .texOffs(52, 25)
                    .addBox(3.5F, -13.0F, -1.5F, 5.0F, 4.0F, 1.0F)
                    .texOffs(52, 25)
                    .addBox(-8.5F, -13.0F, -1.5F, 5.0F, 4.0F, 1.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Parrot() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition modelPartData2 = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(2, 2)
                    .addBox(
                        -1.0F,
                        -3.0F,
                        -1.0F,
                        2.0F,
                        3.0F,
                        2.0F
                    ),
                PartPose.ZERO
            );
        modelPartData2
            .addOrReplaceChild(
                "head2",
                CubeListBuilder
                    .create()
                    .texOffs(10, 0)
                    .addBox(-1.0F, -4.0F, -3.0F, 2.0F, 1.0F, 4.0F),
                PartPose.ZERO
            );
        modelPartData2
            .addOrReplaceChild(
                "beak1",
                CubeListBuilder
                    .create()
                    .texOffs(11, 7)
                    .addBox(-0.5F, -3.0F, -2.0F, 1.0F, 2.0F, 1.0F),
                PartPose.ZERO
            );
        modelPartData2
            .addOrReplaceChild(
                "beak2",
                CubeListBuilder
                    .create()
                    .texOffs(16, 7)
                    .addBox(-0.5F, -3.0F, -3.0F, 1.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, -0.25F, 0.05F)
            );
        modelPartData2
            .addOrReplaceChild(
                "feather",
                CubeListBuilder
                    .create()
                    .texOffs(2, 18)
                    .addBox(0.0F, -7.0F, -2.0F, 0.0F, 5.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -0.72F, -0.50F, -0.2214F, 0.0F, 0.0F)
            );

        return LayerDefinition.create(modelData, 32, 32);
    }

    public static LayerDefinition Phantom() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-3.5F, -3.0F, -2.5F, 7.0F, 3.0F, 5.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Piglin() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-5.0F, -8.0F, -4.0F, 10.0F, 8.0F, 8.0F)
                    .texOffs(31, 1)
                    .addBox(-2.0F, -4.0F, -5.0F, 4.0F, 4.0F, 1.0F)
                    .texOffs(2, 0)
                    .addBox(-3.0F, -2.0F, -5.0F, 1.0F, 2.0F, 1.0F)
                    .texOffs(2, 0)
                    .addBox(2.0F, -2.0F, -5.0F, 1.0F, 2.0F, 1.0F),
                PartPose.ZERO
            );

        head
            .addOrReplaceChild(
                "cube_r1",
                CubeListBuilder
                    .create()
                    .texOffs(51, 6)
                    .addBox(
                        0.0F,
                        -1.0F,
                        -2.0F,
                        1.0F,
                        5.0F,
                        4.0F,
                        CubeDeformation.NONE
                    ),
                PartPose.offsetAndRotation(5.0F, -6.0F, 0.0F, 0.0F, 0.0F, -0.3927F)
            );
        head
            .addOrReplaceChild(
                "cube_r2",
                CubeListBuilder
                    .create()
                    .texOffs(39, 6)
                    .addBox(
                        -1.0F,
                        -1.0F,
                        -2.0F,
                        1.0F,
                        5.0F,
                        4.0F,
                        CubeDeformation.NONE
                    ),
                PartPose.offsetAndRotation(-5.0F, -6.0F, 0.0F, 0.0F, 0.0F, 0.3927F)
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition PufferFish() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -4.0F,
                        -8.0F,
                        -4.0F,
                        8.0F,
                        8.0F,
                        8.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "right_blue_fin",
                CubeListBuilder
                    .create()
                    .texOffs(24, 0)
                    .addBox(-2.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F),
                PartPose.offset(-4.0F, -7.0F, -2.0F)
            );
        head
            .addOrReplaceChild(
                "left_blue_fin",
                CubeListBuilder
                    .create()
                    .texOffs(24, 3)
                    .addBox(0.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F),
                PartPose.offset(4.0F, -7.0F, -2.0F)
            );
        head
            .addOrReplaceChild(
                "top_front_fin",
                CubeListBuilder
                    .create()
                    .texOffs(15, 17)
                    .addBox(-4.0F, -1.0F, 0.0F, 8.0F, 1.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, -8.0F, -4.0F, ((float) Math.PI / 4F), 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "top_middle_fin",
                CubeListBuilder
                    .create()
                    .texOffs(14, 16)
                    .addBox(-4.0F, -1.0F, 0.0F, 8.0F, 1.0F, 1.0F),
                PartPose.offset(0.0F, -8.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "top_back_fin",
                CubeListBuilder
                    .create()
                    .texOffs(23, 18)
                    .addBox(-4.0F, -1.0F, 0.0F, 8.0F, 1.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, -8.0F, 4.0F, (-(float) Math.PI / 4F), 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "right_front_fin",
                CubeListBuilder
                    .create()
                    .texOffs(5, 17)
                    .addBox(-1.0F, -8.0F, 0.0F, 1.0F, 8.0F, 0.0F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, -4.0F, 0.0F, (-(float) Math.PI / 4F), 0.0F)
            );
        head
            .addOrReplaceChild(
                "left_front_fin",
                CubeListBuilder
                    .create()
                    .texOffs(1, 17)
                    .addBox(0.0F, -8.0F, 0.0F, 1.0F, 8.0F, 0.0F),
                PartPose.offsetAndRotation(4.0F, 0.0F, -4.0F, 0.0F, ((float) Math.PI / 4F), 0.0F)
            );
        head
            .addOrReplaceChild(
                "bottom_front_fin",
                CubeListBuilder
                    .create()
                    .texOffs(15, 20)
                    .addBox(-4.0F, 0.0F, 0.0F, 8.0F, 1.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -4.0F, (-(float) Math.PI / 4F), 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "bottom_middle_fin",
                CubeListBuilder
                    .create()
                    .texOffs(15, 20)
                    .addBox(-4.0F, 0.0F, 0.0F, 8.0F, 1.0F, 0.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "bottom_back_fin",
                CubeListBuilder
                    .create()
                    .texOffs(15, 20)
                    .addBox(-4.0F, 0.0F, 0.0F, 8.0F, 1.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, ((float) Math.PI / 4F), 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "right_back_fin",
                CubeListBuilder
                    .create()
                    .texOffs(9, 17)
                    .addBox(-1.0F, -8.0F, 0.0F, 1.0F, 8.0F, 0.0F),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 4.0F, 0.0F, ((float) Math.PI / 4F), 0.0F)
            );
        head
            .addOrReplaceChild(
                "left_back_fin",
                CubeListBuilder
                    .create()
                    .texOffs(9, 17)
                    .addBox(0.0F, -8.0F, 0.0F, 1.0F, 8.0F, 0.0F),
                PartPose.offsetAndRotation(4.0F, 0.0F, 4.0F, 0.0F, (-(float) Math.PI / 4F), 0.0F)
            );

        return LayerDefinition.create(modelData, 32, 32);
    }

    public static LayerDefinition Rabbit() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(32, 0)
                    .addBox(
                        -2.5F,
                        -4.0F,
                        -2.5F,
                        5.0F,
                        4.0F,
                        5.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "nose",
                CubeListBuilder
                    .create()
                    .texOffs(32, 9)
                    .addBox(-0.5F, -2.5F, -3.0F, 1.0F, 1.0F, 1.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "right_ear",
                CubeListBuilder
                    .create()
                    .texOffs(52, 0)
                    .addBox(-2.5F, -9.0F, -1.0F, 2.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, 0.0F, -0.2617994F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "left_ear",
                CubeListBuilder
                    .create()
                    .texOffs(58, 0)
                    .addBox(0.5F, -9.0F, -1.0F, 2.0F, 5.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 2.5F, 0.0F, 0.2617994F, 0.0F)
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Ravager() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-8.0F, -20.0F, -8.0F, 16.0F, 20.0F, 16.0F) // head
                    .texOffs(0, 0)
                    .addBox(-2.0F, -6.0F, -12.0F, 4.0F, 8.0F, 4.0F), // nose
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "mouth",
                CubeListBuilder
                    .create()
                    .texOffs(0, 36)
                    .addBox(-8.0F, 0.0F, -16.0F, 16.0F, 3.0F, 16.0F),
                PartPose.offset(0.0F, -2.0F, 8.0F)
            );
        head
            .addOrReplaceChild(
                "right_horn",
                CubeListBuilder
                    .create()
                    .texOffs(74, 55)
                    .addBox(0.0F, -14.0F, -2.0F, 2.0F, 14.0F, 4.0F),
                PartPose.offsetAndRotation(-10.0F, -14.0F, -2.0F, 1.0995574F, 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "left_horn",
                CubeListBuilder
                    .create()
                    .texOffs(74, 55)
                    .mirror()
                    .addBox(0.0F, -14.0F, -2.0F, 2.0F, 14.0F, 4.0F, true),
                PartPose.offsetAndRotation(8.0F, -14.0F, -2.0F, 1.0995574F, 0.0F, 0.0F)
            );

        return LayerDefinition.create(modelData, 128, 128);
    }

    public static LayerDefinition Salmon() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -1.5F,
                        -5.0F,
                        -4.0F,
                        3.0F,
                        5.0F,
                        8.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "face",
                CubeListBuilder
                    .create()
                    .texOffs(22, 0)
                    .addBox(-1.0F, -4.0F, -7.0F, 2.0F, 4.0F, 3.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "top_fin",
                CubeListBuilder
                    .create()
                    .texOffs(2, 1)
                    .addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, -7.0F, 1.0F)
            );
        head
            .addOrReplaceChild(
                "back_fin",
                CubeListBuilder
                    .create()
                    .texOffs(0, 2)
                    .addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 4.0F),
                PartPose.offset(0.0F, -7.0F, 3.0F)
            );
        head
            .addOrReplaceChild(
                "right_fin",
                CubeListBuilder
                    .create()
                    .texOffs(-4, 0)
                    .addBox(-2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F),
                PartPose.offsetAndRotation(-1.5F, -1.0F, -4.0F, 0.0F, 0.0F, -(float) Math.PI / 4.0F)
            );
        head
            .addOrReplaceChild(
                "left_fin",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F),
                PartPose.offsetAndRotation(1.5F, -1.0F, -4.0F, 0.0F, 0.0F, (float) Math.PI / 4.0F)
            );

        return LayerDefinition.create(modelData, 32, 32);
    }

    public static LayerDefinition Sheep() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -3.0F,
                        -6.0F,
                        -4.0F,
                        6.0F,
                        6.0F,
                        8.0F,
                        new CubeDeformation(0.6F)
                    ),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Shulker() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition base = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 28)
                    .addBox(-8.0F, -8.0F, -8.0F, 16.0F, 8.0F, 16.0F),
                PartPose.ZERO
            );

        base
            .addOrReplaceChild(
                "shulker_head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 52)
                    .addBox(-3.0F, -7.0F, -3.0F, 6.0F, 6.0F, 6.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Silverfish() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-1.5F, -2.0F, -2.0F, 3.0F, 2.0F, 2.0F)
                    .texOffs(0, 4)
                    .addBox(-2.0F, -3.0F, 0.0F, 4.0F, 3.0F, 2.0F)
                    .texOffs(22, 20)
                    .addBox(-3.0F, -5.0F, -0.5F, 6.0F, 5.0F, 0.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Skeleton() { return SkullModel.createMobHeadLayer(); }

    public static LayerDefinition Slime() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 16)
                    .addBox(
                        -3.0F,
                        -7.0F,
                        -3.0F,
                        6.0F,
                        6.0F,
                        6.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "right_eye",
                CubeListBuilder
                    .create()
                    .texOffs(32, 0)
                    .addBox(-3.25F, -6.0F, -3.5F, 2.0F, 2.0F, 2.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "left_eye",
                CubeListBuilder
                    .create()
                    .texOffs(32, 4)
                    .addBox(1.25F, -6.0F, -3.5F, 2.0F, 2.0F, 2.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "mouth",
                CubeListBuilder
                    .create()
                    .texOffs(32, 8)
                    .addBox(0.0F, -3.0F, -3.5F, 1.0F, 1.0F, 1.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Sniffer() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();
        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(8, 15)
                    .addBox(-6.5F, -15.0F, -3.0F, 13.0F, 18.0F, 11.0F)
                    .texOffs(8, 4)
                    .addBox(-6.5F, 0.0F, -3.0F, 13.0F, 0.0F, 11.0F),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "left_ear",
                CubeListBuilder
                    .create()
                    .texOffs(2, 0)
                    .addBox(0.0F, 0.0F, -3.0F, 1.0F, 19.0F, 7.0F),
                PartPose.offset(6.51F, -15.0F, 3.99F)
            );
        head
            .addOrReplaceChild(
                "right_ear",
                CubeListBuilder
                    .create()
                    .texOffs(48, 0)
                    .addBox(-1.0F, 0.0F, -3.0F, 1.0F, 19.0F, 7.0F),
                PartPose.offset(-6.51F, -15.0F, 3.99F)
            );
        head
            .addOrReplaceChild(
                "nose",
                CubeListBuilder
                    .create()
                    .texOffs(10, 45)
                    .addBox(-6.5F, -2.0F, -9.0F, 13.0F, 2.0F, 9.0F),
                PartPose.offset(0.0F, -12.0F, -3.0F)
            );
        head
            .addOrReplaceChild(
                "lower_beak",
                CubeListBuilder
                    .create()
                    .texOffs(10, 57)
                    .addBox(-6.5F, -7.0F, -8.0F, 13.0F, 12.0F, 9.0F),
                PartPose.offset(0.0F, -5.0F, -4.0F)
            );

        return LayerDefinition.create(modelData, 192, 192);
    }

    public static LayerDefinition SnowGolem() { return Zombie(); }

    public static LayerDefinition Spider() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(32, 4)
                    .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Squid() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-6.0F, -16.0F, -6.0F, 12.0F, 16.0F, 12.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Strider() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -8.0F,
                        -14.0F,
                        -8.0F,
                        16.0F,
                        14.0F,
                        16.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "right_bottom_bristle",
                CubeListBuilder
                    .create()
                    .texOffs(16, 65)
                    .addBox(-12.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, true),
                PartPose.offsetAndRotation(-8.0F, -4.0F, -8.0F, 0.0F, 0.0F, -1.2217305F)
            );
        head
            .addOrReplaceChild(
                "right_middle_bristle",
                CubeListBuilder
                    .create()
                    .texOffs(16, 49)
                    .addBox(-12.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, true),
                PartPose.offsetAndRotation(-8.0F, -9.0F, -8.0F, 0.0F, 0.0F, -1.134464F)
            );
        head
            .addOrReplaceChild(
                "right_top_bristle",
                CubeListBuilder
                    .create()
                    .texOffs(16, 33)
                    .addBox(-12.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F, true),
                PartPose.offsetAndRotation(-8.0F, -13.0F, -8.0F, 0.0F, 0.0F, -0.87266463F)
            );
        head
            .addOrReplaceChild(
                "left_top_bristle",
                CubeListBuilder
                    .create()
                    .texOffs(16, 33)
                    .addBox(0.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F),
                PartPose.offsetAndRotation(8.0F, -14.0F, -8.0F, 0.0F, 0.0F, 0.87266463F)
            );
        head
            .addOrReplaceChild(
                "left_middle_bristle",
                CubeListBuilder
                    .create()
                    .texOffs(16, 49)
                    .addBox(0.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F),
                PartPose.offsetAndRotation(8.0F, -10.0F, -8.0F, 0.0F, 0.0F, 1.134464F)
            );
        head
            .addOrReplaceChild(
                "left_bottom_bristle",
                CubeListBuilder
                    .create()
                    .texOffs(16, 65)
                    .addBox(0.0F, 0.0F, 0.0F, 12.0F, 0.0F, 16.0F),
                PartPose.offsetAndRotation(8.0F, -5.0F, -8.0F, 0.0F, 0.0F, 1.2217305F)
            );

        return LayerDefinition.create(modelData, 64, 128);
    }

    public static LayerDefinition Tadpole() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -1.5F,
                        -2.0F,
                        -1.5F,
                        3.0F,
                        2.0F,
                        3.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "tail",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(0.0F, -1.0F, 0.0F, 0.0F, 2.0F, 7.0F),
                PartPose.offset(0.0F, -1.0F, 1.5F)
            );

        return LayerDefinition.create(modelData, 16, 16);
    }

    private static MeshDefinition tropicalMesh(CubeDeformation dilation) {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -1.0F,
                        -3.0F,
                        -3.0F,
                        2.0F,
                        3.0F,
                        6.0F,
                        dilation
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "tail",
                CubeListBuilder
                    .create()
                    .texOffs(22, -6)
                    .addBox(0.0F, -3.0F, 3.0F, 0.0F, 3.0F, 6.0F, dilation),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "right_fin",
                CubeListBuilder
                    .create()
                    .texOffs(2, 16)
                    .addBox(-2.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, dilation),
                PartPose.offsetAndRotation(-1.0F, -1.0F, 0.0F, 0.0F, ((float) Math.PI / 4F), 0.0F)
            );
        head
            .addOrReplaceChild(
                "left_fin",
                CubeListBuilder
                    .create()
                    .texOffs(2, 12)
                    .addBox(0.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, dilation),
                PartPose.offsetAndRotation(1.0F, -1.0F, 0.0F, 0.0F, (-(float) Math.PI / 4F), 0.0F)
            );
        head
            .addOrReplaceChild(
                "top_fin",
                CubeListBuilder
                    .create()
                    .texOffs(10, -5)
                    .addBox(0.0F, -6.0F, -3.0F, 0.0F, 3.0F, 6.0F, dilation),
                PartPose.ZERO
            );

        return modelData;
    }

    public static LayerDefinition TropicalFish() {
        return LayerDefinition.create(tropicalMesh(CubeDeformation.NONE), 32, 32);
    }

    public static LayerDefinition Turtle() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(3, 0)
                    .addBox(-3.0F, -5.0F, -3.0F, 6.0F, 5.0F, 6.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 128, 64);
    }

    public static LayerDefinition Vex() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-2.5F, -5.0F, -2.5F, 5.0F, 5.0F, 5.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 32, 32);
    }

    public static LayerDefinition Villager() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(
                        -4.0F,
                        -10.0F,
                        -4.0F,
                        8.0F,
                        10.0F,
                        8.0F
                    ),
                PartPose.ZERO
            );
        PartDefinition hat = head
            .addOrReplaceChild(
                "hat",
                CubeListBuilder
                    .create()
                    .texOffs(32, 0)
                    .addBox(
                        -4.0F,
                        -10.0F,
                        -4.0F,
                        8.0F,
                        10.0F,
                        8.0F,
                        new CubeDeformation(0.51F)
                    ),
                PartPose.ZERO
            );
        hat
            .addOrReplaceChild(
                "hat_rim",
                CubeListBuilder
                    .create()
                    .texOffs(30, 47)
                    .addBox(-8.0F, -8.0F, -6.0F, 16.0F, 16.0F, 1.0F),
                PartPose.rotation((-(float) Math.PI / 2F), 0.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "nose",
                CubeListBuilder
                    .create()
                    .texOffs(24, 0)
                    .addBox(-1.0F, -1.0F, -6.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offset(0.0F, -2.0F, 0.0F)
            );

        return LayerDefinition.create(modelData, 64, 64);
    }

    public static LayerDefinition Warden() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 32)
                    .addBox(
                        -8.0F,
                        -16.0F,
                        -5.0F,
                        16.0F,
                        16.0F,
                        10.0F
                    ),
                PartPose.ZERO
            );
        head
            .addOrReplaceChild(
                "left_tendril",
                CubeListBuilder
                    .create()
                    .texOffs(52, 32)
                    .addBox(-16.0F, -13.0F, 0.0F, 16.0F, 16.0F, 0.0F),
                PartPose.offset(-8.0F, -12.0F, 0.0F)
            );
        head
            .addOrReplaceChild(
                "right_tendril",
                CubeListBuilder
                    .create()
                    .texOffs(58, 0)
                    .addBox(0.0F, -13.0F, 0.0F, 16.0F, 16.0F, 0.0F),
                PartPose.offset(8.0F, -12.0F, 0.0F)
            );

        return LayerDefinition.create(modelData, 128, 128);
    }

    public static LayerDefinition Witch() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F)
                    .texOffs(24, 0)
                    .addBox(-1.0F, -3.0F, -6.0F, 2.0F, 4.0F, 2.0F)
                    .texOffs(0, 64)
                    .addBox(-5.0F, -11.0F, -5.0F, 10.0F, 1.0F, 10.0F)
                    .texOffs(0, 76)
                    .addBox(-3.5F, -15.0F, -3.5F, 7.0F, 4.0F, 7.0F)
                    .texOffs(0, 87)
                    .addBox(-2.0F, -19.0F, -2.0F, 4.0F, 4.0F, 4.0F)
                    .texOffs(0, 95)
                    .addBox(0.0F, -20.0F, -1.0F, 1.0F, 1.0F, 1.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 128);
    }

    public static LayerDefinition Wolf() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-3.0F, -6.0F, -2.0F, 6.0F, 6.0F, 4.0F) // head
                    .texOffs(0, 10)
                    .addBox(-1.5F, -3.001F, -5.0F, 3.0F, 3.0F, 4.0F) // hose
                    .texOffs(16, 14)
                    .addBox(-3.0F, -8.0F, 0.0F, 2.0F, 2.0F, 1.0F) // right ear
                    .texOffs(16, 14)
                    .addBox(1.0F, -8.0F, 0.0F, 2.0F, 2.0F, 1.0F), // left ear
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 32);
    }

    public static LayerDefinition Zombie() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData
            .addOrReplaceChild(
                "head",
                CubeListBuilder
                    .create()
                    .texOffs(0, 0)
                    .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
                PartPose.ZERO
            );

        return LayerDefinition.create(modelData, 64, 64);
    }
}
