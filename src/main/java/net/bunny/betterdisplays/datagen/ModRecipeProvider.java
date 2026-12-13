package net.bunny.betterdisplays.datagen;

import net.bunny.betterdisplays.block.ModBlocks;
import net.bunny.betterdisplays.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jspecify.annotations.NonNull;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    private static final Set<String> UNPLACEABLE = Set.of("earth", "fire", "water", "wind");

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries, @NonNull RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {

                buildItemFrameRecipes();
                buildArmorStandRecipes();
                buildColoredNameTagRecipes();
                buildGradientNameTagRecipes();
                buildPaintingStonecutting();
                buildItemStandRecipes();
                buildPedestalRecipes();
            }

            public void buildPedestalRecipes() {
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STONE_PEDESTAL)
                        .pattern("   ")
                        .pattern(" A ")
                        .pattern("XXX")
                        .define('A', Blocks.COBBLESTONE)
                        .define('X', Blocks.STONE)
                        .unlockedBy(getHasName(Items.STONE), has(Items.STONE))
                        .group("pedestal")
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRANITE_PEDESTAL)
                        .pattern("   ")
                        .pattern(" A ")
                        .pattern("XXX")
                        .define('A', Blocks.GRANITE)
                        .define('X', Blocks.POLISHED_GRANITE)
                        .unlockedBy(getHasName(Items.POLISHED_GRANITE), has(Items.POLISHED_GRANITE))
                        .group("pedestal")
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DIORITE_PEDESTAL)
                        .pattern("   ")
                        .pattern(" A ")
                        .pattern("XXX")
                        .define('A', Blocks.DIORITE)
                        .define('X', Blocks.POLISHED_DIORITE)
                        .unlockedBy(getHasName(Items.POLISHED_DIORITE), has(Items.POLISHED_DIORITE))
                        .group("pedestal")
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ANDESITE_PEDESTAL)
                        .pattern("   ")
                        .pattern(" A ")
                        .pattern("XXX")
                        .define('A', Blocks.ANDESITE)
                        .define('X', Blocks.POLISHED_ANDESITE)
                        .unlockedBy(getHasName(Items.POLISHED_ANDESITE), has(Items.POLISHED_ANDESITE))
                        .group("pedestal")
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACKSTONE_PEDESTAL)
                        .pattern("   ")
                        .pattern(" A ")
                        .pattern("XXX")
                        .define('A', Blocks.BLACKSTONE)
                        .define('X', Blocks.POLISHED_BLACKSTONE)
                        .unlockedBy(getHasName(Items.POLISHED_BLACKSTONE), has(Items.POLISHED_BLACKSTONE))
                        .group("pedestal")
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DEEPSLATE_PEDESTAL)
                        .pattern("   ")
                        .pattern(" A ")
                        .pattern("XXX")
                        .define('A', Blocks.DEEPSLATE)
                        .define('X', Blocks.POLISHED_DEEPSLATE)
                        .unlockedBy(getHasName(Items.POLISHED_DEEPSLATE), has(Items.POLISHED_DEEPSLATE))
                        .group("pedestal")
                        .save(output);
            }

            public void buildPaintingStonecutting() {
                registries.lookupOrThrow(Registries.PAINTING_VARIANT)
                        .listElements()
                        .filter(variant -> {
                            Identifier id = variant.unwrapKey().orElseThrow().identifier();
                            return !(id.getNamespace().equals("minecraft") && UNPLACEABLE.contains(id.getPath()));
                        })
                        .forEach(this::paintingRecipe);
            }

            public void buildItemFrameRecipes() {
                shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.SMALL_ITEM_FRAME)
                        .pattern(" X ")
                        .pattern("XAX")
                        .pattern(" X ")
                        .define('A', Items.LEATHER)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.BIG_ITEM_FRAME)
                        .pattern("XAX")
                        .pattern("AAA")
                        .pattern("XAX")
                        .define('A', Items.LEATHER)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                        .save(output);

                shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.SMALL_GLOW_ITEM_FRAME)
                        .requires(Items.GLOW_INK_SAC)
                        .requires(ModItems.SMALL_GLOW_ITEM_FRAME)
                        .unlockedBy(getHasName(ModItems.SMALL_GLOW_ITEM_FRAME), has(ModItems.SMALL_GLOW_ITEM_FRAME))
                        .save(output);

                shapeless(RecipeCategory.BUILDING_BLOCKS, ModItems.BIG_GLOW_ITEM_FRAME)
                        .requires(Items.GLOW_INK_SAC)
                        .requires(ModItems.BIG_GLOW_ITEM_FRAME)
                        .unlockedBy(getHasName(ModItems.BIG_GLOW_ITEM_FRAME), has(ModItems.BIG_GLOW_ITEM_FRAME))
                        .save(output);
            }

            public void buildArmorStandRecipes() {
                shaped(RecipeCategory.MISC, ModItems.PLATELESS_ARMOR_STAND)
                        .pattern("XXX")
                        .pattern(" X ")
                        .pattern("X X")
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.SMALL_PLATELESS_ARMOR_STAND)
                        .pattern("X X")
                        .pattern(" X ")
                        .pattern("X X")
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.SMALL_ARMOR_STAND)
                        .pattern("X X")
                        .pattern(" X ")
                        .pattern("XAX")
                        .define('X', Items.STICK)
                        .define('A', Items.SMOOTH_STONE_SLAB)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);
            }

            public void buildColoredNameTagRecipes() {
                nameTagRecipe(ModItems.LIGHT_GRAY_NAME_TAG, Items.LIGHT_GRAY_DYE);
                nameTagRecipe(ModItems.GRAY_NAME_TAG, Items.GRAY_DYE);
                nameTagRecipe(ModItems.BLACK_NAME_TAG, Items.BLACK_DYE);
                nameTagRecipe(ModItems.BROWN_NAME_TAG, Items.BROWN_DYE);
                nameTagRecipe(ModItems.RED_NAME_TAG, Items.RED_DYE);
                nameTagRecipe(ModItems.ORANGE_NAME_TAG, Items.ORANGE_DYE);
                nameTagRecipe(ModItems.YELLOW_NAME_TAG, Items.YELLOW_DYE);
                nameTagRecipe(ModItems.LIME_NAME_TAG, Items.LIME_DYE);
                nameTagRecipe(ModItems.GREEN_NAME_TAG, Items.GREEN_DYE);
                nameTagRecipe(ModItems.CYAN_NAME_TAG, Items.CYAN_DYE);
                nameTagRecipe(ModItems.LIGHT_BLUE_NAME_TAG, Items.LIGHT_BLUE_DYE);
                nameTagRecipe(ModItems.BLUE_NAME_TAG, Items.BLUE_DYE);
                nameTagRecipe(ModItems.PURPLE_NAME_TAG, Items.PURPLE_DYE);
                nameTagRecipe(ModItems.MAGENTA_NAME_TAG, Items.MAGENTA_DYE);
                nameTagRecipe(ModItems.PINK_NAME_TAG, Items.PINK_DYE);
            }

            public void buildGradientNameTagRecipes() {
                gradientTagRecipe(ModItems.AQUAMARINE_NAME_TAG, ModItems.LIGHT_BLUE_NAME_TAG, Items.PRISMARINE_SHARD, Items.NAUTILUS_SHELL, Items.PRISMARINE_CRYSTALS);
                gradientTagRecipe(ModItems.VOLCANIC_NAME_TAG, ModItems.RED_NAME_TAG, Items.REDSTONE, Items.MUSIC_DISC_LAVA_CHICKEN, Items.OBSIDIAN);
                gradientTagRecipe(ModItems.BLOSSOM_NAME_TAG, ModItems.MAGENTA_NAME_TAG, Items.PINK_PETALS, Items.CHORUS_FLOWER, Items.CACTUS_FLOWER);
                gradientTagRecipe(ModItems.PEACH_NAME_TAG, ModItems.ORANGE_NAME_TAG, Items.RESIN_CLUMP, Items.TRIAL_KEY, Items.GLISTERING_MELON_SLICE);
                gradientTagRecipe(ModItems.FRAGRANT_NAME_TAG, ModItems.PINK_NAME_TAG, Items.PHANTOM_MEMBRANE, Items.DRAGON_BREATH, Items.EMERALD);
                gradientTagRecipe(ModItems.RADIOACTIVE_NAME_TAG, ModItems.LIME_NAME_TAG, Items.TURTLE_SCUTE, Items.ENDER_EYE, Items.SLIME_BALL);
                gradientTagRecipe(ModItems.CATACLYSM_NAME_TAG, ModItems.BLACK_NAME_TAG, Items.FERMENTED_SPIDER_EYE, Items.OMINOUS_BOTTLE, Items.WEEPING_VINES);
                gradientTagRecipe(ModItems.IMMOLATION_NAME_TAG, ModItems.BROWN_NAME_TAG, Items.MAGMA_CREAM, Items.GOAT_HORN, Items.BLAZE_POWDER);
                gradientTagRecipe(ModItems.IRIDESCENT_NAME_TAG, ModItems.BLUE_NAME_TAG, Items.GLOW_INK_SAC, Items.RABBIT_FOOT, Items.AMETHYST_SHARD);
                gradientTagRecipe(ModItems.PRIMORDIAL_NAME_TAG, ModItems.YELLOW_NAME_TAG, Items.TURTLE_EGG, Items.SKELETON_SKULL, Items.EXPERIENCE_BOTTLE);
                gradientTagRecipe(ModItems.WISP_NAME_TAG, ModItems.LIGHT_BLUE_NAME_TAG, Items.DISC_FRAGMENT_5, Items.DRIED_GHAST, Items.ECHO_SHARD);
                gradientTagRecipe(ModItems.ASHEN_NAME_TAG, ModItems.GRAY_NAME_TAG, Items.WIND_CHARGE, Items.NETHER_STAR, Items.GUNPOWDER);
            }

            public void buildItemStandRecipes() {
                itemStandRecipe(ModBlocks.WHITE_ITEM_STAND, Items.WHITE_CARPET);
                itemStandRecipe(ModBlocks.BLACK_ITEM_STAND, Items.BLACK_CARPET);
                itemStandRecipe(ModBlocks.LIGHT_GRAY_ITEM_STAND, Items.LIGHT_GRAY_CARPET);
                itemStandRecipe(ModBlocks.GRAY_ITEM_STAND, Items.GRAY_CARPET);
                itemStandRecipe(ModBlocks.BROWN_ITEM_STAND, Items.BROWN_CARPET);
                itemStandRecipe(ModBlocks.RED_ITEM_STAND, Items.RED_CARPET);
                itemStandRecipe(ModBlocks.ORANGE_ITEM_STAND, Items.ORANGE_CARPET);
                itemStandRecipe(ModBlocks.YELLOW_ITEM_STAND, Items.YELLOW_CARPET);
                itemStandRecipe(ModBlocks.LIME_ITEM_STAND, Items.LIME_CARPET);
                itemStandRecipe(ModBlocks.GREEN_ITEM_STAND, Items.GREEN_CARPET);
                itemStandRecipe(ModBlocks.CYAN_ITEM_STAND, Items.CYAN_CARPET);
                itemStandRecipe(ModBlocks.LIGHT_BLUE_ITEM_STAND, Items.LIGHT_BLUE_CARPET);
                itemStandRecipe(ModBlocks.BLUE_ITEM_STAND, Items.BLUE_CARPET);
                itemStandRecipe(ModBlocks.PURPLE_ITEM_STAND, Items.PURPLE_CARPET);
                itemStandRecipe(ModBlocks.MAGENTA_ITEM_STAND, Items.MAGENTA_CARPET);
                itemStandRecipe(ModBlocks.PINK_ITEM_STAND, Items.PINK_CARPET);
            }

            private void nameTagRecipe(Item nameTag, Item dye) {
                shapeless(RecipeCategory.MISC, nameTag)
                        .requires(Items.PAPER)
                        .requires(Items.DIAMOND)
                        .requires(dye)
                        .unlockedBy(getHasName(dye), has(dye))
                        .group("colored_name_tag")
                        .save(output);
            }

            private void gradientTagRecipe(Item out, Item tag, Item corner, Item top, Item side) {
                shaped(RecipeCategory.MISC, out)
                        .pattern("ABA")
                        .pattern("CTC")
                        .pattern("ACA")
                        .define('A', corner)
                        .define('B', top)
                        .define('C', side)
                        .define('T', tag)
                        .unlockedBy(getHasName(corner), has(corner))
                        .group("gradient_name_tag")
                        .save(output);
            }

            private void paintingRecipe(Holder<PaintingVariant> variant) {
                Identifier variantId = variant.unwrapKey().orElseThrow().identifier();

                ItemStackTemplate result = new ItemStackTemplate(
                        Items.PAINTING,
                        DataComponentPatch.builder()
                                .set(DataComponents.PAINTING_VARIANT, variant)
                                .build());

                ResourceKey<Recipe<?>> key = ResourceKey.create(Registries.RECIPE,
                        Identifier.fromNamespaceAndPath("bunnys-better-displays",
                                "painting_" + variantId.getNamespace() + "_" + variantId.getPath() + "_from_stonecutting"));

                Recipe<?> recipe = new StonecutterRecipe(new Recipe.CommonInfo(true), Ingredient.of(Items.PAINTING), result);
                output.accept(key, recipe, null);
            }

            private void itemStandRecipe(Block stand, Item carpet) {
                shaped(RecipeCategory.DECORATIONS, stand)
                        .pattern("P")
                        .pattern("C")
                        .define('P', ItemTags.WOODEN_PRESSURE_PLATES)
                        .define('C', carpet)
                        .unlockedBy(getHasName(carpet), has(carpet))
                        .group("colored_item_stand")
                        .save(output);
            }
        };
    }

    @Override
    public @NonNull String getName() {
        return "Bunny's Better Displays Recipes";
    }
}
