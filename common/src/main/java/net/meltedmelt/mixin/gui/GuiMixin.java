package net.meltedmelt.mixin.gui;

import net.meltedmelt.utils.rarity.RarityUtils;
import net.meltedmelt.utils.renderer.RendererUtils;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class GuiMixin
{
    @Inject(method = "renderSlot", at = @At("HEAD"))
    public void renderSlot(GuiGraphics guiGraphics, int i, int j, DeltaTracker deltaTracker, Player player, ItemStack itemStack, int k, CallbackInfo ci)
    {
        RendererUtils.getRarityOverlayRenderer(guiGraphics, itemStack, i, j);
    }
}
