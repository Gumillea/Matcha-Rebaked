package com.gumillea.matchaflavoured.common.item;

import com.gumillea.matchaflavoured.core.reg.MFItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;

import java.util.function.Supplier;

public class ClaymoreItem extends ShieldItem {

    private final Supplier<Item> material;

    public ClaymoreItem(Properties properties, Supplier<Item> material) {
        super(properties);
        this.material = material;
    }

    @Override
    public boolean isValidRepairItem(ItemStack p_43091_, ItemStack p_43092_) {
        return p_43092_.is(material.get());
    }

}
