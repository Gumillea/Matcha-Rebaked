package com.gumillea.matchaflavoured.core.data.providers.server;

import com.gumillea.inlandport.core.data.providers.server.IPBlockTagsProvider;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.common.block.CopperEyeBlock;
import com.gumillea.matchaflavoured.common.block.SackBlock;

import com.gumillea.matchaflavoured.core.reg.MFItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

import static com.gumillea.matchaflavoured.core.reg.MFBlocks.*;
import static com.gumillea.matchaflavoured.core.data.tags.MFBlockTags.*;

public class MFBlockTagsProvider extends IPBlockTagsProvider {

    public MFBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, @Nullable ExistingFileHelper helper) {
        super(output, provider, MatchaFlavoured.MODID, helper);
    }

    @Override
    public void addManualTags() {
        for (Block sack : SackBlock.LIST.get()) {
            addIfExist(SACKS, sack);
        }

        addIfExist(BlockTags.MINEABLE_WITH_HOE, SACKS);
        addIfExist(BlockTags.MINEABLE_WITH_AXE, SACKS);
        addIfExist(BlockTags.MINEABLE_WITH_PICKAXE, OBOL_BLOCK.get(), WARDING_STONE.get(), COPPER_EYE.get());

        addIfExist(MANIPULABLE_WITH_COPPER_EYE, Blocks.IRON_BARS, Blocks.WAXED_WEATHERED_COPPER_GRATE, Blocks.CHAIN, Blocks.LANTERN);

        addIfExist(MINEABLE_WITH_DOLABRA, BlockTags.MINEABLE_WITH_PICKAXE, BlockTags.MINEABLE_WITH_AXE);
        addIfExist(MINEABLE_WITH_MATTOCK, BlockTags.MINEABLE_WITH_SHOVEL, BlockTags.MINEABLE_WITH_HOE);

        tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).remove(Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE);
        tag(BlockTags.INCORRECT_FOR_IRON_TOOL).remove(SILVER_ORE.get(), DEEPSLATE_SILVER_ORE.get(), SULFUR_ORE.get());
    }
}
