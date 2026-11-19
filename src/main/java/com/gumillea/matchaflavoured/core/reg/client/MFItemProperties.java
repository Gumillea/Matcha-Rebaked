package com.gumillea.matchaflavoured.core.reg.client;

import com.gumillea.inlandport.core.util.utils.IPUtil;

import com.gumillea.inlandport.core.util.utils.RegUtil;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.common.item.HellBoundBookItem;
import com.gumillea.matchaflavoured.common.item.SecretRecipeItem;
import com.gumillea.matchaflavoured.core.reg.MFItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.fml.loading.FMLEnvironment;

import java.util.List;

import static com.gumillea.matchaflavoured.core.reg.MFItems.*;

public class MFItemProperties {

    public final static ResourceLocation SECRET = MatchaFlavoured.loc("secret");

    public static List<Item> SECRET_ITEMS = List.of(
            CHORUS_MOCHI.get(),
            WARPED_FUNGUS_STROGANOFF.get(),
            SWEET_BERRY_TOAST.get(),
            GNOCCHI.get()
    );

    public static void registerItemProperties() {
        if (!FMLEnvironment.dist.isClient()) return;
        ItemProperties.register(WARDING_SHIELD.get(), IPUtil.mcLoc("blocking"), (stack, level, entity, s) -> (entity != null && entity.isUsingItem() && entity.getUseItem() == stack) ? 1.0F : 0.0F);

        ItemProperties.register(HELL_BOUND_BOOK.get(), MatchaFlavoured.loc("blessing"), (stack, level, entity, s) -> switch (HellBoundBookItem.getGodName(stack)) {
            case "arachnae" -> 1.0F;
            case "yamm" -> 2.0F;
            case "god_king"-> 3.0F;
            case "talos" -> 4.0F;
            case "daedalus"-> 5.0F;
            case "icarus" -> 6.0F;
            case "yama" -> 7.0F;
            case "demeter" -> 8.0F;
            case "paris" -> 9.0F;
            case "midas" -> 10.0F;
            case "ares" -> 11.0F;
            case "glaucus"-> 12.0F;
            case "lu_ban" -> 13.0F;
            case "apollo" -> 14.0F;
            case "artemis" -> 15.0F;
            case "eros" -> 16.0F;
            case "cronus" -> 17.0F;
            case "prometheus" -> 18.0F;
            case "aeolus" -> 19.0F;
            case "man" -> 20.0F;
            case null, default -> 0F;
        });

        ItemProperties.register(ICON.get(), MatchaFlavoured.loc("style"), (stack, level, entity, s) -> switch (HellBoundBookItem.getGodName(stack)) {
            case "heart" -> 1.0F;
            case "gay_fish" -> 2.0F;
            case "pickle_everything" -> 3.0F;
            case "secret_ingredient"-> 4.0F;
            case "secret_meal" -> 5.0F;
            case null, default -> 0F;
        });


        for (Item item : SECRET_ITEMS) {
            ItemProperties.register(item, SECRET, (stack, level, entity, s) -> (entity != null && !SecretRecipeItem.hasTag(entity, stack.getItem())) ? 1.0F : 0.0F);
        }

    }


    public static ItemStack icon(String name) {
        ItemStack stack = RegUtil.stack(MFItems.ICON.get());
        if (name != null) {
            CompoundTag tag = new CompoundTag();
            tag.putString(MatchaFlavoured.MODID, name);
            stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        }

        return stack;
    }
}
