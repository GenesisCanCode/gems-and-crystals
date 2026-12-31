package net.genesis.gemsandcrystals.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.genesis.gemsandcrystals.block.ModBlocks;
import net.genesis.gemsandcrystals.item.ModItems;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.CITRINE_BLOCK);
        dropWhenSilkTouch(ModBlocks.BUDDING_CITRINE);
        dropWhenSilkTouch(ModBlocks.SMALL_CITRINE_CLUSTER);
        dropWhenSilkTouch(ModBlocks.MEDIUM_CITRINE_CLUSTER);
        dropWhenSilkTouch(ModBlocks.LARGE_CITRINE_CLUSTER);
        add(ModBlocks.FULL_GROWN_CITRINE_CLUSTER, block ->
                createClusterDrop(block, ModItems.CITRINE_SHARD));

    }

    private LootTable.Builder createClusterDrop(Block clusterBlock, Item shardItem) {
        return createSilkTouchDispatchTable(
                clusterBlock,
                AlternativesEntry.alternatives(
                        LootItem.lootTableItem(shardItem)
                                .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(this.items, ItemTags.CLUSTER_MAX_HARVESTABLES)))
                                .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(4)))
                                .apply(ApplyBonusCount.addOreBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE))),
                        applyExplosionDecay(
                                clusterBlock,
                                LootItem.lootTableItem(shardItem)
                                        .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        )
                )
        );
    }

}