package com.ragon.vanillaadditions;

import com.ragon.vanillaadditions.block.ModBlocks;
import com.ragon.vanillaadditions.block.ModTerrain;
import com.ragon.vanillaadditions.block.ModVerticalSlabs;
import com.ragon.vanillaadditions.block.custom.CornCrop;
import com.ragon.vanillaadditions.block.entity.ModBlockEntities;
import com.ragon.vanillaadditions.component.UpdateComponents;
import com.ragon.vanillaadditions.creativemodetab.ModCreativeModeTabs;
import com.ragon.vanillaadditions.effect.ModEffects;
import com.ragon.vanillaadditions.event.*;
import com.ragon.vanillaadditions.fluid.ModFluids;
import com.ragon.vanillaadditions.item.ModItems;
import com.ragon.vanillaadditions.menu.ModMenus;
import com.ragon.vanillaadditions.network.SawmillSelectionPayload;
import com.ragon.vanillaadditions.recipe.CoffeeRecipe;
import com.ragon.vanillaadditions.recipe.PotDyeRecipe;
import com.ragon.vanillaadditions.sound.ModSounds;
import com.ragon.vanillaadditions.block.head.ModMobHeads;
import com.ragon.vanillaadditions.villager.ModVillagers;
import net.minecraft.world.item.CreativeModeTabs;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(VanillaAdditions.MOD_ID)
public class VanillaAdditions {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "vanillaadditions";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();






    // Create a Deferred Register to hold Blocks which will all be registered under the "vanillaadditions" namespace
    //public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "vanillaadditions" namespace
    //public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "vanillaadditions" namespace
    //public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Creates a new Block with the id "vanillaadditions:example_block", combining the namespace and path
    //public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock("example_block", p -> p.mapColor(MapColor.STONE));
    // Creates a new BlockItem with the id "vanillaadditions:example_block", combining the namespace and path
    //public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", EXAMPLE_BLOCK);

    // Creates a new food item with the id "vanillaadditions:example_id", nutrition 1 and saturation 2
    //public static final DeferredItem<Item> EXAMPLE_ITEM = ITEMS.registerSimpleItem("example_item", p -> p.food(new FoodProperties.Builder()
    //        .alwaysEdible().nutrition(1).saturationModifier(2f).build()));

    // Creates a creative tab with the id "vanillaadditions:example_tab" for the example item, that is placed after the combat tab
    //public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
    //        .title(Component.translatable("itemGroup.vanillaadditions")) //The language key for the title of your CreativeModeTab
    //        .withTabsBefore(CreativeModeTabs.COMBAT)
    //        .icon(() -> EXAMPLE_ITEM.get().getDefaultInstance())
    //        .displayItems((parameters, output) -> {
    //            output.accept(EXAMPLE_ITEM.get());// Add the example item to the tab. For your own tabs, this method is preferred over the event
    //        }).build());

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public VanillaAdditions(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Otros
        ModEffects.register(modEventBus);
        ModSounds.register(modEventBus);
        UpdateComponents.register(modEventBus);
        CoffeeRecipe.register(modEventBus);
        NeoForge.EVENT_BUS.addListener(InsomniaEvents::onPhantoms);
        NeoForge.EVENT_BUS.addListener(InsomniaEvents::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(ButterEvents::onPlayerTick);
        NeoForge.EVENT_BUS.addListener(ButterEvents::onEntityTick);

        /* ======================================================= */
        /* MOB HEADS                                               */
        /* ======================================================= */
        ModMobHeads.register(modEventBus);

        // Register the Deferred Register to the mod event bus so items get registered
        ModItems.register(modEventBus);

        // Register the Deferred Register to the mod event bus so tabs get registered
        ModCreativeModeTabs.register(modEventBus);

        // Register the Deferred Register to the mod event bus so blocks get registered
        ModBlocks.register(modEventBus);
        ModTerrain.register(modEventBus);

        // Register Block Entities
        ModBlockEntities.register(modEventBus);


        // Vertical Slabs
        ModVerticalSlabs.register(modEventBus);

        // Sawmill
        ModMenus.register(modEventBus);
        modEventBus.addListener(SawmillSelectionPayload::register);

        // Other imp
        ModFluids.register(modEventBus);
        PotDyeRecipe.register(modEventBus);
        modEventBus.addListener(PotBlockEntityEvents::addDecoratedPots);
        modEventBus.addListener(com.ragon.vanillaadditions.block.custom.IronChestBlock::addValidBlocks);
        NeoForge.EVENT_BUS.addListener(SignDisplayEvents::interactBlock);
        NeoForge.EVENT_BUS.addListener(PotEvents::interactBlock);
        NeoForge.EVENT_BUS.addListener(CopperRailEvents::interactBlock);
        NeoForge.EVENT_BUS.addListener(MetalWeathering::interactBlock);
        NeoForge.EVENT_BUS.addListener(FluidBucketEvents::interactBlock);
        NeoForge.EVENT_BUS.addListener(MobBucketEvents::interactMob);
        NeoForge.EVENT_BUS.addListener(ChocolatePoolEvents::playerTick);


        // Villagers
        ModVillagers.register(modEventBus);

        /* ======================================================= */
        /* CROP HARVEST EVENTS                                     */
        /* ======================================================= */
        NeoForge.EVENT_BUS.addListener(CornCrop::onBreak);




        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (VanillaAdditions) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(
                ModConfig.Type.LOCAL,
                Config.SPEC
        );
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(MetalWeathering::initialize);

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.FRIED_EGG);
        }

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {



        // Do something when the server starts
        //LOGGER.info("HELLO from server starting");
    }
}
