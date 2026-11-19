package com.gumillea.matchaflavoured.core.data.providers.client;

import com.gumillea.inlandport.core.data.providers.client.IPItemModelProvider;
import com.gumillea.inlandport.core.util.utils.RegUtil;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.core.reg.MFBlocks;
import com.gumillea.matchaflavoured.core.reg.MFItems;
import com.gumillea.matchaflavoured.core.reg.client.MFItemProperties;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.List;

import static com.gumillea.matchaflavoured.core.reg.MFBlocks.*;

public class MFItemModelProvider extends IPItemModelProvider {

    public MFItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, MatchaFlavoured.MODID, helper);
    }

    @Override
    public void overrideModels() {
        addItem(BEACON_KINDLING.get().asItem(), CLAY_FETISH_REJOICE.get().asItem(), CLAY_FETISH_LAMENT.get().asItem());
        addSecretItems();
        addHellBoundBook();
        addIcon();
    }

    public void addSecretItems() {
        for(Item item : MFItemProperties.SECRET_ITEMS) {
            ResourceLocation baseName = RegUtil.key(item);
            String path = baseName.getPath();

            ItemModelBuilder builder = withExistingParent(path, "item/generated").texture("layer0", modLoc("item/" + path));
            builder.override().predicate(MFItemProperties.SECRET, 1).model(getExistingFile(modLoc("item/secret_meal"))).end();
        }

    }

    public void addHellBoundBook() {
        String path = RegUtil.path(MFItems.HELL_BOUND_BOOK.get());
        String dPath = "item/" + path;

        ItemModelBuilder builder = getBuilder(path).parent(withExistingParent(path, "item/generated").texture("layer0", modLoc(dPath))).override().predicate(modLoc("blessing"), 0F).model(withExistingParent(dPath + "_default", "item/generated").texture("layer0", modLoc(dPath))).end();
        List<String> names = List.of("arachnae", "yamm", "god_king", "talos", "daedalus", "icarus", "yama", "demeter", "paris", "midas", "ares", "glaucus", "lu_ban", "apollo", "artemis", "eros", "cronus", "prometheus", "aeolus", "man");

        for (int i = 0; i < names.size(); i++) {
            String name = names.get(i);
            String modelName = dPath + "_" + name;

            ItemModelBuilder namedModel = withExistingParent(modelName, "item/generated").texture("layer0", modLoc("item/blessing_" + name));

            builder.override().predicate(modLoc("blessing"), i + 1).model(namedModel).end();
        }
    }

    public void addIcon() {
        String path = RegUtil.path(MFItems.ICON.get());
        String dPath = "item/icon/";

        ItemModelBuilder builder = getBuilder(path).parent(withExistingParent(path, "item/generated").texture("layer0", modLoc(dPath + "matcha"))).override().predicate(modLoc("style"), 0F).model(withExistingParent(dPath + "_default", "item/generated").texture("layer0", modLoc(dPath + "matcha"))).end();
        List<String> names = List.of("heart", "gay_fish", "pickle_everything", "secret_ingredient", "secret_meal" );

        for (int i = 0; i < names.size(); i++) {
            String name = names.get(i);
            String modelName = path + "_" + name;

            ItemModelBuilder namedModel = withExistingParent(modelName, "item/generated").texture("layer0", modLoc("item/icon/" + name));

            builder.override().predicate(modLoc("style"), i + 1).model(namedModel).end();
        }
    }
}
