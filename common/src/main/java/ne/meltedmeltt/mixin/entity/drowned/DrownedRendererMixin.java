package ne.meltedmeltt.mixin.entity.drowned;

import ne.meltedmeltt.RubyUtilsMod;
import net.minecraft.client.model.DrownedModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.DrownedRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.world.entity.monster.Drowned;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrownedRenderer.class)
public abstract class DrownedRendererMixin extends AbstractZombieRenderer<Drowned, DrownedModel<Drowned>>
{
    private static final RenderType DROWNED_TEXTURE = RenderType.eyes(RubyUtilsMod.id("textures/drowned/drowned.png"));

    protected DrownedRendererMixin(EntityRendererProvider.Context context, DrownedModel<Drowned> zombieModel, DrownedModel<Drowned> zombieModel2, DrownedModel<Drowned> zombieModel3)
    {
        super(context, zombieModel, zombieModel2, zombieModel3);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    public void init(EntityRendererProvider.Context context, CallbackInfo ci)
    {
        this.addLayer(new EyesLayer<Drowned, DrownedModel<Drowned>>(this)
        {
            @Override
            public RenderType renderType()
            {
                return DROWNED_TEXTURE;
            }
        });
    }
}
