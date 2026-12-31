package net.genesis.gemsandcrystals.item;

import net.genesis.gemsandcrystals.GenesisGemsAndCrystals;
import net.genesis.gemsandcrystals.item.custom.CrystalCharmItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import java.util.function.Function;

public class ModItems {

    public static final Item CITRINE_SHARD = registerItem("citrine_shard", Item::new);
    public static final Item POLISHED_CITRINE = registerItem("polished_citrine", Item::new);
    public static final Item CITRINE_CHARM = registerItem("citrine_charm",
            properties -> new CrystalCharmItem(MobEffects.SPEED,
            properties.stacksTo(1).rarity(Rarity.EPIC)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(GenesisGemsAndCrystals.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(GenesisGemsAndCrystals.MOD_ID, name)))));
    }

    public static void initialise() {
        GenesisGemsAndCrystals.LOGGER.info("registering mod Items for genesis' gems and crystals");
    }

}