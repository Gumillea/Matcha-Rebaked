package com.gumillea.matchaflavoured.core.util.jei;

import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.common.block.SackBlock;
import com.gumillea.matchaflavoured.core.data.tags.MFItemTags;
import mezz.jei.common.platform.IPlatformIngredientHelper;
import mezz.jei.common.platform.Services;
import net.minecraft.core.NonNullList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.Block;

import java.util.Arrays;
import java.util.List;

public class SackColoringRecipeMaker {
    private static final String group = "jei.matchaflavoured.sack.color";

    public static List<RecipeHolder<CraftingRecipe>> createRecipes() {
        Ingredient baseShulkerIngredient = Ingredient.of(MFItemTags.SACKS);
        return Arrays.stream(DyeColor.values()).map((color) -> createRecipe(color, baseShulkerIngredient)).toList();
    }

    private static RecipeHolder<CraftingRecipe> createRecipe(DyeColor color, Ingredient baseShulkerIngredient) {
        IPlatformIngredientHelper ingredientHelper = Services.PLATFORM.getIngredientHelper();
        Ingredient colorIngredient = ingredientHelper.createShulkerDyeIngredient(color);
        NonNullList<Ingredient> inputs = NonNullList.of(Ingredient.EMPTY, baseShulkerIngredient, colorIngredient);
        Block coloredShulkerBox = SackBlock.getBlockByColor(color);
        ItemStack output = new ItemStack(coloredShulkerBox);
        ResourceLocation id = MatchaFlavoured.loc("jei.matchaflavoured.sack.color." + output.getDescriptionId());
        CraftingRecipe recipe = new ShapelessRecipe("jei.matchaflavoured.sack.color", CraftingBookCategory.MISC, output, inputs);
        return new RecipeHolder<>(id, recipe);
    }

    private SackColoringRecipeMaker() {
    }
}
