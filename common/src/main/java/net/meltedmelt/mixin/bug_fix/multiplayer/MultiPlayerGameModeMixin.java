package net.meltedmelt.mixin.bug_fix.multiplayer;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin
{
    @Shadow
    private boolean isDestroying;

    @Shadow
    @Final
    private Minecraft minecraft;

    /**
     * <p>Fix for  <a href="https://bugs.mojang.com/browse/MC/issues/MC-157404"></></>>
     *
     * <p>Breaking blocks that can be instantly destroyed slowly breaks the targeted block behind them</>
     */
    @ModifyExpressionValue(method = "continueDestroyBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;sameDestroyTarget(Lnet/minecraft/core/BlockPos;)Z"))
    private boolean continueDestroyBlock(boolean original)
    {
        return original && this.isDestroying;
    }
}
