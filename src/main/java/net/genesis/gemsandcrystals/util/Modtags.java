package net.genesis.gemsandcrystals.util;

import net.genesis.gemsandcrystals.GenesisGemsAndCrystals;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class Modtags {

    public static final TagKey<Item> CAN_BE_POLISHED = TagKey.create(Registries.ITEM, GenesisGemsAndCrystals.id("can_be_polished"));

    public static void initialise() {
        GenesisGemsAndCrystals.LOGGER.info("initialising mod tags for genesis gems and crystals");
    }
}
