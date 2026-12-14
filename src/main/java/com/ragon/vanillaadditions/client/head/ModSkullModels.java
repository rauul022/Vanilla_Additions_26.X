package com.ragon.vanillaadditions.client.head;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.head.ModSkullType;
import com.ragon.vanillaadditions.block.head.ModMobHeads;
import com.ragon.vanillaadditions.client.head.geometry.PastelHeadGeometry;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.object.skull.SkullModel;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.block.BuiltInBlockModels;
import net.neoforged.neoforge.client.event.RegisterBlockModelsEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import java.util.List;
import java.util.Map;

@EventBusSubscriber(modid = VanillaAdditions.MOD_ID, value = Dist.CLIENT)
public final class ModSkullModels {
    private ModSkullModels() {}

    @SubscribeEvent
    public static void registerSkullModels(EntityRenderersEvent.CreateSkullModels event) {
        for (ModSkullType type : ModSkullType.values()) {
            event.registerSkullModel(type, modelSet -> bake(type, modelSet), Identifier.parse(type.texture()));
        }
    }

    /** Special block model in display entities, minecarts and other non-placed contexts. */
    @SubscribeEvent
    public static void registerBlockModels(RegisterBlockModelsEvent event) {
        for (ModSkullType type : ModSkullType.values()) {
            BuiltInBlockModels.createMobHeads(event.getBuilder(), type,
                    ModMobHeads.HEADS.get(type).get(), ModMobHeads.WALL_HEADS.get(type).get());
        }
    }

