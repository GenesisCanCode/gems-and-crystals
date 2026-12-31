package net.genesis.gemsandcrystals.block;

import net.genesis.gemsandcrystals.GenesisGemsAndCrystals;
import net.genesis.gemsandcrystals.block.custom.BuddingCitrineBlock;
import net.genesis.gemsandcrystals.block.custom.CitrineBlock;
import net.genesis.gemsandcrystals.block.custom.PolishingWheelBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class ModBlocks {

    public static final Block CITRINE_BLOCK = registerBlock("citrine_block",
            properties -> new CitrineBlock(properties.strength(1.15f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final Block BUDDING_CITRINE = registerBlock("budding_citrine",
            properties -> new BuddingCitrineBlock(properties.strength(1.15f)
                    .requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final Block SMALL_CITRINE_CLUSTER = registerBlock("small_citrine_cluster",
            properties -> new AmethystClusterBlock(3, 6,
                    properties.sound(SoundType.AMETHYST).strength(1.5F).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final Block MEDIUM_CITRINE_CLUSTER = registerBlock("medium_citrine_cluster",
            properties -> new AmethystClusterBlock(4, 6,
                    properties.sound(SoundType.AMETHYST).strength(1.5F).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final Block LARGE_CITRINE_CLUSTER = registerBlock("large_citrine_cluster",
            properties -> new AmethystClusterBlock(5, 8,
                    properties.sound(SoundType.AMETHYST).strength(1.5F).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final Block FULL_GROWN_CITRINE_CLUSTER = registerBlock("full_grown_citrine_cluster",
            properties -> new AmethystClusterBlock(7, 10,
                    properties.sound(SoundType.AMETHYST).strength(1.5F).noOcclusion().pushReaction(PushReaction.POPPED)
                            .lightLevel(state -> 5)));

    public static final Block POLISHING_WHEEL = registerBlock("polishing_wheel",
            properties -> new PolishingWheelBlock(properties.sound(SoundType.NETHERITE_BLOCK).noOcclusion()));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(GenesisGemsAndCrystals.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(GenesisGemsAndCrystals.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(GenesisGemsAndCrystals.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GenesisGemsAndCrystals.MOD_ID, name)))));
    }

    public static void initialize() {
        GenesisGemsAndCrystals.LOGGER.info("registering mod blocks for genesis' gems and crystals");
    }
}
