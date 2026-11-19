package com.gumillea.matchaflavoured.core.data.providers.server;

import com.gumillea.inlandport.common.item.IPArmorItem;
import com.gumillea.inlandport.core.data.providers.server.IPAdvancementProvider;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.common.item.HellBoundBookItem;
import com.gumillea.matchaflavoured.core.reg.MFBlocks;
import com.gumillea.matchaflavoured.core.reg.MFItems;
import com.gumillea.matchaflavoured.core.reg.client.MFItemProperties;
import com.mojang.datafixers.util.Pair;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

import static com.gumillea.inlandport.core.util.utils.AdvancementUtil.*;
import static com.gumillea.matchaflavoured.common.item.HellBoundBookItem.Books.createHBBook;

public class MFAdvancementProvider extends IPAdvancementProvider {

    public MFAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, ExistingFileHelper existingFileHelper) {
        super(output, registries, MatchaFlavoured.MODID, existingFileHelper, MFAdvancementGenerator::new);
    }

    public static class MFAdvancementGenerator extends IPAdvancementGenerator {

        protected MFAdvancementGenerator(String modId) {
            super(modId);
        }

        @Override
        public void generate(HolderLookup.Provider provider, Consumer<AdvancementHolder> consumer, ExistingFileHelper existingFileHelper) {
            AdvancementHolder obtainKiln = hasItem(consumer, get("story/upgrade_tools"), Items.FURNACE, STORY, AdvancementType.TASK);
            AdvancementHolder obtainCopperIngot = hasItem(consumer, obtainKiln, Items.COPPER_INGOT, STORY, AdvancementType.TASK);
            AdvancementHolder obtainMattock = create(obtainCopperIngot, MFItems.COPPER_DOLABRA.get(), STORY, "obtain_mattock", AdvancementType.GOAL, true, true, false)
                    .addCriterion("copper_dolabra", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.COPPER_DOLABRA.get()))
                    .addCriterion("copper_mattock", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.COPPER_MATTOCK.get()))
                    .addCriterion("iron_dolabra", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.IRON_DOLABRA.get()))
                    .addCriterion("iron_mattock", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.IRON_MATTOCK.get()))
                    .addCriterion("diamond_dolabra", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.DIAMOND_DOLABRA.get()))
                    .addCriterion("diamond_mattock", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.DIAMOND_MATTOCK.get()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("story/obtain_mattock"));
            AdvancementHolder obtainSmoothStone = hasItem(consumer, obtainCopperIngot, Items.SMOOTH_STONE, STORY, AdvancementType.TASK);
            AdvancementHolder obtainBlastFurnace = hasItem(consumer, obtainSmoothStone, Items.BLAST_FURNACE, STORY, AdvancementType.TASK);
            AdvancementHolder obtainGoldIngot = hasItem(consumer, obtainBlastFurnace, Items.GOLD_INGOT, STORY, AdvancementType.TASK);
            AdvancementHolder obtainNetheriteAlloy = hasItem(consumer, obtainGoldIngot, Items.NETHERITE_INGOT, STORY, AdvancementType.TASK);
            AdvancementHolder obtainShakudoAlloy = hasItem(consumer, obtainGoldIngot, MFItems.SHAKUDO_ALLOY.get(), STORY, AdvancementType.TASK);
            AdvancementHolder obtainSilverIngot = hasItem(consumer, obtainBlastFurnace, MFItems.SILVER_INGOT.get(), STORY, AdvancementType.TASK);
            AdvancementHolder obtainElectrumAlloy = hasItem(consumer, obtainSilverIngot, MFItems.ELECTRUM_ALLOY.get(), STORY, AdvancementType.TASK);
            AdvancementHolder obtainHepatizonAlloy = hasItem(consumer, obtainSilverIngot, MFItems.HEPATIZON_ALLOY.get(), STORY, AdvancementType.TASK);
            AdvancementHolder obtainCarbonRichIron = hasItem(consumer, get("story/smelt_iron"), MFItems.CARBON_RICH_IRON.get(), STORY, AdvancementType.TASK);
            AdvancementHolder obtainSteelAlloy = hasItem(consumer, obtainCarbonRichIron, MFItems.STEEL_ALLOY.get(), STORY, AdvancementType.TASK);
            AdvancementHolder obtainAnvil = hasItem(consumer, obtainSteelAlloy, Items.ANVIL, STORY, AdvancementType.TASK);

            AdvancementHolder obtainSmithingTable = hasItem(consumer, obtainSteelAlloy, Items.SMITHING_TABLE, STORY, AdvancementType.TASK);
            AdvancementHolder obtainUpgradeTemplate = hasItem(consumer, obtainSmithingTable, MFItems.GENERIC_UPGRADE_SMITHING_TEMPLATE.get(), STORY, AdvancementType.TASK);
            AdvancementHolder upgradeMattock = create(obtainUpgradeTemplate, MFItems.STEEL_DOLABRA.get(), STORY, "upgrade_mattock", AdvancementType.GOAL, true, true, false)
                    .addCriterion("steel_dolabra", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEEL_DOLABRA.get()))
                    .addCriterion("steel_mattock", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEEL_MATTOCK.get()))
                    .addCriterion("hepatizon_dolabra", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HEPATIZON_DOLABRA.get()))
                    .addCriterion("hepatizon_mattock", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HEPATIZON_MATTOCK.get()))
                    .addCriterion("shakudo_dolabra", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SHAKUDO_DOLABRA.get()))
                    .addCriterion("shakudo_mattock", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SHAKUDO_MATTOCK.get()))
                    .addCriterion("electrum_dolabra", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ELECTRUM_DOLABRA.get()))
                    .addCriterion("electrum_mattock", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ELECTRUM_MATTOCK.get()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("story/upgrade_mattock"));

            AdvancementHolder obtainSteelTool = create(obtainSmithingTable, MFItems.STEEL_PICKAXE.get(), STORY, "obtain_steel_tool", AdvancementType.TASK, true, true, false)
                    .addCriterion("steel_sword", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEEL_SWORD.get()))
                    .addCriterion("steel_pickaxe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEEL_PICKAXE.get()))
                    .addCriterion("steel_axe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEEL_AXE.get()))
                    .addCriterion("steel_shovel", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEEL_SHOVEL.get()))
                    .addCriterion("steel_hoe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEEL_HOE.get()))
                    .addCriterion("steel_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.STEEL_ARMORS.get()).getHelmet()))
                    .addCriterion("steel_chestplate", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.STEEL_ARMORS.get()).getChestplate()))
                    .addCriterion("steel_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.STEEL_ARMORS.get()).getLeggings()))
                    .addCriterion("steel_boots", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.STEEL_ARMORS.get()).getBoots()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("story/obtain_steel_tool"));

            AdvancementHolder obtainHepatizonTool = create(obtainSmithingTable, MFItems.HEPATIZON_PICKAXE.get(), STORY, "obtain_hepatizon_tool", AdvancementType.TASK, true, true, false)
                    .addCriterion("hepatizon_sword", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HEPATIZON_SWORD.get()))
                    .addCriterion("hepatizon_pickaxe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HEPATIZON_PICKAXE.get()))
                    .addCriterion("hepatizon_axe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HEPATIZON_AXE.get()))
                    .addCriterion("hepatizon_shovel", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HEPATIZON_SHOVEL.get()))
                    .addCriterion("hepatizon_hoe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HEPATIZON_HOE.get()))
                    .addCriterion("hepatizon_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.HEPATIZON_ARMORS.get()).getHelmet()))
                    .addCriterion("hepatizon_chestplate", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.HEPATIZON_ARMORS.get()).getChestplate()))
                    .addCriterion("hepatizon_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.HEPATIZON_ARMORS.get()).getLeggings()))
                    .addCriterion("hepatizon_boots", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.HEPATIZON_ARMORS.get()).getBoots()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("story/obtain_hepatizon_tool"));

            AdvancementHolder obtainShakudoTool = create(obtainSmithingTable, MFItems.SHAKUDO_PICKAXE.get(), STORY, "obtain_shakudo_tool", AdvancementType.TASK, true, true, false)
                    .addCriterion("shakudo_sword", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SHAKUDO_SWORD.get()))
                    .addCriterion("shakudo_pickaxe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SHAKUDO_PICKAXE.get()))
                    .addCriterion("shakudo_axe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SHAKUDO_AXE.get()))
                    .addCriterion("shakudo_shovel", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SHAKUDO_SHOVEL.get()))
                    .addCriterion("shakudo_hoe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SHAKUDO_HOE.get()))
                    .addCriterion("shakudo_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.SHAKUDO_ARMORS.get()).getHelmet()))
                    .addCriterion("shakudo_chestplate", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.SHAKUDO_ARMORS.get()).getChestplate()))
                    .addCriterion("shakudo_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.SHAKUDO_ARMORS.get()).getLeggings()))
                    .addCriterion("shakudo_boots", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.SHAKUDO_ARMORS.get()).getBoots()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("story/obtain_shakudo_tool"));

            AdvancementHolder obtainElectrumTool = create(obtainSmithingTable, MFItems.ELECTRUM_PICKAXE.get(), STORY, "obtain_electrum_tool", AdvancementType.CHALLENGE, true, true, false)
                    .addCriterion("electrum_sword", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ELECTRUM_SWORD.get()))
                    .addCriterion("electrum_pickaxe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ELECTRUM_PICKAXE.get()))
                    .addCriterion("electrum_axe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ELECTRUM_AXE.get()))
                    .addCriterion("electrum_shovel", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ELECTRUM_SHOVEL.get()))
                    .addCriterion("electrum_hoe", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ELECTRUM_HOE.get()))
                    .addCriterion("electrum_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.ELECTRUM_ARMORS.get()).getHelmet()))
                    .addCriterion("electrum_chestplate", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.ELECTRUM_ARMORS.get()).getChestplate()))
                    .addCriterion("electrum_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.ELECTRUM_ARMORS.get()).getLeggings()))
                    .addCriterion("electrum_boots", InventoryChangeTrigger.TriggerInstance.hasItems(((IPArmorItem) MFItems.ELECTRUM_ARMORS.get()).getBoots()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("story/obtain_electrum_tool"));

            AdvancementHolder obtainNetheriteTool = create(obtainSmithingTable, Items.NETHERITE_PICKAXE, STORY, "obtain_netherite_tool", AdvancementType.CHALLENGE, true, true, false)
                    .addCriterion("netherite_sword", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_SWORD))
                    .addCriterion("netherite_pickaxe", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_PICKAXE))
                    .addCriterion("netherite_axe", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_AXE))
                    .addCriterion("netherite_shovel", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_SHOVEL))
                    .addCriterion("netherite_hoe", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_HOE))
                    .addCriterion("netherite_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_HELMET))
                    .addCriterion("netherite_chestplate", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_CHESTPLATE))
                    .addCriterion("netherite_leggings", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_LEGGINGS))
                    .addCriterion("netherite_boots", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHERITE_BOOTS))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("story/obtain_netherite_tool"));

            AdvancementHolder obtainMFFood = create(get("husbandry/root"), MFItems.GRILLED_MELON.get(), HUSBANDRY, "obtain_mf_food", AdvancementType.TASK, true, true, false)
                    .addCriterion("baked_apple", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BAKED_APPLE.get()))
                    .addCriterion("grilled_melon", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GRILLED_MELON.get()))
                    .addCriterion("baked_pumpkin", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BAKED_PUMPKIN.get()))
                    .addCriterion("sweet_berry_mash", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SWEET_BERRY_MASH.get()))
                    .addCriterion("glow_berry_mash", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GLOW_BERRY_MASH.get()))
                    .addCriterion("steamed_carrots", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEAMED_CARROTS.get()))
                    .addCriterion("grilled_tomatoes", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GRILLED_TOMATOES.get()))
                    .addCriterion("braised_brown_mushroom", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BRAISED_BROWN_MUSHROOM.get()))
                    .addCriterion("braised_red_mushroom", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BRAISED_RED_MUSHROOM.get()))
                    .addCriterion("chocolate", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CHOCOLATE.get()))
                    .addCriterion("dired_kelp", InventoryChangeTrigger.TriggerInstance.hasItems(Items.DRIED_KELP))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("husbandry/obtain_mf_food"));
            AdvancementHolder obtainSecretMFFood = create(obtainMFFood, MFItemProperties.icon("secret_ingredient"), HUSBANDRY, "obtain_mf_secret_food", AdvancementType.TASK, true, true, false)
                    .addCriterion("baked_golden_apple", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BAKED_GOLDEN_APPLE.get()))
                    .addCriterion("steamed_golden_carrots", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STEAMED_GOLDEN_CARROTS.get()))
                    .addCriterion("braised_crimson_fungus", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BRAISED_CRIMSON_FUNGUS.get()))
                    .addCriterion("braised_warped_fungus", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BRAISED_WARPED_FUNGUS.get()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("husbandry/obtain_mf_secret_food"));
            AdvancementHolder obtainSecretDish = create(obtainSecretMFFood, MFItemProperties.icon("secret_meal"), HUSBANDRY, "obtain_secret_dish", AdvancementType.GOAL, true, true, false)
                    .addCriterion("chorus_mochi", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CHORUS_MOCHI.get()))
                    .addCriterion("sweet_berry_toast", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SWEET_BERRY_TOAST.get()))
                    .addCriterion("warped_fungus_stroganoff", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.WARPED_FUNGUS_STROGANOFF.get()))
                    .addCriterion("gnocchi", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GNOCCHI.get()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("husbandry/obtain_secret_dish"));

            AdvancementHolder obtainOven = hasItem(consumer, obtainMFFood, Items.SMOKER, HUSBANDRY, AdvancementType.TASK);
            AdvancementHolder obtainJam = create(obtainOven, MFItems.SWEET_BERRY_JAM.get(), HUSBANDRY, "obtain_jam", AdvancementType.TASK, true, true, false)
                    .addCriterion("glow_berry_jam", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GLOW_BERRY_JAM.get()))
                    .addCriterion("sweet_berry_jam", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SWEET_BERRY_JAM.get()))
                    .addCriterion("pumpkin_jam", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PUMPKIN_JAM.get()))
                    .addCriterion("rind_jam", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.RIND_JAM.get()))
                    .addCriterion("canned_apples", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CANNED_APPLES.get()))
                    .addCriterion("canned_golden_apples", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CANNED_GOLDEN_APPLES.get()))
                    .addCriterion("pickled_carrots", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_CARROTS.get()))
                    .addCriterion("pickled_golden_carrots", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_GOLDEN_CARROTS.get()))
                    .addCriterion("pickled_potatoes", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_POTATOES.get()))
                    .addCriterion("pickled_tomatoes", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_TOMATOES.get()))
                    .addCriterion("pickled_brown_mushrooms", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_BROWN_MUSHROOMS.get()))
                    .addCriterion("pickled_red_mushrooms", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_RED_MUSHROOMS.get()))
                    .addCriterion("pickled_crimson_fungus", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_CRIMSON_FUNGUS.get()))
                    .addCriterion("pickled_warped_fungus", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_WARPED_FUNGUS.get()))
                    .addCriterion("mead", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.MEAD.get()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("husbandry/obtain_jam"));
            AdvancementHolder obtainAllJam = create(obtainJam, MFItemProperties.icon("pickle_everything"), HUSBANDRY, "obtain_all_jam", AdvancementType.CHALLENGE, true, true, false)
                    .addCriterion("glow_berry_jam", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GLOW_BERRY_JAM.get()))
                    .addCriterion("sweet_berry_jam", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SWEET_BERRY_JAM.get()))
                    .addCriterion("pumpkin_jam", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PUMPKIN_JAM.get()))
                    .addCriterion("rind_jam", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.RIND_JAM.get()))
                    .addCriterion("canned_apples", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CANNED_APPLES.get()))
                    .addCriterion("canned_golden_apples", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CANNED_GOLDEN_APPLES.get()))
                    .addCriterion("pickled_carrots", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_CARROTS.get()))
                    .addCriterion("pickled_golden_carrots", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_GOLDEN_CARROTS.get()))
                    .addCriterion("pickled_potatoes", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_POTATOES.get()))
                    .addCriterion("pickled_tomatoes", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_TOMATOES.get()))
                    .addCriterion("pickled_brown_mushrooms", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_BROWN_MUSHROOMS.get()))
                    .addCriterion("pickled_red_mushrooms", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_RED_MUSHROOMS.get()))
                    .addCriterion("pickled_crimson_fungus", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_CRIMSON_FUNGUS.get()))
                    .addCriterion("pickled_warped_fungus", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PICKLED_WARPED_FUNGUS.get()))
                    .addCriterion("mead", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.MEAD.get()))
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .save(consumer, path("husbandry/obtain_all_jam"));

            AdvancementHolder obtainBowl = hasItem(consumer, obtainOven, Items.BOWL, HUSBANDRY, AdvancementType.TASK);
            AdvancementHolder obtainCurry = hasItem(consumer, obtainBowl, MFItems.CURRY.get(), HUSBANDRY, AdvancementType.TASK);
            AdvancementHolder obtainPaneerMakhani = hasItem(consumer, obtainBowl, MFItems.PANEER_MAKHANI.get(), HUSBANDRY, AdvancementType.TASK);
            AdvancementHolder obtainPumpkinCurry = hasItem(consumer, obtainBowl, MFItems.PUMPKIN_CURRY.get(), HUSBANDRY, AdvancementType.TASK);
            AdvancementHolder obtainGreenCurry = hasItem(consumer, obtainBowl, MFItems.GREEN_CURRY.get(), HUSBANDRY, AdvancementType.TASK);
            AdvancementHolder obtainRamen = hasItem(consumer, obtainBowl, MFItems.RAMEN.get(), HUSBANDRY, AdvancementType.TASK);

            AdvancementHolder obtainAllFish = create(get("husbandry/fishy_business"), MFItemProperties.icon("gay_fish"), HUSBANDRY, "obtain_all_fish", AdvancementType.CHALLENGE, true, true, false)
                    .addCriterion("salmon", InventoryChangeTrigger.TriggerInstance.hasItems(Items.SALMON))
                    .addCriterion("cod", InventoryChangeTrigger.TriggerInstance.hasItems(Items.COD))
                    .addCriterion("tropical_fish", InventoryChangeTrigger.TriggerInstance.hasItems(Items.TROPICAL_FISH))
                    .addCriterion("pufferfish", InventoryChangeTrigger.TriggerInstance.hasItems(Items.PUFFERFISH))
                    .addCriterion("humpback_whitefish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HUMPBACK_WHITEFISH.get()))
                    .addCriterion("alaska_blackfish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ALASKA_BLACKFISH.get()))
                    .addCriterion("spoonhead_sculpin", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SPOONHEAD_SCULPIN.get()))
                    .addCriterion("northern_pike", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.NORTHERN_PIKE.get()))
                    .addCriterion("siberian_sturgeon", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SIBERIAN_STURGEON.get()))
                    .addCriterion("striped_perch", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STRIPED_PERCH.get()))
                    .addCriterion("crappie", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CRAPPIE.get()))
                    .addCriterion("walleye", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.WALLEYE.get()))
                    .addCriterion("gar", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GAR.get()))
                    .addCriterion("muskellunge", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.MUSKELLUNGE.get()))
                    .addCriterion("bluegill", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BLUEGILL.get()))
                    .addCriterion("carp", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CARP.get()))
                    .addCriterion("catfish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.CATFISH.get()))
                    .addCriterion("bass", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BASS.get()))
                    .addCriterion("mediterranean_killifish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.MEDITERRANEAN_KILLIFISH.get()))
                    .addCriterion("freshwater_pufferfish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.FRESHWATER_PUFFERFISH.get()))
                    .addCriterion("lamprey", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.LAMPREY.get()))
                    .addCriterion("tunisian_barb", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.TUNISIAN_BARB.get()))
                    .addCriterion("european_eel", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.EUROPEAN_EEL.get()))
                    .addCriterion("guppy", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GUPPY.get()))
                    .addCriterion("bujurqui", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BUJURQUI.get()))
                    .addCriterion("piranha", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PIRANHA.get()))
                    .addCriterion("armoured_catfish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ARMOURED_CATFISH.get()))
                    .addCriterion("arapaima", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ARAPAIMA.get()))
                    .addCriterion("herring", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.HERRING.get()))
                    .addCriterion("wolffish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.WOLFFISH.get()))
                    .addCriterion("skate", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SKATE.get()))
                    .addCriterion("black_seabass", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BLACK_SEABASS.get()))
                    .addCriterion("monkfish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.MONKFISH.get()))
                    .addCriterion("opah", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.OPAH.get()))
                    .addCriterion("anchovy", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ANCHOVY.get()))
                    .addCriterion("shad", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.SHAD.get()))
                    .addCriterion("flying_fish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.FLYING_FISH.get()))
                    .addCriterion("sturgeon", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.STURGEON.get()))
                    .addCriterion("blue_marlin", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.BLUE_MARLIN.get()))
                    .addCriterion("rainbow_wrasse", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.RAINBOW_WRASSE.get()))
                    .addCriterion("gurnard", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.GURNARD.get()))
                    .addCriterion("flounder", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.FLOUNDER.get()))
                    .addCriterion("mahi_mahi", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.MAHI_MAHI.get()))
                    .addCriterion("painted_moray", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.PAINTED_MORAY.get()))
                    .addCriterion("oarfish", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.OARFISH.get()))
                    .addCriterion("echo_eel", InventoryChangeTrigger.TriggerInstance.hasItems(MFItems.ECHO_EEL.get()))
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .save(consumer, path("husbandry/obtain_all_fish"));

            AdvancementHolder obtainBrush = hasItem(consumer, get("adventure/root"), Items.BRUSH, ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainFetish = create(obtainBrush, MFBlocks.CLAY_FETISH_REJOICE.get(), ADVENTURE, "obtain_fetish", AdvancementType.GOAL, true, true, false)
                    .addCriterion("fetish_lament", InventoryChangeTrigger.TriggerInstance.hasItems(MFBlocks.CLAY_FETISH_LAMENT.get()))
                    .addCriterion("fetish_rejoice", InventoryChangeTrigger.TriggerInstance.hasItems(MFBlocks.CLAY_FETISH_REJOICE.get()))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("adventure/obtain_fetish"));

            AdvancementHolder obtainObol = hasItem(consumer, get("adventure/root"), MFItems.OBOL.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder placeBeaconKindling = placedBlock(consumer, obtainObol, MFBlocks.BEACON_KINDLING.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainApplication = hasItem(consumer, placeBeaconKindling, MFItems.APPLICATION.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder killVillager = killedEntity(consumer, get("adventure/trade"), MFItems.WOODEN_CROSS.get(), EntityType.VILLAGER, ADVENTURE, AdvancementType.TASK);

            AdvancementHolder obtainEstusDust = hasItem(consumer, get("adventure/root"), MFItems.ESTUS_DUST.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainDivineFragment = hasItem(consumer, obtainEstusDust, MFItems.DIVINE_FRAGMENT.get(), ADVENTURE, AdvancementType.GOAL);
            AdvancementHolder obtainCrystalHeart = hasItem(consumer, obtainDivineFragment, MFItems.CRYSTAL_HEART.get(), ADVENTURE, AdvancementType.CHALLENGE);

            AdvancementHolder obtainOpal = hasItem(consumer, obtainEstusDust, MFItems.OPAL.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainRuby = hasItem(consumer, obtainOpal, MFItems.RUBY.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainAmber = hasItem(consumer, obtainRuby, MFItems.AMBER.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainTopaz = hasItem(consumer, obtainAmber, MFItems.TOPAZ.get(), ADVENTURE, AdvancementType.TASK);

            AdvancementHolder obtainNazar = hasItem(consumer, obtainEstusDust, MFItems.NAZAR.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainWardingSword = hasItem(consumer, obtainNazar, MFItems.WARDING_SWORD.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainSilverSword = hasItem(consumer, obtainWardingSword, MFItems.SILVER_SWORD.get(), ADVENTURE, AdvancementType.TASK);
            AdvancementHolder obtainWardingShield = hasItem(consumer, obtainNazar, MFItems.WARDING_SHIELD.get(), ADVENTURE, AdvancementType.TASK);

            AdvancementHolder obtainBenzene = hasItem(consumer, get("nether/root"), MFItems.BENZENE.get(), NETHER, AdvancementType.TASK);
            AdvancementHolder obtainStabilizedEstus = hasItem(consumer, obtainBenzene, MFItems.STABILIZED_ESTUS.get(), NETHER, AdvancementType.TASK);
            AdvancementHolder obtainWardingStone = hasItem(consumer, obtainStabilizedEstus, MFBlocks.WARDING_STONE.get(), NETHER, AdvancementType.GOAL);
            AdvancementHolder obtainHellBoundBook = hasItem(consumer, obtainStabilizedEstus, MFItems.HELL_BOUND_BOOK.get(), NETHER, AdvancementType.TASK);
            AdvancementHolder craftBlessing = create(obtainHellBoundBook, HellBoundBookItem.Books.PROMETHEUS(provider), NETHER, "craft_blessing", AdvancementType.GOAL, true, true, false)
                    .addCriterion("aqua_affinity", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_aqua_affinity")))
                    .addCriterion("bane_of_arthropods", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_bane_of_arthropods")))
                    .addCriterion("breach", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_breach")))
                    .addCriterion("channeling", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_channeling")))
                    .addCriterion("density", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_density")))
                    .addCriterion("efficiency", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_efficiency")))
                    .addCriterion("feather_falling", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_feather_falling")))
                    .addCriterion("fire_aspect", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_fire_aspect")))
                    .addCriterion("fortune", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_fortune")))
                    .addCriterion("frost_walker", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_frost_walker")))
                    .addCriterion("impaling", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_impaling")))
                    .addCriterion("infinity", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_infinity")))
                    .addCriterion("loyalty", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_loyalty")))
                    .addCriterion("mending", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_mending")))
                    .addCriterion("multishot", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_multishot")))
                    .addCriterion("silk_touch", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_silk_touch")))
                    .addCriterion("smite", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_smite")))
                    .addCriterion("soul_speed", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_soul_speed")))
                    .addCriterion("unbreaking", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_unbreaking")))
                    .addCriterion("wind_burst", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_wind_burst")))
                    .requirements(AdvancementRequirements.Strategy.OR)
                    .save(consumer, path("nether/craft_blessing"));
            AdvancementHolder craftAllBlessing = create(craftBlessing, HellBoundBookItem.Books.GOD_KING(provider), NETHER, "craft_all_blessing", AdvancementType.CHALLENGE, true, true, false)
                    .addCriterion("aqua_affinity", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_aqua_affinity")))
                    .addCriterion("bane_of_arthropods", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_bane_of_arthropods")))
                    .addCriterion("breach", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_breach")))
                    .addCriterion("channeling", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_channeling")))
                    .addCriterion("density", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_density")))
                    .addCriterion("efficiency", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_efficiency")))
                    .addCriterion("feather_falling", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_feather_falling")))
                    .addCriterion("fire_aspect", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_fire_aspect")))
                    .addCriterion("fortune", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_fortune")))
                    .addCriterion("frost_walker", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_frost_walker")))
                    .addCriterion("impaling", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_impaling")))
                    .addCriterion("infinity", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_infinity")))
                    .addCriterion("loyalty", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_loyalty")))
                    .addCriterion("mending", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_mending")))
                    .addCriterion("multishot", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_multishot")))
                    .addCriterion("silk_touch", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_silk_touch")))
                    .addCriterion("smite", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_smite")))
                    .addCriterion("soul_speed", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_soul_speed")))
                    .addCriterion("unbreaking", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_unbreaking")))
                    .addCriterion("wind_burst", RecipeCraftedTrigger.TriggerInstance.craftedItem(MatchaFlavoured.loc("shaped/hell_bound_book_wind_burst")))
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .save(consumer, path("nether/craft_all_blessing"));
        }
    }
}