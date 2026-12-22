package com.ragon.vanillaadditions.item;

import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.custom.ChalkColor;
import com.ragon.vanillaadditions.food.ModFoods;
import com.ragon.vanillaadditions.item.custom.ButterItem;
import com.ragon.vanillaadditions.item.custom.ChalkStickItem;
import com.ragon.vanillaadditions.item.custom.CoffeeMugItem;
import com.ragon.vanillaadditions.item.custom.GoldHornItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.component.Consumables;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.ragon.vanillaadditions.item.custom.CapturedMobBucketItem;
import com.ragon.vanillaadditions.item.custom.ChocolateBucketItem;
import com.ragon.vanillaadditions.item.custom.MusicalInstrumentItem;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Function;


import java.util.EnumMap;
import java.util.Map;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(VanillaAdditions.MOD_ID);

    /* ITEMS */
    public static final DeferredItem<Item> FRIED_EGG = ITEMS.registerItem("fried_egg",
            properties -> new Item(properties.food(ModFoods.FRIED_EGG, ModFoods.FRIED_EGG_CONSUMABLE)));

    public static final DeferredItem<Item> RAW_LEAD = ITEMS.registerSimpleItem("raw_lead");
    public static final DeferredItem<Item> LEAD_INGOT = ITEMS.registerSimpleItem("lead_ingot");



    public static final DeferredItem<BlockItem> PIZZA =
            ITEMS.registerSimpleBlockItem(
                    "pizza",
                    ModBlocks.PIZZA
            );

    // ========================================
    // ALLOY FURNACE ITEM
    // ========================================
    public static final DeferredItem<BlockItem> ALLOY_FURNACE =
            ITEMS.registerSimpleBlockItem(
                    "alloy_furnace",
                    ModBlocks.ALLOY_FURNACE
            );




    /* ======================================================= */
    /* FARMER HAT                                              */
    /* ======================================================= */

    public static final DeferredItem<Item> FARMER_HAT =
            ITEMS.registerItem(
                    "farmer_hat",
                    properties -> new Item(
                            properties
                                    .stacksTo(1)
                                    .equippable(EquipmentSlot.HEAD)
                    )
            );







    /* ======================================================= */
    /* CROPS                                                   */
    /* ======================================================= */

    /* ======================================================= */
    /* CABBAGE                                                 */
    /* ======================================================= */

    public static final DeferredItem<Item> CABBAGE =
            ITEMS.registerSimpleItem(
                    "cabbage",
                    properties -> properties
                            .food(ModFoods.CABBAGE)
            );

    public static final DeferredItem<BlockItem> CABBAGE_SEEDS =
            ITEMS.registerItem(
                    "cabbage_seeds",
                    properties -> new BlockItem(
                            ModBlocks.CABBAGE_CROP.get(),
                            properties.useItemDescriptionPrefix()
                    )
            );

    /* ======================================================= */
    /* RICE                                                    */
    /* ======================================================= */

    public static final DeferredItem<BlockItem> RICE =
            ITEMS.registerItem(
                    "rice",
                    properties -> new BlockItem(
                            ModBlocks.RICE_CROP.get(),
                            properties
                                    .useItemDescriptionPrefix()
                                    .food(ModFoods.RICE)
                    )
            );

    public static final DeferredItem<Item> RICE_PANICLE =
            ITEMS.registerSimpleItem("rice_panicle");

    /* ======================================================= */
    /* CORN                                                    */
    /* ======================================================= */

    public static final DeferredItem<Item> CORN =
            ITEMS.registerSimpleItem(
                    "corn",
                    properties -> properties
                            .food(ModFoods.CORN)
            );

    public static final DeferredItem<BlockItem> CORN_SEEDS =
            ITEMS.registerItem(
                    "corn_seeds",
                    properties -> new BlockItem(
                            ModBlocks.CORN_CROP.get(),
                            properties.useItemDescriptionPrefix()
                    )
            );

    public static final DeferredItem<Item> POPPED_CORN =
            ITEMS.registerSimpleItem(
                    "popped_corn",
                    properties -> properties
                            .food(ModFoods.POPPED_CORN)
            );

    /* ======================================================= */
    /* ONION                                                   */
    /* ======================================================= */

    public static final DeferredItem<BlockItem> ONION =
            ITEMS.registerItem(
                    "onion",
                    properties -> new BlockItem(
                            ModBlocks.ONION_CROP.get(),
                            properties
                                    .useItemDescriptionPrefix()
                                    .food(ModFoods.ONION)
                    )
            );

    /* ======================================================= */
    /* TOMATO                                                  */
    /* ======================================================= */

    public static final DeferredItem<Item> TOMATO = ITEMS.registerItem("tomato",
            properties -> new Item(properties.food(ModFoods.TOMATO, ModFoods.TOMATO_CONSUMABLE)));

    public static final DeferredItem<BlockItem> TOMATO_SEEDS =
            ITEMS.registerItem(
                    "tomato_seeds",
                    properties -> new BlockItem(
                            ModBlocks.TOMATO_CROP.get(),
                            properties.useItemDescriptionPrefix()
                    )
            );

    public static final DeferredItem<Item> ROTTEN_TOMATO =
            ITEMS.registerSimpleItem(
                    "rotten_tomato",
                    properties -> properties.food(
                            ModFoods.ROTTEN_TOMATO,
                            Consumables.ROTTEN_FLESH
                    )
            );

    /* ======================================================= */
    /* CAULIFLOWER                                             */
    /* ======================================================= */

    public static final DeferredItem<Item> CAULIFLOWER =
            ITEMS.registerSimpleItem(
                    "cauliflower",
                    properties -> properties
                            .food(ModFoods.CAULIFLOWER)
            );

    public static final DeferredItem<BlockItem> CAULIFLOWER_SEEDS =
            ITEMS.registerItem(
                    "cauliflower_seeds",
                    properties -> new BlockItem(
                            ModBlocks.CAULIFLOWER_CROP.get(),
                            properties.useItemDescriptionPrefix()
                    )
            );



    /* ======================================================= */
    /* WILD CROPS - SPECIAL BLOCK ITEMS                        */
    /* ======================================================= */

    public static final DeferredItem<DoubleHighBlockItem> WILD_RICE =
            ITEMS.registerItem(
                    "wild_rice",
                    properties -> new DoubleHighBlockItem(
                            ModBlocks.WILD_RICE.get(),
                            properties.useBlockDescriptionPrefix()
                    )
            );





    /* ======================================================= */
    /* BLUE BERRIES                                            */
    /* ======================================================= */

    public static final DeferredItem<BlockItem> BLUE_BERRIES =
            ITEMS.registerItem(
                    "blue_berries",
                    properties -> new BlockItem(
                            ModBlocks.BLUE_BERRY_BUSH.get(),
                            properties
                                    .useItemDescriptionPrefix()
                                    .food(ModFoods.BLUE_BERRIES)
                    )
            );

    /* ======================================================= */
    /* FOUL BERRIES                                            */
    /* ======================================================= */

    public static final DeferredItem<BlockItem> FOUL_BERRIES =
            ITEMS.registerItem(
                    "foul_berries",
                    properties -> new BlockItem(
                            ModBlocks.FOUL_BERRY_BUSH.get(),
                            properties
                                    .useItemDescriptionPrefix()
                                    .food(ModFoods.FOUL_BERRIES)
                    )
            );





    // PENDIENTE RECOLOCAR ESTA SECCION
    public static final DeferredItem<Item> LEAD_NUGGET = ITEMS.registerSimpleItem("lead_nugget");

    public static final DeferredItem<Item> JADE = ITEMS.registerSimpleItem("jade");

    public static final DeferredItem<Item> ALUMINIUM_INGOT = ITEMS.registerSimpleItem("aluminium_ingot");

    public static final DeferredItem<Item> RAW_ALUMINIUM = ITEMS.registerSimpleItem("raw_aluminium");

    public static final DeferredItem<Item> ALUMINIUM_NUGGET = ITEMS.registerSimpleItem("aluminium_nugget");

    public static final DeferredItem<Item> SALT = ITEMS.registerSimpleItem("salt");

    public static final DeferredItem<Item> CARAMEL = ITEMS.registerSimpleItem("caramel");

    public static final DeferredItem<Item> COFFEE_BEANS = ITEMS.registerSimpleItem("coffee_beans");

    public static final DeferredItem<Item> COFFEE_BEANS_ROASTED = ITEMS.registerSimpleItem("coffee_beans_roasted");

    public static final DeferredItem<Item> COFFEE_POWDER = ITEMS.registerSimpleItem("coffee_powder");

    public static final DeferredItem<Item> BUTTER = ITEMS.registerItem("butter", ButterItem::new);

    public static final DeferredItem<Item> CARAMELIZED_APPLE = ITEMS.registerItem("caramelized_apple", p -> new Item(p.food(ModFoods.UPDATE_SWEET)));

    public static final DeferredItem<Item> DARK_CHOCOLATE = ITEMS.registerItem("dark_chocolate", p -> new Item(p.food(ModFoods.UPDATE_SWEET)));

    public static final DeferredItem<Item> MILK_CHOCOLATE = ITEMS.registerItem("milk_chocolate", p -> new Item(p.food(ModFoods.UPDATE_SWEET)));

    public static final DeferredItem<Item> WHITE_CHOCOLATE = ITEMS.registerItem("white_chocolate", p -> new Item(p.food(ModFoods.UPDATE_WHITE_CHOCOLATE)));

    public static final DeferredItem<Item> CHOCOLATE_COOKIE = ITEMS.registerItem("chocolate_cookie", p -> new Item(p.food(ModFoods.UPDATE_COOKIE)));

    public static final DeferredItem<Item> MUG = ITEMS.registerItem("mug", p -> new Item(p.stacksTo(16)));

    public static final DeferredItem<Item> COFFEE_MUG = ITEMS.registerItem("coffee_mug", p -> new CoffeeMugItem(p.stacksTo(1).food(ModFoods.COFFEE, Consumables.defaultDrink().build()).usingConvertsTo(MUG.get())));

    public static final DeferredItem<Item> GOLD_HORN = ITEMS.registerItem("gold_horn", p -> new GoldHornItem(p.stacksTo(1)));

    public static final DeferredItem<BlockItem> CHOCOLATE_CAKE = ITEMS.registerSimpleBlockItem("chocolate_cake", ModBlocks.CHOCOLATE_CAKE);

    public static final DeferredItem<BlockItem> COFFEE_CHERRY = ITEMS.registerItem("coffee_cherry", p -> new BlockItem(ModBlocks.COFFEE_PLANT.get(), p.useItemDescriptionPrefix()));






    /* ITEMS WITH MANUAL RESOURCE MODELS */
    private static final class ManualResourceItems {
        static final Set<String> IDS = new LinkedHashSet<>();
    }
    public static <T extends Item> DeferredItem<T> registerResourceItem(String name, Function<Item.Properties,T> factory) {
        var item = ITEMS.registerItem(name, factory);
        ManualResourceItems.IDS.add(name);
        return item;
    }
    public static boolean hasManualResources(Item item) {
        var key = BuiltInRegistries.ITEM.getKey(item);
        return key.getNamespace().equals(VanillaAdditions.MOD_ID) && ManualResourceItems.IDS.contains(key.getPath());
    }
    public static final DeferredItem<Item> RAW_ROSEGOLD = registerResourceItem("raw_rosegold", Item::new);
    public static final DeferredItem<Item> ROSEGOLD_INGOT = registerResourceItem("rosegold_ingot", Item::new);

    private static ArmorMaterial rosegoldArmor() {
        var gold = ArmorMaterials.GOLD;
        return new ArmorMaterial(gold.durability(), gold.defense(), gold.enchantmentValue(),
                gold.equipSound(), gold.toughness(), gold.knockbackResistance(),
                TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, "repairs_rosegold_armor")),
                ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(VanillaAdditions.MOD_ID, "rosegold")));
    }
    public static final DeferredItem<Item> ROSEGOLD_NUGGET =
            registerResourceItem("rosegold_nugget", p -> new Item(p));
    public static final DeferredItem<Item> ROSEGOLD_HORSE_ARMOR =
            registerResourceItem("rosegold_horse_armor", p -> new Item(p.horseArmor(rosegoldArmor())));
    public static final DeferredItem<Item> ROSEGOLD_NAUTILUS_ARMOR =
            registerResourceItem("rosegold_nautilus_armor", p -> new Item(p.nautilusArmor(rosegoldArmor())));
    public static final DeferredItem<Item> ROSEGOLD_APPLE =
            registerResourceItem("rosegold_apple", p -> new Item(p.food(Foods.GOLDEN_APPLE, Consumables.GOLDEN_APPLE)));
    public static final DeferredItem<Item> ROSEGOLD_CARROT =
            registerResourceItem("rosegold_carrot", p -> new Item(p.food(Foods.GOLDEN_CARROT)));
    public static final DeferredItem<Item> STONE_HAMMER =
            registerResourceItem("stone_hammer", p -> new Item(p.pickaxe(ToolMaterial.STONE, 1.0F, -2.8F)));
    public static final DeferredItem<Item> COPPER_HAMMER =
            registerResourceItem("copper_hammer", p -> new Item(p.pickaxe(ToolMaterial.COPPER, 1.0F, -2.8F)));
    public static final DeferredItem<Item> IRON_HAMMER =
            registerResourceItem("iron_hammer", p -> new Item(p.pickaxe(ToolMaterial.IRON, 1.0F, -2.8F)));
    public static final DeferredItem<Item> GOLD_HAMMER =
            registerResourceItem("gold_hammer", p -> new Item(p.pickaxe(ToolMaterial.GOLD, 1.0F, -2.8F)));
    public static final DeferredItem<Item> DIAMOND_HAMMER =
            registerResourceItem("diamond_hammer", p -> new Item(p.pickaxe(ToolMaterial.DIAMOND, 1.0F, -2.8F)));
    public static final DeferredItem<Item> NETHERITE_HAMMER =
            registerResourceItem("netherite_hammer", p -> new Item(p.pickaxe(ToolMaterial.NETHERITE, 1.0F, -2.8F).fireResistant()));

    public static final DeferredItem<Item> RAW_STEEL = registerResourceItem("raw_steel", Item::new);
    public static final DeferredItem<Item> STEEL_INGOT = registerResourceItem("steel_ingot", Item::new);
    public static final DeferredItem<Item> CHEESE_WHEEL = registerResourceItem("cheese_wheel", Item::new);
    public static final DeferredItem<Item> CHEESE_WEDGE = registerResourceItem("cheese_wedge", Item::new);
    public static final DeferredItem<Item> KNIFE = registerResourceItem("knife", Item::new);
    public static final DeferredItem<Item> RAW_TURKEY_PIECE = registerResourceItem("raw_turkey_piece", p -> new Item(p.food(ModFoods.RAW_TURKEY, ModFoods.RAW_TURKEY_CONSUMABLE)));
    public static final DeferredItem<Item> COOKED_TURKEY_PIECE = registerResourceItem("cooked_turkey_piece", p -> new Item(p.food(ModFoods.COOKED_TURKEY)));
    public static final DeferredItem<CapturedMobBucketItem> SQUID_BUCKET = registerResourceItem("squid_bucket", p -> new CapturedMobBucketItem(EntityTypes.SQUID, p));
    public static final DeferredItem<CapturedMobBucketItem> GLOW_SQUID_BUCKET = registerResourceItem("glow_squid_bucket", p -> new CapturedMobBucketItem(EntityTypes.GLOW_SQUID, p));
    public static final DeferredItem<CapturedMobBucketItem> NAUTILUS_BUCKET = registerResourceItem("nautilus_bucket", p -> new CapturedMobBucketItem(EntityTypes.NAUTILUS, p));
    public static final DeferredItem<MusicalInstrumentItem> LUTE = registerResourceItem("lute", p -> new MusicalInstrumentItem(false,p.stacksTo(1)));
    public static final DeferredItem<MusicalInstrumentItem> FLUTE = registerResourceItem("flute", p -> new MusicalInstrumentItem(true,p.stacksTo(1)));
    public static final DeferredItem<ChocolateBucketItem> CHOCOLATE_BUCKET = registerResourceItem("chocolate_bucket", p -> new ChocolateBucketItem(p.stacksTo(1).craftRemainder(Items.BUCKET)));












    /* ======================================================= */
    /* NORMAL FRUITS */
    /* ======================================================= */

    public static final DeferredItem<Item> PEAR =
            ITEMS.registerSimpleItem("pear",
                    properties -> properties
                            .food(ModFoods.PEAR));

    public static final DeferredItem<Item> ORANGE =
            ITEMS.registerSimpleItem("orange",
                    properties -> properties
                            .food(ModFoods.ORANGE));


    /* ======================================================= */
    /* GOLDEN FRUITS */
    /* ======================================================= */

    public static final DeferredItem<Item> GOLDEN_PEAR =
            ITEMS.registerSimpleItem("golden_pear",
                    properties -> properties
                            .food(
                                    ModFoods.GOLDEN_FRUIT,
                                    ModFoods.GOLDEN_PEAR_CONSUMABLE
                            )
                            .rarity(Rarity.RARE));

    public static final DeferredItem<Item> GOLDEN_ORANGE =
            ITEMS.registerSimpleItem("golden_orange",
                    properties -> properties
                            .food(
                                    ModFoods.GOLDEN_FRUIT,
                                    ModFoods.GOLDEN_ORANGE_CONSUMABLE
                            )
                            .rarity(Rarity.RARE));


    /* ======================================================= */
    /* ROTTEN FRUITS */
    /* ======================================================= */

    public static final DeferredItem<Item> ROTTEN_APPLE =
            ITEMS.registerSimpleItem("rotten_apple",
                    properties -> properties
                            .food(
                                    ModFoods.ROTTEN_FRUIT,
                                    ModFoods.ROTTEN_FRUIT_CONSUMABLE
                            ));

    public static final DeferredItem<Item> ROTTEN_PEAR =
            ITEMS.registerSimpleItem("rotten_pear",
                    properties -> properties
                            .food(
                                    ModFoods.ROTTEN_FRUIT,
                                    ModFoods.ROTTEN_FRUIT_CONSUMABLE
                            ));

    public static final DeferredItem<Item> ROTTEN_ORANGE =
            ITEMS.registerSimpleItem("rotten_orange",
                    properties -> properties
                            .food(
                                    ModFoods.ROTTEN_FRUIT,
                                    ModFoods.ROTTEN_FRUIT_CONSUMABLE
                            ));


    /* ======================================================= */
    /* TALL FLOWERS                                            */
    /* ======================================================= */

    public static final DeferredItem<BlockItem> DAHLIA =
            ITEMS.registerSimpleBlockItem(
                    "dahlia",
                    ModBlocks.DAHLIA
            );

    public static final DeferredItem<BlockItem> BLACK_DAHLIA =
            ITEMS.registerSimpleBlockItem(
                    "black_dahlia",
                    ModBlocks.BLACK_DAHLIA
            );








    /* ======================================================= */
    /* CHALK STICKS                                            */
    /* ======================================================= */

    private static final int CHALK_DURABILITY = 64;

    /* ======================================================= */
    /* BLEACHED CHALK STICK                                    */
    /* ======================================================= */

    public static final DeferredItem<Item> CHALK_STICK =

            registerChalkStick(
                    "chalk_stick",
                    ChalkColor.BLEACHED
            );

    /* ======================================================= */
    /* COLOURED CHALK STICKS                                    */
    /* ======================================================= */

    public static final Map<DyeColor, DeferredItem<Item>>
            COLOURED_CHALK_STICKS =
            new EnumMap<>(DyeColor.class);

    static {

        for (DyeColor color : DyeColor.values()) {

            COLOURED_CHALK_STICKS.put(

                    color,

                    registerChalkStick(

                            color.getSerializedName()
                                    + "_chalk_stick",

                            ChalkColor.fromDyeColor(color)
                    )
            );
        }
    }





    /* ======================================================= */
    /* GEODES                                                  */
    /* ======================================================= */
    /* ======================================================= */
    /* RUBY ITEMS                                              */
    /* ======================================================= */
    // Ruby Shard
    public static final DeferredItem<Item> RUBY_SHARD =
            ITEMS.registerSimpleItem("ruby_shard");
    // Block Items
    public static final DeferredItem<BlockItem> RUBY_BLOCK =
            ITEMS.registerSimpleBlockItem("ruby_block", ModBlocks.RUBY_BLOCK);
    public static final DeferredItem<BlockItem> BUDDING_RUBY =
            ITEMS.registerSimpleBlockItem("budding_ruby", ModBlocks.BUDDING_RUBY);
    public static final DeferredItem<BlockItem> SMALL_RUBY_BUD =
            ITEMS.registerSimpleBlockItem("small_ruby_bud", ModBlocks.SMALL_RUBY_BUD);
    public static final DeferredItem<BlockItem> MEDIUM_RUBY_BUD =
            ITEMS.registerSimpleBlockItem("medium_ruby_bud", ModBlocks.MEDIUM_RUBY_BUD);
    public static final DeferredItem<BlockItem> LARGE_RUBY_BUD =
            ITEMS.registerSimpleBlockItem("large_ruby_bud", ModBlocks.LARGE_RUBY_BUD);
    public static final DeferredItem<BlockItem> RUBY_CLUSTER =
            ITEMS.registerSimpleBlockItem("ruby_cluster", ModBlocks.RUBY_CLUSTER);
    /* ======================================================= */
    /* MORION ITEMS                                              */
    /* ======================================================= */
    // Morion Shard
    public static final DeferredItem<Item> MORION_SHARD =
            ITEMS.registerSimpleItem("morion_shard");
    // Block Items
    public static final DeferredItem<BlockItem> MORION_BLOCK =
            ITEMS.registerSimpleBlockItem("morion_block", ModBlocks.MORION_BLOCK);
    public static final DeferredItem<BlockItem> BUDDING_MORION =
            ITEMS.registerSimpleBlockItem("budding_morion", ModBlocks.BUDDING_MORION);
    public static final DeferredItem<BlockItem> SMALL_MORION_BUD =
            ITEMS.registerSimpleBlockItem("small_morion_bud", ModBlocks.SMALL_MORION_BUD);
    public static final DeferredItem<BlockItem> MEDIUM_MORION_BUD =
            ITEMS.registerSimpleBlockItem("medium_morion_bud", ModBlocks.MEDIUM_MORION_BUD);
    public static final DeferredItem<BlockItem> LARGE_MORION_BUD =
            ITEMS.registerSimpleBlockItem("large_morion_bud", ModBlocks.LARGE_MORION_BUD);
    public static final DeferredItem<BlockItem> MORION_CLUSTER =
            ITEMS.registerSimpleBlockItem("morion_cluster", ModBlocks.MORION_CLUSTER);
    /* ======================================================= */
    /* SAPPHIRE ITEMS                                              */
    /* ======================================================= */
    // Sapphire Shard
    public static final DeferredItem<Item> SAPPHIRE_SHARD =
            ITEMS.registerSimpleItem("sapphire_shard");
    // Block Items
    public static final DeferredItem<BlockItem> SAPPHIRE_BLOCK =
            ITEMS.registerSimpleBlockItem("sapphire_block", ModBlocks.SAPPHIRE_BLOCK);
    public static final DeferredItem<BlockItem> BUDDING_SAPPHIRE =
            ITEMS.registerSimpleBlockItem("budding_sapphire", ModBlocks.BUDDING_SAPPHIRE);
    public static final DeferredItem<BlockItem> SMALL_SAPPHIRE_BUD =
            ITEMS.registerSimpleBlockItem("small_sapphire_bud", ModBlocks.SMALL_SAPPHIRE_BUD);
    public static final DeferredItem<BlockItem> MEDIUM_SAPPHIRE_BUD =
            ITEMS.registerSimpleBlockItem("medium_sapphire_bud", ModBlocks.MEDIUM_SAPPHIRE_BUD);
    public static final DeferredItem<BlockItem> LARGE_SAPPHIRE_BUD =
            ITEMS.registerSimpleBlockItem("large_sapphire_bud", ModBlocks.LARGE_SAPPHIRE_BUD);
    public static final DeferredItem<BlockItem> SAPPHIRE_CLUSTER =
            ITEMS.registerSimpleBlockItem("sapphire_cluster", ModBlocks.SAPPHIRE_CLUSTER);



    private static DeferredItem<Item> registerChalkStick(
            String name,
            ChalkColor color
    ) {

        return ITEMS.registerItem(

                name,

                properties -> new ChalkStickItem(
                        properties,
                        color
                ),

                () -> new Item.Properties()
                        .durability(CHALK_DURABILITY)
        );
    }



    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
