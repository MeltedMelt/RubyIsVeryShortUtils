package net.meltedmelt.mixin.player;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class PlayerMixin
{
    @Inject(method = "tick", at = @At("TAIL"))
    public void renderforshortplayer(CallbackInfo ci)
    {
        Player player = (Player) (Object) this;

        if (player.getName().equals("N_Penny")){
            player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 10, 0, false, false));
        }
    }
}
