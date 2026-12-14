package net.meltedmelt.mixin.gui;

import net.meltedmelt.utils.renderer.RendererUtils;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin <T extends AbstractContainerMenu> extends Screen implements MenuAccess<T>
{
    protected AbstractContainerScreenMixin(Component component)
    {
        super(component);
    }

    @Inject(method = "renderSlot", at = @At("HEAD"))
    public void renderSlot(GuiGraphics guiGraphics, Slot slot, CallbackInfo ci)
    {
        RendererUtils.getRarityOverlayRendererHotbar(guiGraphics, slot);
    }
}
