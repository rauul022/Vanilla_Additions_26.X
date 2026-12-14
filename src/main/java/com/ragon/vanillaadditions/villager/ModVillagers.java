package com.ragon.vanillaadditions.villager;

import com.google.common.collect.ImmutableSet;
import com.ragon.vanillaadditions.VanillaAdditions;
import com.ragon.vanillaadditions.block.ModBlocks;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.TradeSet;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.Set;

public final class ModVillagers {
    private static final String MOD = VanillaAdditions.MOD_ID;
    public static final DeferredRegister<PoiType> POIS = DeferredRegister.create(Registries.POINT_OF_INTEREST_TYPE,MOD);
    public static final DeferredRegister<VillagerProfession> PROFESSIONS = DeferredRegister.create(Registries.VILLAGER_PROFESSION,MOD);
    public static final DeferredHolder<PoiType,PoiType> CARPENTER_POI = POIS.register("carpenter", () -> new PoiType(Set.copyOf(ModBlocks.SAWMILL.get().getStateDefinition().getPossibleStates()),1,1));
    public static final DeferredHolder<VillagerProfession,VillagerProfession> CARPENTER = PROFESSIONS.register("carpenter", () -> {
        var trades = new Int2ObjectOpenHashMap<ResourceKey<TradeSet>>();
        for(int level=1;level<=5;level++) trades.put(level,ResourceKey.create(Registries.TRADE_SET,Identifier.fromNamespaceAndPath(MOD,"carpenter/level_"+level)));
        return new VillagerProfession(Component.translatable("entity.minecraft.villager.vanillaadditions.carpenter"),
                poi -> poi.is(CARPENTER_POI.key()), poi -> poi.is(CARPENTER_POI.key()), ImmutableSet.of(),ImmutableSet.of(),null,trades);
    });
    public static void register(IEventBus bus) { POIS.register(bus); PROFESSIONS.register(bus); }
}
