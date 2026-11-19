package com.gumillea.matchaflavoured.core.util;

import com.gumillea.matchaflavoured.common.item.SecretRecipeItem;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class MFClientHelper {
    public static boolean hasUnlockedRecipe(ItemStack stack) {
        Player player = Minecraft.getInstance().player;
        return player != null && SecretRecipeItem.hasTag(player, stack.getItem());
    }
}
