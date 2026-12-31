package net.genesis.gemsandcrystals.creativeModeTab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.genesis.gemsandcrystals.GenesisGemsAndCrystals;
import net.genesis.gemsandcrystals.block.ModBlocks;
import net.genesis.gemsandcrystals.item.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeTabs {

    public static final CreativeModeTab GEMS_CRYSTALS_CREATIVE_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(GenesisGemsAndCrystals.MOD_ID, "fluorite_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CITRINE_SHARD))
                    .title(Component.translatable("creativemodetab.gems-and-crystals.gems-and-crystals"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CITRINE_SHARD);
                        output.accept(ModItems.POLISHED_CITRINE);
                        output.accept(ModItems.CITRINE_CHARM);
                        output.accept(ModBlocks.CITRINE_BLOCK);
                        output.accept(ModBlocks.BUDDING_CITRINE);
                        output.accept(ModBlocks.SMALL_CITRINE_CLUSTER);
                        output.accept(ModBlocks.MEDIUM_CITRINE_CLUSTER);
                        output.accept(ModBlocks.LARGE_CITRINE_CLUSTER);
                        output.accept(ModBlocks.FULL_GROWN_CITRINE_CLUSTER);
                        output.accept(ModBlocks.POLISHING_WHEEL);

                    }).build());

    public static void initialise() {
        GenesisGemsAndCrystals.LOGGER.info("Registering Creative Mode Tabs for genesis gems and crystals");
    }
}
