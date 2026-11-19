package com.gumillea.matchaflavoured.common.item;

import com.gumillea.inlandport.core.util.helpers.reg.ItemHelper;
import com.gumillea.matchaflavoured.MatchaFlavoured;
import com.gumillea.matchaflavoured.core.reg.MFItems;
import com.mojang.datafixers.util.Pair;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.awt.*;
import java.util.List;

public class HellBoundBookItem extends EnchantedBookItem {

    public static final String BLESSING = "item.matchaflavoured.blessing";

    public HellBoundBookItem(Properties properties) {
        super(properties.rarity(Rarity.UNCOMMON).stacksTo(1));
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return isBlessing(stack);
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public Component getName(ItemStack stack) {
        return isBlessing(stack) ? Component.translatable(BLESSING) : Component.translatable(this.getDescriptionId());
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> components, TooltipFlag flag) {
        if (isBlessing(stack)) {
            MutableComponent tooltip = Component.translatable(BLESSING  + "." + getGodName(stack)).withStyle(ChatFormatting.DARK_GRAY);
            components.add(tooltip);
            components.add(CommonComponents.EMPTY);
        }
    }

    public static boolean isBlessing(ItemStack stack) {
        if (stack.getComponents().has(DataComponents.STORED_ENCHANTMENTS)) {
            ItemEnchantments stored = stack.get(DataComponents.STORED_ENCHANTMENTS);
            return stored != null && !stored.isEmpty() && stored.entrySet().stream().noneMatch(entry -> entry.getKey().is(Enchantments.BINDING_CURSE));
        }
        return false;
    }

    public static String getGodName(ItemStack stack) {
        CustomData customData = stack.get(DataComponents.CUSTOM_DATA);

        if (customData != null) {
            CompoundTag tag = customData.copyTag();

            if (tag.contains(MatchaFlavoured.MODID)) {
                return tag.getString(MatchaFlavoured.MODID);
            }
        }

        return null;
    }

    public static class Books {
        public static ItemStack BASE_BOOK(HolderLookup.Provider provider) {
            return createHBBook(provider, null, Pair.of(Enchantments.BINDING_CURSE, 1));
        }

        public static ItemStack ARACHNAE(HolderLookup.Provider provider) {
            return createHBBook(provider, "arachnae", Pair.of(Enchantments.BANE_OF_ARTHROPODS, 5));
        }

        public static ItemStack YAMM(HolderLookup.Provider provider) {
            return createHBBook(provider, "yamm", Pair.of(Enchantments.RIPTIDE, 1), Pair.of(Enchantments.RESPIRATION, 2), Pair.of(Enchantments.AQUA_AFFINITY, 1), Pair.of(Enchantments.DEPTH_STRIDER, 2));
        }

        public static ItemStack GOD_KING(HolderLookup.Provider provider) {
            return createHBBook(provider, "god_king", Pair.of(Enchantments.CHANNELING, 1), Pair.of(Enchantments.SMITE, 3));
        }

        public static ItemStack TALOS(HolderLookup.Provider provider) {
            return createHBBook(provider, "talos", Pair.of(Enchantments.DENSITY, 2), Pair.of(Enchantments.KNOCKBACK, 2), Pair.of(Enchantments.PUNCH, 2));
        }

        public static ItemStack DAEDALUS(HolderLookup.Provider provider) {
            return createHBBook(provider, "daedalus", Pair.of(Enchantments.EFFICIENCY, 3), Pair.of(Enchantments.UNBREAKING, 3));
        }

        public static ItemStack ICARUS(HolderLookup.Provider provider) {
            return createHBBook(provider, "icarus", Pair.of(Enchantments.FEATHER_FALLING, 2));
        }

        public static ItemStack YAMA(HolderLookup.Provider provider) {
            return createHBBook(provider, "yama", Pair.of(Enchantments.FIRE_ASPECT, 1), Pair.of(Enchantments.FLAME, 1), Pair.of(Enchantments.FIRE_PROTECTION, 3));
        }

        public static ItemStack DEMETER(HolderLookup.Provider provider) {
            return createHBBook(provider, "demeter", Pair.of(Enchantments.FROST_WALKER, 2));
        }

        public static ItemStack PARIS(HolderLookup.Provider provider) {
            return createHBBook(provider, "paris", Pair.of(Enchantments.INFINITY, 1));
        }

        public static ItemStack MIDAS(HolderLookup.Provider provider) {
            return createHBBook(provider, "midas", Pair.of(Enchantments.FORTUNE, 1), Pair.of(Enchantments.LOOTING, 3));
        }

        public static ItemStack ARES(HolderLookup.Provider provider) {
            return createHBBook(provider, "ares", Pair.of(Enchantments.BREACH, 3));
        }

        public static ItemStack GLAUCUS(HolderLookup.Provider provider) {
            return createHBBook(provider, "glaucus", Pair.of(Enchantments.LUCK_OF_THE_SEA, 3), Pair.of(Enchantments.LURE, 3), Pair.of(Enchantments.LOYALTY, 1));
        }

        public static ItemStack LU_BAN(HolderLookup.Provider provider) {
            return createHBBook(provider, "lu_ban", Pair.of(Enchantments.MENDING, 1));
        }

        public static ItemStack APOLLO(HolderLookup.Provider provider) {
            return createHBBook(provider, "apollo", Pair.of(Enchantments.IMPALING, 3), Pair.of(Enchantments.PIERCING, 2));
        }

        public static ItemStack ARTEMIS(HolderLookup.Provider provider) {
            return createHBBook(provider, "artemis", Pair.of(Enchantments.POWER, 2), Pair.of(Enchantments.MULTISHOT, 1));
        }

        public static ItemStack EROS(HolderLookup.Provider provider) {
            return createHBBook(provider, "eros", Pair.of(Enchantments.SILK_TOUCH, 1));
        }

        public static ItemStack CRONUS(HolderLookup.Provider provider) {
            return createHBBook(provider, "cronus", Pair.of(Enchantments.SOUL_SPEED, 2), Pair.of(Enchantments.SWIFT_SNEAK, 2));
        }

        public static ItemStack PROMETHEUS(HolderLookup.Provider provider) {
            return createHBBook(provider, "prometheus", Pair.of(Enchantments.UNBREAKING, 2));
        }

        public static ItemStack AEOLUS(HolderLookup.Provider provider) {
            return createHBBook(provider, "aeolus", Pair.of(Enchantments.WIND_BURST, 1));
        }

        public static ItemStack MAN(HolderLookup.Provider provider) {
            return createHBBook(provider, "man", Pair.of(Enchantments.SMITE, 4));
        }

        @SafeVarargs
        public static ItemStack createHBBook(HolderLookup.Provider provider, String name, Pair<ResourceKey<Enchantment>, Integer>... enchantments) {
            ItemStack stack = ItemHelper.withStoredEnchants(MFItems.HELL_BOUND_BOOK.get(), 1, provider, enchantments);
            if (name != null) {
                CompoundTag tag = new CompoundTag();
                tag.putString(MatchaFlavoured.MODID, name);
                stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
            }

            return stack;
        }

    }
}
