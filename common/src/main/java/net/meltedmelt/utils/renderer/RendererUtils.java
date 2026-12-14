package net.meltedmelt.utils.renderer;

import net.meltedmelt.utils.rarity.RarityUtils;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class RendererUtils
{
    public static void getRarityOverlayRenderer(GuiGraphics guiGraphics, ItemStack itemStack, int i, int j)
    {
        if (itemStack.isEmpty()) return;
        int color = RarityUtils.getRarityColor(itemStack);
        if (color != 0)
        {
            guiGraphics.fill(i, j, i + 16, j + 16, color);
        }
    }

    public static void getRarityOverlayRendererHotbar(GuiGraphics guiGraphics, Slot slot)
    {
        ItemStack itemStack = slot.getItem();
        int x = slot.x;
        int y = slot.y;
        int color = RarityUtils.getRarityColor(itemStack);
        if (color != 0)
        {
            guiGraphics.fill(x, y, x + 16, y + 16, color);
        }
    }
}
