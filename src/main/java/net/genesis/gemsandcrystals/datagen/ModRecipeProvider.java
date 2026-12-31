package net.genesis.gemsandcrystals.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.genesis.gemsandcrystals.block.ModBlocks;
import net.genesis.gemsandcrystals.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        return new RecipeProvider(recipeContext, advancementContext) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);
                shaped(RecipeCategory.TOOLS, ModItems.CITRINE_CHARM, 1)
                        .pattern(" A ")
                        .pattern("ABA")
                        .pattern(" A ")
                        .define('A', Items.IRON_INGOT)
                        .define('B', ModItems.POLISHED_CITRINE)
                        .unlockedBy(getHasName(ModItems.CITRINE_SHARD), has(ModItems.CITRINE_SHARD))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CITRINE_BLOCK, 1)
                        .pattern("AA")
                        .pattern("AA")
                        .define('A', ModItems.CITRINE_SHARD)
                        .unlockedBy(getHasName(ModItems.CITRINE_SHARD), has(ModItems.CITRINE_SHARD))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.POLISHING_WHEEL)
                        .pattern(" AA")
                        .pattern(" B ")
                        .pattern("CCC")
                        .define('A', Items.STICK)
                        .define('B', ItemTags.LOGS_THAT_BURN)
                        .define('C', Blocks.SMOOTH_STONE);


            }
        };
    }

    @Override
    public String getName() {
        return "ExampleModRecipeProvider";
    }
}
