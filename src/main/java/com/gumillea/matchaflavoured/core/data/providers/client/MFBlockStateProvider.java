package com.gumillea.matchaflavoured.core.data.providers.client;

import com.gumillea.inlandport.core.data.providers.client.IPBlockStateProvider;
import com.gumillea.inlandport.core.util.utils.IPUtil;
import com.gumillea.inlandport.core.util.utils.RegUtil;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.common.block.SackBlock;
import com.gumillea.matchaflavoured.core.reg.MFBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class MFBlockStateProvider extends IPBlockStateProvider {

    public MFBlockStateProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, MatchaFlavoured.MODID, helper);
    }

    public void overrideModels() {
        for (Block sack : SackBlock.LIST.get().stream().filter(block -> block != MFBlocks.SACK.get()).toList()) {
            sackBlock(sack);
        }
    }

    public void sackBlock(Block block) {
        String path = RegUtil.path(block);
        String color = path.replace("_sack", "");
        String texture = "block/sack/" + color + "/";
        ModelFile closed = models().withExistingParent(path + "_closed", MatchaFlavoured.loc("sack_closed"))
                .texture("particle", IPUtil.loc(modId, texture + "side_close"))
                .texture("side", IPUtil.loc(modId, texture + "side_close"))
                .texture("top", IPUtil.loc(modId, texture + "top_close"))
                .texture("bottom", IPUtil.loc(modId, texture + "bottom"));
        ModelFile open = models().withExistingParent(path + "_open", MatchaFlavoured.loc("sack_open"))
                .texture("particle", IPUtil.loc(modId, texture + "side_open"))
                .texture("side", IPUtil.loc(modId, texture + "side_open"))
                .texture("top", IPUtil.loc(modId, texture + "top_open"))
                .texture("bottom", IPUtil.loc(modId, texture + "bottom"));

        getVariantBuilder(block).forAllStates(state -> {
            boolean isOpen = state.getValue(SackBlock.OPEN);
            return ConfiguredModel.builder().modelFile(isOpen ? open : closed).build();
        });

        simpleBlockItem(block, closed);
        skip(block);
    }

}
