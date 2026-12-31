package net.genesis.gemsandcrystals.worldgen;

import net.genesis.gemsandcrystals.GenesisGemsAndCrystals;
import net.genesis.gemsandcrystals.block.ModBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.GeodeFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import java.util.List;

public class ModFeatures {

    public static final ResourceKey<Feature> CITRINE_GEODE_KEY = ResourceKey.create(Registries.FEATURE,
            GenesisGemsAndCrystals.id("citrine_geode"));

    public static void configure(final BootstrapContext<Feature> context) {
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);
        HolderGetter<Feature> configuredFeatures = context.lookup(Registries.FEATURE);

        context.register(
                CITRINE_GEODE_KEY,
                new GeodeFeature(
                        new GeodeBlockSettings(
                                BlockStateProvider.holderOf(Blocks.AIR),
                                BlockStateProvider.holderOf(ModBlocks.CITRINE_BLOCK),
                                BlockStateProvider.holderOf(ModBlocks.BUDDING_CITRINE),
                                BlockStateProvider.holderOf(Blocks.CALCITE),
                                BlockStateProvider.holderOf(Blocks.SMOOTH_BASALT),
                                List.of(
                                        ModBlocks.SMALL_CITRINE_CLUSTER.defaultBlockState(),
                                        ModBlocks.MEDIUM_CITRINE_CLUSTER.defaultBlockState(),
                                        ModBlocks.LARGE_CITRINE_CLUSTER.defaultBlockState(),
                                        ModBlocks.FULL_GROWN_CITRINE_CLUSTER.defaultBlockState()
                                ),
                                blocks.getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE),
                                blocks.getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)
                        ),
                        new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                        new GeodeCrackSettings(0.95, 2.0, 2),
                        0.35,
                        0.083,
                        true,
                        UniformInt.of(4, 6),
                        UniformInt.of(3, 4),
                        UniformInt.of(1, 2),
                        -16,
                        16,
                        0.05,
                        1
                )
        );
    }
}
