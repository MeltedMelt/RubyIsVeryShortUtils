package net.meltedmelt.utils.rarity;

import net.minecraft.world.item.ItemStack;

public class RarityUtils
{
    public static int getRarityColor(ItemStack itemStack)
    {
        return switch (itemStack.getRarity())
        {
            case COMMON   -> 0x60BFBFBF;
            case UNCOMMON -> 0x60FFFF00;
            case RARE     -> 0x6055FFFF;
            case EPIC     -> 0x60FF55FF;
        };
    }
}