    private static SkullModel bake(ModSkullType type, EntityModelSet modelSet) {
        ModelPart root = switch (type.geometry()) {
            case "VanillaCow" -> extract(modelSet, ModelLayers.COW, 0, -4, 3);
            case "VanillaCowCold" -> extract(modelSet, ModelLayers.COLD_COW, 0, -4, 3);
            case "VanillaPig" -> extract(modelSet, ModelLayers.PIG, 0, -4, 4);
            case "VanillaPigCold" -> extract(modelSet, ModelLayers.COLD_PIG, 0, -4, 4);
            case "VanillaChicken" -> extract(modelSet, ModelLayers.CHICKEN, 0, 0, 0);
            case "VanillaChickenCold" -> extract(modelSet, ModelLayers.COLD_CHICKEN, 0, 0, 0);
            case "Allay" -> scaled(PastelHeadGeometry.Allay().bakeRoot(), 0.86F);
            case "Armadillo" -> scaled(PastelHeadGeometry.Armadillo().bakeRoot(), 0.86F);
            case "Axolotl" -> scaled(PastelHeadGeometry.Axolotl().bakeRoot(), 0.86F);
            case "Bat" -> scaled(PastelHeadGeometry.Bat().bakeRoot(), 0.86F);
            case "Bear" -> scaled(PastelHeadGeometry.Bear().bakeRoot(), 0.86F);
            case "Bee" -> scaled(PastelHeadGeometry.Bee().bakeRoot(), 0.86F);
            case "Blaze" -> scaled(PastelHeadGeometry.Blaze().bakeRoot(), 0.86F);
            case "Breeze" -> scaled(PastelHeadGeometry.Breeze().bakeRoot(), 0.86F);
            case "Camel" -> scaled(PastelHeadGeometry.Camel().bakeRoot(), 0.75F);
            case "Cat" -> scaled(PastelHeadGeometry.Cat().bakeRoot(), 0.86F);
            case "Cow" -> scaled(PastelHeadGeometry.Cow().bakeRoot(), 0.86F);
            case "Dolphin" -> scaled(PastelHeadGeometry.Dolphin().bakeRoot(), 0.86F);
            case "Drowned" -> scaled(PastelHeadGeometry.Drowned().bakeRoot(), 0.86F);
            case "Enderman" -> scaled(PastelHeadGeometry.Enderman().bakeRoot(), 0.86F);
            case "Endermite" -> scaled(PastelHeadGeometry.Endermite().bakeRoot(), 0.86F);
            case "Fox" -> scaled(PastelHeadGeometry.Fox().bakeRoot(), 0.86F);
            case "Frog" -> scaled(PastelHeadGeometry.Frog().bakeRoot(), 0.86F);
            case "Ghast" -> scaled(PastelHeadGeometry.Ghast().bakeRoot(), 0.50F);
            case "Goat" -> scaled(PastelHeadGeometry.Goat().bakeRoot(), 0.86F);
            case "Guardian" -> scaled(PastelHeadGeometry.Guardian().bakeRoot(), 0.50F);
            case "Hoglin" -> scaled(PastelHeadGeometry.Hoglin().bakeRoot(), 0.65F);
            case "Horse" -> scaled(PastelHeadGeometry.Horse().bakeRoot(), 0.86F);
            case "Illager" -> scaled(PastelHeadGeometry.Illager().bakeRoot(), 0.86F);
            case "IronGolem" -> scaled(PastelHeadGeometry.IronGolem().bakeRoot(), 0.86F);
            case "Llama" -> scaled(PastelHeadGeometry.Llama().bakeRoot(), 0.86F);
            case "Panda" -> scaled(PastelHeadGeometry.Panda().bakeRoot(), 0.86F);
            case "Parrot" -> scaled(PastelHeadGeometry.Parrot().bakeRoot(), 0.86F);
            case "Phantom" -> scaled(PastelHeadGeometry.Phantom().bakeRoot(), 0.86F);
            case "Piglin" -> scaled(PastelHeadGeometry.Piglin().bakeRoot(), 0.86F);
            case "PufferFish" -> scaled(PastelHeadGeometry.PufferFish().bakeRoot(), 0.86F);
            case "Rabbit" -> scaled(PastelHeadGeometry.Rabbit().bakeRoot(), 0.86F);
            case "Ravager" -> scaled(PastelHeadGeometry.Ravager().bakeRoot(), 0.45F);
            case "Salmon" -> scaled(PastelHeadGeometry.Salmon().bakeRoot(), 0.86F);
            case "Sheep" -> scaled(PastelHeadGeometry.Sheep().bakeRoot(), 0.86F);
            case "Shulker" -> scaled(PastelHeadGeometry.Shulker().bakeRoot(), 0.50F);
            case "Silverfish" -> scaled(PastelHeadGeometry.Silverfish().bakeRoot(), 0.86F);
            case "Skeleton" -> scaled(PastelHeadGeometry.Skeleton().bakeRoot(), 0.86F);
            case "Slime" -> scaled(PastelHeadGeometry.Slime().bakeRoot(), 0.86F);
            case "Sniffer" -> scaled(PastelHeadGeometry.Sniffer().bakeRoot(), 0.50F);
            case "SnowGolem" -> scaled(PastelHeadGeometry.SnowGolem().bakeRoot(), 0.86F);
            case "Spider" -> scaled(PastelHeadGeometry.Spider().bakeRoot(), 0.86F);
            case "Squid" -> scaled(PastelHeadGeometry.Squid().bakeRoot(), 0.50F);
            case "Strider" -> scaled(PastelHeadGeometry.Strider().bakeRoot(), 0.50F);
            case "Tadpole" -> scaled(PastelHeadGeometry.Tadpole().bakeRoot(), 0.86F);
            case "TropicalFish" -> scaled(PastelHeadGeometry.TropicalFish().bakeRoot(), 0.86F);
            case "Turtle" -> scaled(PastelHeadGeometry.Turtle().bakeRoot(), 0.86F);
            case "Vex" -> scaled(PastelHeadGeometry.Vex().bakeRoot(), 0.86F);
            case "Villager" -> scaled(PastelHeadGeometry.Villager().bakeRoot(), 0.86F);
            case "Warden" -> scaled(PastelHeadGeometry.Warden().bakeRoot(), 0.60F);
            case "Witch" -> scaled(PastelHeadGeometry.Witch().bakeRoot(), 0.86F);
            case "Wolf" -> scaled(PastelHeadGeometry.Wolf().bakeRoot(), 0.86F);
            case "Zombie" -> scaled(PastelHeadGeometry.Zombie().bakeRoot(), 0.86F);
            default -> throw new IllegalArgumentException("Unknown skull geometry: " + type.geometry());
        };
        return new SkullModel(root);
    }

    private static ModelPart extract(EntityModelSet modelSet, ModelLayerLocation layer,
                                     float x, float y, float z) {
        ModelPart geometry = modelSet.bakeLayer(layer).getChild("head");
        geometry.setInitialPose(PartPose.offset(x, y, z));
        geometry.resetPose();
        ModelPart pivot = new ModelPart(List.of(), Map.of("geometry", geometry));
        pivot.setInitialPose(PartPose.ZERO);
        pivot.resetPose();
        ModelPart root = new ModelPart(List.of(), Map.of("head", pivot));
        return scaled(root, 0.86F);
    }

    private static ModelPart scaled(ModelPart root, float scale) {
        root.setInitialPose(new PartPose(0, 0, 0, 0, 0, 0, scale, scale, scale));
        root.resetPose();
        return root;
    }
}
