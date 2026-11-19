package com.gumillea.matchaflavoured.core.reg;

import com.gumillea.inlandport.core.util.helpers.reg.RecipeHelper;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.common.recipe.SackColoringRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;

public class MFRecipes {
    public static final RecipeHelper HELPER = new RecipeHelper(MatchaFlavoured.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<SackColoringRecipe>> SACK_COLORING_SERIALIZER = HELPER.regSerializer("sack_coloring", () -> new SimpleCraftingRecipeSerializer<>(SackColoringRecipe::new));

}
