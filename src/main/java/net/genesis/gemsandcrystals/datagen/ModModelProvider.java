package net.genesis.gemsandcrystals.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.genesis.gemsandcrystals.block.ModBlocks;
import net.genesis.gemsandcrystals.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.resources.Identifier;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.CITRINE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_CITRINE);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_CITRINE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_CITRINE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_CITRINE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.FULL_GROWN_CITRINE_CLUSTER);

        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.POLISHING_WHEEL);
        Identifier modelId = ModelLocationUtils.getModelLocation(ModBlocks.POLISHING_WHEEL);
        blockModelGenerators.registerSimpleItemModel(ModBlocks.POLISHING_WHEEL, modelId);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.CITRINE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.POLISHED_CITRINE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CITRINE_CHARM, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModBlocks.SMALL_CITRINE_CLUSTER.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModBlocks.MEDIUM_CITRINE_CLUSTER.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModBlocks.LARGE_CITRINE_CLUSTER.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModBlocks.FULL_GROWN_CITRINE_CLUSTER.asItem(), ModelTemplates.FLAT_ITEM);
    }
}