package com.gumillea.matchaflavoured.core.data.providers.client;

import com.gumillea.inlandport.core.data.providers.client.IPLanguageProvider;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.common.block.entity.SackBlockEntity;
import com.gumillea.matchaflavoured.common.item.HellBoundBookItem;
import com.gumillea.matchaflavoured.common.item.SecretRecipeItem;

import com.gumillea.matchaflavoured.core.reg.MFBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;

import static com.gumillea.inlandport.core.util.utils.AdvancementUtil.*;
import static com.gumillea.matchaflavoured.core.reg.MFBlocks.*;
import static com.gumillea.matchaflavoured.core.reg.MFItems.*;

public class MFLanguageProvider extends IPLanguageProvider {

    public MFLanguageProvider(PackOutput output) {
        super(output, MatchaFlavoured.MODID);
    }

    @Override
    public void addManualTranslations() {
        skipItem(ICON.get(), GNOCCHI_RECIPE.get(), SWEET_BERRY_TOAST_RECIPE.get(), WARPED_FUNGUS_STROGANOFF_RECIPE.get(), CHORUS_MOCHI_RECIPE.get(), CLAY_FETISH_LAMENT.get().asItem(), CLAY_FETISH_REJOICE.get().asItem());

        add(BUNUELO.get(), "Buñuelo");
        add(OBOL_BLOCK.get(), "Block of Obol");
        add(HELL_BOUND_BOOK.get(), "Hell-Bound Book");

        addJukeboxSong(MUSIC_DISC_GOLDEN, "Ciren - Golden");
        addJukeboxSong(MUSIC_DISC_CRETE, "DeBlezyBestie - Crete");
        addJukeboxSong(MUSIC_DISC_MALACHITE, "DeBlezyBestie - Malachite");
        addJukeboxSong(MUSIC_DISC_ELEGY_OF_THE_ABBEY, "DeBlezyBestie - Elegy of The Abby");
        addJukeboxSong(MUSIC_DISC_LABYRINTHINE, "Lana Raine - Labyrinthine");

        addSmithingTemplate(GENERIC_UPGRADE_SMITHING_TEMPLATE.get(), "Generic Upgrade", "Base-metal Equipment", "Any Alloy", "Add armor weapon or tool", "Add Alloy");

        add(HellBoundBookItem.BLESSING, "Blessing");
        addBlessing("demeter", "Prayer of Demeter");
        addBlessing("midas", "Prayer of Midas");
        addBlessing("yama", "Prayer of Yama");
        addBlessing("icarus", "Elegy of Icarus");
        addBlessing("daedalus", "Prayer of Daedalus");
        addBlessing("yamm", "Prayer of Yamm");
        addBlessing("talos", "Prayer of Talos");
        addBlessing("god_king", "Prayer of The Light");
        addBlessing("arachnae", "Elegy of Arachnae");
        addBlessing("hyacinthus", "Elegy of Hyacinthus");
        addBlessing("aeolus", "Prayer of Aeolus");
        addBlessing("man", "Prayer of Man");
        addBlessing("prometheus", "Prayer of Prometheus");
        addBlessing("clement", "Prayer of St. Clement");
        addBlessing("cronus", "Prayer of Cronus");
        addBlessing("eros", "Prayer of Eros");
        addBlessing("will", "Prayer of Will");
        addBlessing("artemis", "Prayer of Artemis");
        addBlessing("apollo", "Prayer of Apollo");
        addBlessing("lu_ban", "Prayer of Lu Ban");
        addBlessing("glaucus", "Prayer of Glaucus");
        addBlessing("ares", "Prayer of Ares");
        addBlessing("paris", "Prayer of Paris");

        add("item.matchaflavoured.cooking_recipe", "Cooking Recipe");
        add("item.matchaflavoured.secret_food", "Secret Food");
        add("block.matchaflavoured.clay_fetish", "Clay Fetish");
        add("block.matchaflavoured.clay_fetish.lament", "Lament");
        add("block.matchaflavoured.clay_fetish.rejoice", "Rejoice");
        add(SackBlockEntity.KEY, "Sack");
        add(SecretRecipeItem.KEY, "Recipe Unlocked: ");

        addAdvancement("light_campfire", STORY, "Prometheus be Damned", "Light Kindling using Tinder or a Flint Firestarter");
        addAdvancement("obtain_dry_grass", STORY, "Harvester", "Use a Hoe to harvest Grass and dry it on a Campfire");
        addHasItemAdvancement(Items.FURNACE, STORY, "Ancient Technology", "Construct a Kiln made from Packed Mud and Mudbricks");
        addHasItemAdvancement(Items.COPPER_INGOT, STORY, "Brazier", "Use a Mud Kiln to Smelt Copper");
        addHasItemAdvancement(Items.IRON_INGOT, STORY, "The Stalwart Metal", "Iron has no Intrinsic Properties and can only Host Steel");
        addHasItemAdvancement(Items.DIAMOND, STORY, "The Resilient Mineral", "Diamonds have no Intrinsics but are capable of Hosting Electrum and Adamant");
        addAdvancement("obtain_mattock", STORY, "Two in One", "Mattocks and Dolabras work as two tools in one but mine slower than their base tools");
        addHasItemAdvancement(Items.SMOOTH_STONE, STORY, "Mason", "Kilns excel at processing Earthen Materials");
        addHasItemAdvancement(Items.BLAST_FURNACE, STORY, "Burgeoning Metallurge", "Blast Furnaces burn hotter than Kilns, able to melt more durable Metals");
        addHasItemAdvancement(Items.GOLD_INGOT, STORY, "The Generous Metal", "Gold has Fortune and Looting Intrinsics");
        addHasItemAdvancement(Items.NETHERITE_INGOT, STORY, "A Divine Alloy", "Adamant grants the wielder a Divine Constitution");
        addHasItemAdvancement(SHAKUDO_ALLOY.get(), STORY, "A Gentle Alloy", "Shakudo grants Copper Equipment Silk Touch and Cleansing Properties");
        addHasItemAdvancement(SILVER_INGOT.get(), STORY, "The Warding Metal", "Silver, a once-common Apotropaic Metal is found most commonly in Mountains. Most deposits are now harboured in Abbeys");
        addHasItemAdvancement(ELECTRUM_ALLOY.get(), STORY, "A Zealous Alloy", "Electrum enhances the Fortune and Looting Properties of Gold but only Diamond can host the Alloy");
        addHasItemAdvancement(HEPATIZON_ALLOY.get(), STORY, "A Keen Alloy", "Hepatizon grants Copper Equipment unrivaled Speed");
        addHasItemAdvancement(CARBON_RICH_IRON.get(), STORY, "A Brittle Alloy?", "Craft Carbon-Rich Iron with Iron and a Coal Block");
        addHasItemAdvancement(STEEL_ALLOY.get(), STORY, "A Tough Alloy", "Made by blasting Carbon-Rich Iron, Steel grants Iron Equipment Knockback and greatly increased Durability");
        addHasItemAdvancement(Items.ANVIL, STORY, "Repair & Reuse", "Anvils made from Steel can repair Any Equipment with its corresponding Base-Metal Ingot forever");
        addHasItemAdvancement(Items.SMITHING_TABLE, STORY, "Master Metallurge", "Smithing Tables allow you to modify Base-Metal tools using Alloys");
        addHasItemAdvancement(GENERIC_UPGRADE_SMITHING_TEMPLATE.get(), STORY, "Upgrades", "Smithing Upgrades are used to Modify and Upgrade Mattocks and Dolabras");
        addAdvancement("upgrade_mattock", STORY, "Three in One?", "Upgrade a Mattock or Dolabra");
        addAdvancement("obtain_steel_tool", STORY, "Sturdy Steel", "Smith a piece of Steel Equipment from Iron with Steel Alloy");
        addAdvancement("obtain_hepatizon_tool", STORY, "Brilliant Bronze", "Smith a piece of Hepatizon Equipment from Copper with Hepatizon Alloy");
        addAdvancement("obtain_shakudo_tool", STORY, "Palatinate Perfection", "Smith a piece of Shakudo Equipment from Copper with Shakudo Alloy");
        addAdvancement("obtain_electrum_tool", STORY, "Evangelic Electrum", "Smith a piece of Electrum Equipment from Diamond with Electrum Alloy");
        addAdvancement("obtain_netherite_tool", STORY, "Apocryphal Adamant", "Smith a piece of Adamant Equipment from Diamond with Adamant Alloy");

        addAdvancement("obtain_mf_food", HUSBANDRY, "Powerful Flavors", "Reveal the hidden aspect of a Food by cooking it on a Campfire or an Oven");
        addAdvancement("obtain_mf_secret_food", HUSBANDRY, "Hidden Flavors", "Cook a secret Ingredient");
        addAdvancement("obtain_secret_dish", HUSBANDRY, "Wait, you can make that?", "Cook a secret Meal");
        addHasItemAdvancement(Items.SMOKER, HUSBANDRY, "Now You're Cooking", "Construct an Oven from Bricks and Iron");
        addAdvancement("obtain_jam", HUSBANDRY, "Pickles & Jam", "Preserve a food to boost its flavour profile");
        addAdvancement("obtain_all_jam", HUSBANDRY, "Doomsday Prepper", "Preserve Everything!");
        addHasItemAdvancement(Items.BOWL, HUSBANDRY, "Manners First", "Make a Ceramic Bowl from Bricks");
        addHasItemAdvancement(CURRY.get(), HUSBANDRY, "Hearty Curry", "Make Japanese Curry");
        addHasItemAdvancement(PANEER_MAKHANI.get(), HUSBANDRY, "Sweet and Spicy!", "Make Paneer Makhani. All Foods have viable Vegetarian Options");
        addHasItemAdvancement(PUMPKIN_CURRY.get(), HUSBANDRY, "Fortified Goodness", "Make Pumpkin Curry");
        addHasItemAdvancement(GREEN_CURRY.get(), HUSBANDRY, "Too Spicy!", "Make Green Curry");
        addHasItemAdvancement(RAMEN.get(), HUSBANDRY, "The Best Soup!", "Make Ramen");
        addAdvancement("obtain_all_fish", HUSBANDRY, "No More Fish in the Sea", "Catch Everything!");
        
        addHasItemAdvancement(Items.BRUSH, ADVENTURE, "Archeologist in Training", "Craft a Brush");
        addAdvancement("obtain_fetish", ADVENTURE, "A Miraculous Discovery!", "Find a Clay Fetish by searching abandoned Sites");
        addHasItemAdvancement(OBOL.get(), ADVENTURE, "You're Rich!", "Obtain an Obol");
        addPlacedBlockAdvancement(BEACON_KINDLING.get(), ADVENTURE, "Bonfire Lit", "Use a Beacon Kindling to signal a Wandering Trader");
        addHasItemAdvancement(APPLICATION.get(), ADVENTURE, "A Good Samaritan", "Cover the Relocation costs for an Asylum Seeker, and make a home for them here");
        addAdvancement("trade_fish", ADVENTURE, "Fishmonger", "Sell caught fish to a Fisherman");
        addAdvancement("trade_everything", ADVENTURE, "A True Community", "Trade with (almost) every profession");
        addKilledEntityAdvancement(EntityType.VILLAGER, ADVENTURE, "God help you...", "Commit great evil");
        addHasItemAdvancement(ESTUS_DUST.get(), ADVENTURE, "Hellish Powder", "It Radiates Holy Power. It kind of smells like Curry... maybe Cinnamon?");
        addHasItemAdvancement(DIVINE_FRAGMENT.get(), ADVENTURE, "A Vestige of Divinity", "A Relic only obtained by breaking Spawners or vanquishing powerful Forces");
        addHasItemAdvancement(CRYSTAL_HEART.get(), ADVENTURE, "Crystal Heart!", "Crystal Hearts impart a piece of divinity onto Gods who devour them. Though mortals were only able to use their Undying properties.");
        addHasItemAdvancement(OPAL.get(), ADVENTURE, "Canto I", "Defeat the Sea God");
        addHasItemAdvancement(RUBY.get(), ADVENTURE, "Canto II", "Pillage the Remnants of Pandaemonium");
        addHasItemAdvancement(AMBER.get(), ADVENTURE, "Canto III", "Exhume the Pilgrim's Trails");
        addHasItemAdvancement(TOPAZ.get(), ADVENTURE, "Canto IV", "Raid Tartarus");
        addHasItemAdvancement(NAZAR.get(), ADVENTURE, "Apotropaic Jewellery", "Holding a Lapis Nazar will Ward the Dead. It can also be attached to some Equipment");
        addHasItemAdvancement(WARDING_SWORD.get(), ADVENTURE, "Fae-Slayer", "Affix a Nazar to an Iron Sword in a Smithing Table");
        addHasItemAdvancement(SILVER_SWORD.get(), ADVENTURE, "Sabbatarian", "Affix a Nazar to an Iron Sword inlaid with Silver in a Smithing Table");
        addHasItemAdvancement(WARDING_SHIELD.get(), ADVENTURE, "Convoymaster", "Affix a Nazar to an Shield inlaid with Silver in a Smithing Table");
        
        addHasItemAdvancement(BENZENE.get(), NETHER, "Forbidden Chemistry", "Synthesize Benzene: a Chemical Reagent Forbidden by the Old Laws");
        addHasItemAdvancement(STABILIZED_ESTUS.get(), NETHER, "Hellish Bindings", "Tether Raw Estus into a Stable Form");
        addHasItemAdvancement(WARDING_STONE.get(), NETHER, "Holy Turret", "Construct a Warding Stone");
        addHasItemAdvancement(HELL_BOUND_BOOK.get(), NETHER, "Unholy Knowledge", "Craft a Hell-Bound Book");
        addAdvancement("craft_blessing", NETHER, "Apocrypha", "Steal Prayers from a long-dead God");
        addAdvancement("craft_all_blessing", NETHER, "Demonic Emissary", "Steal every prayer from every once-god");
    }

    public void addBlessing(String name, String tooltip) {
        add(HellBoundBookItem.BLESSING + "." + name, tooltip);
    }

}
