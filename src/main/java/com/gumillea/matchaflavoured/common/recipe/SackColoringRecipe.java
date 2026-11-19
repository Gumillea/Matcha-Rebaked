package com.gumillea.matchaflavoured.common.recipe;

import com.gumillea.matchaflavoured.common.block.SackBlock;
import com.gumillea.matchaflavoured.core.reg.MFRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;

public class SackColoringRecipe extends CustomRecipe {
    
        public SackColoringRecipe(CraftingBookCategory category) {
            super(category);
        }

        public boolean matches(CraftingInput p_345624_, Level p_44325_) {
            int i = 0;
            int j = 0;

            for (int k = 0; k < p_345624_.size(); k++) {
                ItemStack itemstack = p_345624_.getItem(k);
                if (!itemstack.isEmpty()) {
                    if (Block.byItem(itemstack.getItem()) instanceof SackBlock) {
                        i++;
                    } else {
                        if (!itemstack.is(Tags.Items.DYES)) {
                            return false;
                        }

                        j++;
                    }

                    if (j > 1 || i > 1) {
                        return false;
                    }
                }
            }

            return i == 1 && j == 1;
        }

        public ItemStack assemble(CraftingInput p_346433_, HolderLookup.Provider p_335717_) {
            ItemStack itemstack = ItemStack.EMPTY;
            DyeColor dyecolor = DyeColor.WHITE;

            for (int i = 0; i < p_346433_.size(); i++) {
                ItemStack itemstack1 = p_346433_.getItem(i);
                if (!itemstack1.isEmpty()) {
                    Item item = itemstack1.getItem();
                    if (Block.byItem(item) instanceof SackBlock) {
                        itemstack = itemstack1;
                    } else {
                        DyeColor tmp = DyeColor.getColor(itemstack1);
                        if (tmp != null) dyecolor = tmp;
                    }
                }
            }

            Block block = SackBlock.getBlockByColor(dyecolor);
            return itemstack.transmuteCopy(block, 1);
        }

        @Override
        public boolean canCraftInDimensions(int p_44314_, int p_44315_) {
            return p_44314_ * p_44315_ >= 2;
        }

        @Override
        public RecipeSerializer<?> getSerializer() {
            return MFRecipes.SACK_COLORING_SERIALIZER.get();
        }
    }
