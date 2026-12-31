package net.genesis.gemsandcrystals.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.genesis.gemsandcrystals.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.CITRINE_BLOCK.builtInRegistryHolder().key())
                .add(ModBlocks.BUDDING_CITRINE.builtInRegistryHolder().key())
                .add(ModBlocks.SMALL_CITRINE_CLUSTER.builtInRegistryHolder().key())
                .add(ModBlocks.MEDIUM_CITRINE_CLUSTER.builtInRegistryHolder().key())
                .add(ModBlocks.LARGE_CITRINE_CLUSTER.builtInRegistryHolder().key())
                .add(ModBlocks.FULL_GROWN_CITRINE_CLUSTER.builtInRegistryHolder().key())
                .add(ModBlocks.POLISHING_WHEEL.builtInRegistryHolder().key());
    }

}