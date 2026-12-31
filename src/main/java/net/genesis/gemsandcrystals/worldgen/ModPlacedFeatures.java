package net.genesis.gemsandcrystals.worldgen;

import net.genesis.gemsandcrystals.GenesisGemsAndCrystals;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.ArrayList;
import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> CITRINE_GEODE_PLACED_KEY = ResourceKey.create(
            Registries.PLACED_FEATURE, GenesisGemsAndCrystals.id("citrine_geode_placed")
    );

    public static void configure(final BootstrapContext<PlacedFeature> context) {
        HolderGetter<Feature> features = context.lookup(Registries.FEATURE);

        List<PlacementModifier> citrineGeodeModifiers = List.of(
                RarityFilter.onAverageOnceEvery(24),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(30)),
                BiomeFilter.biome()
        );

        context.register(CITRINE_GEODE_PLACED_KEY, new PlacedFeature(features.getOrThrow(ModFeatures.CITRINE_GEODE_KEY),
                citrineGeodeModifiers));

    }
}
