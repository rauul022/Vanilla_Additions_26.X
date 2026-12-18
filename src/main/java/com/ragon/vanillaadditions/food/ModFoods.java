package com.ragon.vanillaadditions.food;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoods {



    /* ======================================================= */
    /* CROPS - FOOD PROPERTIES                                 */
    /* ======================================================= */

    public static final FoodProperties CABBAGE =
            new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(0.3f)
                    .build();

    public static final FoodProperties RICE =
            new FoodProperties.Builder()
                    .nutrition(1)
                    .saturationModifier(0.1f)
                    .build();

    public static final FoodProperties CORN =
            new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(0.3f)
                    .build();

    public static final FoodProperties ONION =
            new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationModifier(0.3f)
                    .build();

    public static final FoodProperties POPPED_CORN =
            new FoodProperties.Builder()
                    .nutrition(5)
                    .saturationModifier(0.6f)
                    .build();

    public static final FoodProperties TOMATO =
            new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(0.6f)
                    .build();

    public static final FoodProperties ROTTEN_TOMATO =
            new FoodProperties.Builder()
                    .nutrition(1)
                    .saturationModifier(0.1f)
                    .build();

    /* ======================================================= */
    /* CAULIFLOWER                                             */
    /* ======================================================= */

    public static final FoodProperties CAULIFLOWER =
            new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(0.3f)
                    .build();



    /* ======================================================= */
    /* BLUE BERRIES                                            */
    /* ======================================================= */

    public static final FoodProperties BLUE_BERRIES =
            new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationModifier(0.1f)
                    .build();

    /* ======================================================= */
    /* FOUL BERRIES                                            */
    /* ======================================================= */

    public static final FoodProperties FOUL_BERRIES =
            new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationModifier(0.1f)
                    .build();



    // PENDIENTE RECOLOCAR
    public static final FoodProperties UPDATE_SWEET = new FoodProperties.Builder().nutrition(4).saturationModifier(0.3f).build();
    public static final FoodProperties COFFEE = new FoodProperties.Builder().nutrition(0).saturationModifier(0f).alwaysEdible().build();
    public static final FoodProperties UPDATE_WHITE_CHOCOLATE = new FoodProperties.Builder().nutrition(4).saturationModifier(0.2f).build();
    public static final FoodProperties UPDATE_COOKIE = new FoodProperties.Builder().nutrition(4).saturationModifier(0.1f).build();


    /* TURKEY */
    public static final FoodProperties RAW_TURKEY = new FoodProperties.Builder().nutrition(2).saturationModifier(.3f).build();
    public static final FoodProperties COOKED_TURKEY = new FoodProperties.Builder().nutrition(6).saturationModifier(.6f).build();
    public static final float RAW_TURKEY_HUNGER_CHANCE = .30f;
    public static final Consumable RAW_TURKEY_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER,600),RAW_TURKEY_HUNGER_CHANCE)).build();





    /* ======================================================= */
    /* FOOD PROPERTIES */
    /* ======================================================= */

    /* NORMAL FOODS */

    public static final FoodProperties FRIED_EGG =
            new FoodProperties.Builder()
                    .nutrition(5)
                    .saturationModifier(0.6f)
                    .build();


    /* NORMAL FRUITS */

    public static final FoodProperties PEAR =
            new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationModifier(0.4f)
                    .build();

    public static final FoodProperties ORANGE =
            new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(0.6f)
                    .build();


    /* GOLDEN FRUITS */

    public static final FoodProperties GOLDEN_FRUIT =
            new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationModifier(1.2f)
                    .alwaysEdible()
                    .build();


    /* ROTTEN FRUITS */

    public static final FoodProperties ROTTEN_FRUIT =
            new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationModifier(0.3f)
                    .build();


    /* ======================================================= */
    /* CONSUMABLE PROPERTIES */
    /* ======================================================= */

    /* NORMAL FOODS */

    public static final Consumable FRIED_EGG_CONSUMABLE =
            Consumables.defaultFood()
                    .consumeSeconds(2.1f)
                    .build();

    public static final Consumable TOMATO_CONSUMABLE =
            Consumables.defaultFood()
                    .consumeSeconds(5.1f)
                    .build();


    /* GOLDEN PEAR */

    public static final Consumable GOLDEN_PEAR_CONSUMABLE =
            Consumables.defaultFood()
                    .onConsume(
                            new ApplyStatusEffectsConsumeEffect(
                                    new MobEffectInstance(
                                            MobEffects.ABSORPTION,
                                            20 * 120,
                                            0
                                    ),
                                    1.0f
                            )
                    )
                    .onConsume(
                            new ApplyStatusEffectsConsumeEffect(
                                    new MobEffectInstance(
                                            MobEffects.RESISTANCE,
                                            20 * 60,
                                            0
                                    ),
                                    1.0f
                            )
                    )
                    .build();


    /* GOLDEN ORANGE */

    public static final Consumable GOLDEN_ORANGE_CONSUMABLE =
            Consumables.defaultFood()
                    .onConsume(
                            new ApplyStatusEffectsConsumeEffect(
                                    new MobEffectInstance(
                                            MobEffects.ABSORPTION,
                                            20 * 120,
                                            0
                                    ),
                                    1.0f
                            )
                    )
                    .onConsume(
                            new ApplyStatusEffectsConsumeEffect(
                                    new MobEffectInstance(
                                            MobEffects.SPEED,
                                            20 * 120,
                                            0
                                    ),
                                    1.0f
                            )
                    )
                    .onConsume(
                            new ApplyStatusEffectsConsumeEffect(
                                    new MobEffectInstance(
                                            MobEffects.HASTE,
                                            20 * 120,
                                            0
                                    ),
                                    1.0f
                            )
                    )
                    .build();


    /* ROTTEN FRUITS */

    public static final Consumable ROTTEN_FRUIT_CONSUMABLE =
            Consumables.POISONOUS_POTATO;

}
