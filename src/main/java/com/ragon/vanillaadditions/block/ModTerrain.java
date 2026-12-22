package com.ragon.vanillaadditions.block;

import com.ragon.vanillaadditions.block.custom.FarmlandSlabBlock;
import com.ragon.vanillaadditions.block.custom.TerrainSlabBlock;
import com.ragon.vanillaadditions.block.custom.TerrainStairBlock;
import com.ragon.vanillaadditions.event.TerrainToolEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModTerrain {
    private ModTerrain() {}
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks("vanillaadditions");
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("vanillaadditions");

    public enum Soil {
        GRASS("grass_block", Blocks.GRASS_BLOCK), DIRT("dirt", Blocks.DIRT),
        ROOTED("rooted_dirt", Blocks.ROOTED_DIRT), COARSE("coarse_dirt", Blocks.COARSE_DIRT),
        MYCELIUM("mycelium", Blocks.MYCELIUM), CLAY("clay", Blocks.CLAY),
        PODZOL("podzol", Blocks.PODZOL), MUD("mud", Blocks.MUD),
        PATH("dirt_path", Blocks.DIRT_PATH);

        public final Block base;
        public final DeferredBlock<TerrainSlabBlock> slab;
        public final DeferredBlock<TerrainStairBlock> stairs;

        Soil(String id, Block base) {
            this.base = base;
            slab = BLOCKS.registerBlock(id + "_slab", p -> new TerrainSlabBlock(this, p),
                    () -> BlockBehaviour.Properties.ofLegacyCopy(base));
            stairs = BLOCKS.registerBlock(id + "_stairs", p -> new TerrainStairBlock(this, p),
                    () -> BlockBehaviour.Properties.ofLegacyCopy(base));
            ITEMS.registerSimpleBlockItem(slab);
            ITEMS.registerSimpleBlockItem(stairs);
        }

        public BlockState matching(BlockState from) {
            Block target = from.getBlock() instanceof TerrainStairBlock ? stairs.get() : slab.get();
            return target.withPropertiesOf(from);
        }
    }

    public static final DeferredBlock<FarmlandSlabBlock> FARM =
            BLOCKS.registerBlock("farmland_slab", FarmlandSlabBlock::new,
                    () -> BlockBehaviour.Properties.ofLegacyCopy(Blocks.FARMLAND));
    static { ITEMS.registerSimpleBlockItem(FARM); }

    public static void register(IEventBus bus) {
        Soil.values(); // Inicializa las dos formas de cada material antes del registro.
        BLOCKS.register(bus);
        ITEMS.register(bus);
        NeoForge.EVENT_BUS.addListener(TerrainToolEvents::interact);
    }

    public static boolean owns(Block block) {
        return block instanceof TerrainSlabBlock || block instanceof TerrainStairBlock
                || block instanceof FarmlandSlabBlock;
    }

    public static boolean owns(Item item) {
        return item instanceof BlockItem bi && owns(bi.getBlock());
    }
}
