package com.gumillea.matchaflavoured.common.item;

import com.gumillea.matchaflavoured.core.data.tags.MFBlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;

public class MattockItem extends HoeItem {

    public MattockItem(Tier tier, Properties properties) {
        super(new Tier() {
            @Override
            public int getUses() {
                return tier.getUses();
            }

            @Override
            public float getSpeed() {
                return tier.getSpeed() * 0.75F;
            }

            @Override
            public float getAttackDamageBonus() {
                return tier.getAttackDamageBonus();
            }

            @Override
            public TagKey<Block> getIncorrectBlocksForDrops() {
                return tier.getIncorrectBlocksForDrops();
            }

            @Override
            public int getEnchantmentValue() {
                return tier.getEnchantmentValue();
            }

            @Override
            public Ingredient getRepairIngredient() {
                return tier.getRepairIngredient();
            }

            @Override
            public Tool createToolProperties(TagKey<Block> block) {
                return tier.createToolProperties(MFBlockTags.MINEABLE_WITH_MATTOCK);
            }
        }, properties);
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ItemAbility itemAbility) {
        return ItemAbilities.DEFAULT_HOE_ACTIONS.contains(itemAbility) || ItemAbilities.DEFAULT_SHOVEL_ACTIONS.contains(itemAbility);
    }
}

