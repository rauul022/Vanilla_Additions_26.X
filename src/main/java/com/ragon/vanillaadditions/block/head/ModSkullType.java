package com.ragon.vanillaadditions.block.head;

import com.ragon.vanillaadditions.VanillaAdditions;
import net.minecraft.world.level.block.SkullBlock;
import java.util.Locale;

/** Common catalog: never imports any client-side class. */
public enum ModSkullType implements SkullBlock.Type {
    ALLAY("allay", "", "Allay", "allay/allay.png"),
    ARMADILLO("armadillo", "", "Armadillo", "armadillo/armadillo.png"),
    AXOLOTL_BLUE("axolotl", "blue", "Axolotl", "axolotl/axolotl_blue.png"),
    AXOLOTL_CYAN("axolotl", "cyan", "Axolotl", "axolotl/axolotl_cyan.png"),
    AXOLOTL_GOLD("axolotl", "gold", "Axolotl", "axolotl/axolotl_gold.png"),
    AXOLOTL_LEUCISTIC("axolotl", "lucy", "Axolotl", "axolotl/axolotl_lucy.png"),
    AXOLOTL_WILD("axolotl", "wild", "Axolotl", "axolotl/axolotl_wild.png"),
    BAT("bat", "", "Bat", "bat/bat.png"),
    BEE("bee", "", "Bee", "bee/bee.png"),
    BLAZE("blaze", "", "Blaze", "blaze/blaze.png"),
    BOGGED("bogged", "", "Skeleton", "skeleton/bogged.png"),
    BREEZE("breeze", "", "Breeze", "breeze/breeze.png"),
    CAMEL("camel", "", "Camel", "camel/camel.png"),
    CAMEL_HUSK("camel_husk", "", "Camel", "camel/camel_husk.png"),
    CAT("cat", "tabby", "Cat", "cat/cat_tabby.png"),
    CAT_ALL_BLACK("cat", "all_black", "Cat", "cat/cat_all_black.png"),
    CAT_BLACK("cat", "black", "Cat", "cat/cat_black.png"),
    CAT_BRITISH_SHORTHAIR("cat", "british_shorthair", "Cat", "cat/cat_british_shorthair.png"),
    CAT_CALICO("cat", "calico", "Cat", "cat/cat_calico.png"),
    CAT_JELLIE("cat", "jellie", "Cat", "cat/cat_jellie.png"),
    CAT_PERSIAN("cat", "persian", "Cat", "cat/cat_persian.png"),
    CAT_RAGDOLL("cat", "ragdoll", "Cat", "cat/cat_ragdoll.png"),
    CAT_RED("cat", "red", "Cat", "cat/cat_red.png"),
    CAT_SIAMESE("cat", "siamese", "Cat", "cat/cat_siamese.png"),
    CAT_WHITE("cat", "white", "Cat", "cat/cat_white.png"),
    CAVE_SPIDER("cave_spider", "", "Spider", "spider/cave_spider.png"),
    CHICKEN("chicken", "temperate", "VanillaChicken", "chicken/chicken_temperate.png"),
    CHICKEN_COLD("chicken", "cold", "VanillaChickenCold", "chicken/chicken_cold.png"),
    CHICKEN_WARM("chicken", "warm", "VanillaChicken", "chicken/chicken_warm.png"),
    COW("cow", "temperate", "VanillaCow", "cow/cow_temperate.png"),
    COW_COLD("cow", "cold", "VanillaCowCold", "cow/cow_cold.png"),
    COW_WARM("cow", "warm", "VanillaCow", "cow/cow_warm.png"),
    DOLPHIN("dolphin", "", "Dolphin", "dolphin.png"),
    DONKEY("donkey", "", "Horse", "horse/donkey.png"),
    DROWNED("drowned", "", "Drowned", "zombie/drowned.png"),
    ELDER_GUARDIAN("elder_guardian", "", "Guardian", "guardian/guardian_elder.png"),
    ENDERMAN("enderman", "", "Enderman", "enderman/enderman.png"),
    ENDERMITE("endermite", "", "Endermite", "endermite/endermite.png"),
    EVOKER("evoker", "", "Illager", "illager/evoker.png"),
    FOX("fox", "red", "Fox", "fox/fox.png"),
    FOX_ARCTIC("fox", "snow", "Fox", "fox/fox_snow.png"),
    FROG_COLD("frog", "cold", "Frog", "frog/frog_cold.png"),
    FROG_TEMPERATE("frog", "temperate", "Frog", "frog/frog_temperate.png"),
    FROG_WARM("frog", "warm", "Frog", "frog/frog_warm.png"),
    FROSTBITE("frostbite", "", "Zombie", "zombie/frostbite.png"),
    GHAST("ghast", "", "Ghast", "ghast/ghast.png"),
    GLOW_SQUID("glow_squid", "", "Squid", "squid/glow_squid.png"),
    GOAT("goat", "", "Goat", "goat/goat.png"),
    GUARDIAN("guardian", "", "Guardian", "guardian/guardian.png"),
    HAPPY_GHAST("happy_ghast", "", "Ghast", "ghast/happy_ghast.png"),
    HOGLIN("hoglin", "", "Hoglin", "hoglin/hoglin.png"),
    HORSE("horse", "chestnut", "Horse", "horse/horse_chestnut.png"),
    HORSE_BLACK("horse", "black", "Horse", "horse/horse_black.png"),
    HORSE_BROWN("horse", "brown", "Horse", "horse/horse_brown.png"),
    HORSE_CREAMY("horse", "creamy", "Horse", "horse/horse_creamy.png"),
    HORSE_DARKBROWN("horse", "darkbrown", "Horse", "horse/horse_darkbrown.png"),
    HORSE_GRAY("horse", "gray", "Horse", "horse/horse_gray.png"),
    HORSE_WHITE("horse", "white", "Horse", "horse/horse_white.png"),
    HUSK("husk", "", "Zombie", "zombie/husk.png"),
    ILLUSIONER("illusioner", "", "Illager", "illager/illusioner.png"),
    IRON_GOLEM("iron_golem", "", "IronGolem", "iron_golem/iron_golem.png"),
    LLAMA("llama", "gray", "Llama", "llama/llama_gray.png"),
    LLAMA_BROWN("llama", "brown", "Llama", "llama/llama_brown.png"),
    LLAMA_CREAMY("llama", "creamy", "Llama", "llama/llama_creamy.png"),
    LLAMA_WHITE("llama", "white", "Llama", "llama/llama_white.png"),
    MAGMA_CUBE("magma_cube", "", "Slime", "slime/magmacube.png"),
    MOOSHROOM_BROWN("mooshroom", "brown", "Cow", "cow/mooshroom_brown.png"),
    MOOSHROOM_RED("mooshroom", "red", "Cow", "cow/mooshroom_red.png"),
    MULE("mule", "", "Horse", "horse/mule.png"),
    OCELOT("ocelot", "", "Cat", "cat/ocelot.png"),
    PANDA("panda", "", "Panda", "panda/panda.png"),
    PARCHED("parched", "", "Skeleton", "skeleton/parched.png"),
    PARROT_BLUE("parrot", "blue", "Parrot", "parrot/parrot_blue.png"),
    PARROT_CYAN("parrot", "yellow_blue", "Parrot", "parrot/parrot_yellow_blue.png"),
    PARROT_GRAY("parrot", "gray", "Parrot", "parrot/parrot_grey.png"),
    PARROT_GREEN("parrot", "green", "Parrot", "parrot/parrot_green.png"),
    PARROT_RED("parrot", "red_blue", "Parrot", "parrot/parrot_red_blue.png"),
    PHANTOM("phantom", "", "Phantom", "phantom/phantom.png"),
    PIG("pig", "temperate", "VanillaPig", "pig/pig_temperate.png"),
    PIGLIN_BRUTE("piglin_brute", "", "Piglin", "piglin/piglin_brute.png"),
    PIG_COLD("pig", "cold", "VanillaPigCold", "pig/pig_cold.png"),
    PIG_WARM("pig", "warm", "VanillaPig", "pig/pig_warm.png"),
    PILLAGER("pillager", "", "Illager", "illager/pillager.png"),
    POLAR_BEAR("polar_bear", "", "Bear", "bear/polarbear.png"),
    PUFFERFISH("pufferfish", "", "PufferFish", "fish/pufferfish.png"),
    RABBIT("rabbit", "brown", "Rabbit", "rabbit/rabbit_brown.png"),
    RABBIT_BLACK("rabbit", "black", "Rabbit", "rabbit/rabbit_black.png"),
    RABBIT_CAERBANNOG("rabbit", "caerbannog", "Rabbit", "rabbit/rabbit_caerbannog.png"),
    RABBIT_GOLD("rabbit", "gold", "Rabbit", "rabbit/rabbit_gold.png"),
    RABBIT_SALT("rabbit", "salt", "Rabbit", "rabbit/rabbit_salt.png"),
    RABBIT_WHITE("rabbit", "white", "Rabbit", "rabbit/rabbit_white.png"),
    RABBIT_WHITE_SPLOTCHED("rabbit", "white_splotched", "Rabbit", "rabbit/rabbit_white_splotched.png"),
    RAVAGER("ravager", "", "Ravager", "illager/ravager.png"),
    SALMON("salmon", "", "Salmon", "fish/salmon.png"),
    SHEEP("sheep", "", "Sheep", "sheep/sheep.png"),
    SHULKER("shulker", "", "Shulker", "shulker/shulker.png"),
    SHULKER_BLACK("shulker", "black", "Shulker", "shulker/shulker_black.png"),
    SHULKER_BLUE("shulker", "blue", "Shulker", "shulker/shulker_blue.png"),
    SHULKER_BROWN("shulker", "brown", "Shulker", "shulker/shulker_brown.png"),
    SHULKER_CYAN("shulker", "cyan", "Shulker", "shulker/shulker_cyan.png"),
    SHULKER_GRAY("shulker", "gray", "Shulker", "shulker/shulker_gray.png"),
    SHULKER_GREEN("shulker", "green", "Shulker", "shulker/shulker_green.png"),
    SHULKER_LIGHT_BLUE("shulker", "light_blue", "Shulker", "shulker/shulker_light_blue.png"),
    SHULKER_LIGHT_GRAY("shulker", "light_gray", "Shulker", "shulker/shulker_light_gray.png"),
    SHULKER_LIME("shulker", "lime", "Shulker", "shulker/shulker_lime.png"),
    SHULKER_MAGENTA("shulker", "magenta", "Shulker", "shulker/shulker_magenta.png"),
    SHULKER_ORANGE("shulker", "orange", "Shulker", "shulker/shulker_orange.png"),
    SHULKER_PINK("shulker", "pink", "Shulker", "shulker/shulker_pink.png"),
    SHULKER_PURPLE("shulker", "purple", "Shulker", "shulker/shulker_purple.png"),
    SHULKER_RED("shulker", "red", "Shulker", "shulker/shulker_red.png"),
    SHULKER_WHITE("shulker", "white", "Shulker", "shulker/shulker_white.png"),
    SHULKER_YELLOW("shulker", "yellow", "Shulker", "shulker/shulker_yellow.png"),
    SILVERFISH("silverfish", "", "Silverfish", "silverfish/silverfish.png"),
    SKELETON_HORSE("skeleton_horse", "", "Horse", "horse/horse_skeleton.png"),
    SLIME("slime", "", "Slime", "slime/slime.png"),
    SNIFFER("sniffer", "", "Sniffer", "sniffer/sniffer.png"),
    SNOW_GOLEM("snow_golem", "", "SnowGolem", "snow_golem/snow_golem.png"),
    SPIDER("spider", "", "Spider", "spider/spider.png"),
    SQUID("squid", "", "Squid", "squid/squid.png"),
    STRAY("stray", "", "Skeleton", "skeleton/stray.png"),
    STRIDER("strider", "", "Strider", "strider/strider.png"),
    TADPOLE("tadpole", "", "Tadpole", "tadpole/tadpole.png"),
    TROPICAL_FISH("tropical_fish", "", "TropicalFish", "fish/tropical_a.png"),
    TURTLE("turtle", "", "Turtle", "turtle/turtle.png"),
    VEX("vex", "", "Vex", "illager/vex.png"),
    VILLAGER("villager", "", "Villager", "villager/villager.png"),
    VINDICATOR("vindicator", "", "Illager", "illager/vindicator.png"),
    WANDERING_TRADER("wandering_trader", "", "Villager", "wandering_trader/wandering_trader.png"),
    WARDEN("warden", "", "Warden", "warden/warden.png"),
    WITCH("witch", "", "Witch", "witch/witch.png"),
    WITHER("wither", "", "Zombie", "wither/wither.png"),
    WOLF("wolf", "pale", "Wolf", "wolf/wolf.png"),
    WOLF_ASHEN("wolf", "ashen", "Wolf", "wolf/wolf_ashen.png"),
    WOLF_BLACK("wolf", "black", "Wolf", "wolf/wolf_black.png"),
    WOLF_CHESTNUT("wolf", "chestnut", "Wolf", "wolf/wolf_chestnut.png"),
    WOLF_RUSTY("wolf", "rusty", "Wolf", "wolf/wolf_rusty.png"),
    WOLF_SNOWY("wolf", "snowy", "Wolf", "wolf/wolf_snowy.png"),
    WOLF_SPOTTED("wolf", "spotted", "Wolf", "wolf/wolf_spotted.png"),
    WOLF_STRIPED("wolf", "striped", "Wolf", "wolf/wolf_striped.png"),
    WOLF_WOODS("wolf", "woods", "Wolf", "wolf/wolf_woods.png"),
    ZOGLIN("zoglin", "", "Hoglin", "hoglin/zoglin.png"),
    ZOMBIE_HORSE("zombie_horse", "", "Horse", "horse/horse_zombie.png"),
    ZOMBIE_VILLAGER("zombie_villager", "", "Villager", "zombie_villager/zombie_villager.png"),
    ZOMBIFIED_PIGLIN("zombified_piglin", "", "Piglin", "piglin/zombified_piglin.png");

    private final String entityId;
    private final String variant;
    private final String geometry;
    private final String texture;

    ModSkullType(String entityId, String variant, String geometry, String texture) {
        this.entityId = "minecraft:" + entityId;
        this.variant = variant;
        this.geometry = geometry;
        this.texture = "minecraft:textures/entity/" + texture;
    }

    public String entityId() { return entityId; }
    public String variant() { return variant; }
    public String geometry() { return geometry; }
    public String texture() { return texture; }
    public String path() { return name().toLowerCase(Locale.ROOT); }
    public String headId() { return path() + "_head"; }
    public String wallId() { return path() + "_wall_head"; }

    @Override
    public String getSerializedName() { return VanillaAdditions.MOD_ID + ":" + path(); }

    public static void registerTypes() {
        for (ModSkullType type : values()) {
            SkullBlock.Type old = SkullBlock.Type.TYPES.putIfAbsent(type.getSerializedName(), type);
            if (old != null && old != type) {
                throw new IllegalStateException("Duplicate skull type: " + type.getSerializedName());
            }
        }
    }
}
