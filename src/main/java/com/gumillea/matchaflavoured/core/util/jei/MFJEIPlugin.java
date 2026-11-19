package com.gumillea.matchaflavoured.core.util.jei;

import com.gumillea.inlandport.core.util.utils.RegUtil;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.common.item.HellBoundBookItem;
import com.gumillea.matchaflavoured.common.item.SecretRecipeItem;
import com.gumillea.matchaflavoured.core.reg.MFItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.recipe.IRecipeManager;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;

import static com.gumillea.matchaflavoured.core.reg.MFItems.*;

@JeiPlugin
@ParametersAreNonnullByDefault
public class MFJEIPlugin  implements IModPlugin {
    public static final ResourceLocation ID = MatchaFlavoured.loc("jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return ID;
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(RecipeTypes.CRAFTING, SackColoringRecipeMaker.createRecipes());
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        ISubtypeInterpreter<ItemStack> hellBoundBook = new ISubtypeInterpreter<>() {
            @Override
            @NotNull
            public Object getSubtypeData(ItemStack stack, UidContext context) {
                String name = HellBoundBookItem.getGodName(stack);
                return (name != null ? name : "base") + "_" + stack.get(DataComponents.STORED_ENCHANTMENTS);
            }

            @Override
            @NotNull
            public String getLegacyStringSubtypeInfo(ItemStack stack, UidContext context) {
                String name = HellBoundBookItem.getGodName(stack);
                String enchants = String.valueOf(stack.get(DataComponents.STORED_ENCHANTMENTS));
                return (name != null ? name : "base") + "_" + enchants;
            }
        };

        registration.registerSubtypeInterpreter(MFItems.HELL_BOUND_BOOK.get(), hellBoundBook);
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime runtime) {
        IRecipeManager recipeManager = runtime.getRecipeManager();
        List<RecipeHolder<CraftingRecipe>> secretRecipes = recipeManager.createRecipeLookup(RecipeTypes.CRAFTING).get().filter(holder -> holder.value().getGroup().equals(SecretRecipeItem.GROUP)).toList();

        if (!secretRecipes.isEmpty()) {
            recipeManager.hideRecipes(RecipeTypes.CRAFTING, secretRecipes);
        }

        IIngredientManager ingredientManager = runtime.getIngredientManager();
        ingredientManager.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, List.of(
                RegUtil.stack(SWEET_BERRY_TOAST.get()),
                RegUtil.stack(CHORUS_MOCHI.get()),
                RegUtil.stack(WARPED_FUNGUS_STROGANOFF.get()),
                RegUtil.stack(GNOCCHI.get())
        ));
    }

}