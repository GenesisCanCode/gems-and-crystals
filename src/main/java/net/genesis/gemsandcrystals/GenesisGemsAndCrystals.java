package net.genesis.gemsandcrystals;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.genesis.gemsandcrystals.block.ModBlocks;
import net.genesis.gemsandcrystals.creativeModeTab.ModCreativeTabs;
import net.genesis.gemsandcrystals.item.ModItems;
import net.genesis.gemsandcrystals.util.Modtags;
import net.genesis.gemsandcrystals.worldgen.ModPlacedFeatures;
import net.minecraft.resources.Identifier;

import net.minecraft.world.level.levelgen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GenesisGemsAndCrystals implements ModInitializer {
	public static final String MOD_ID = "gems-and-crystals";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeTabs.initialise();
		Modtags.initialise();
		ModItems.initialise();
		ModBlocks.initialize();

		BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), GenerationStep.Decoration.LOCAL_MODIFICATIONS,
				ModPlacedFeatures.CITRINE_GEODE_PLACED_KEY);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
