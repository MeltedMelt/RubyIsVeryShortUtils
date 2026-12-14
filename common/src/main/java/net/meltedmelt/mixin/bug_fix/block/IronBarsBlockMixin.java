package net.meltedmelt.mixin.bug_fix.block;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(IronBarsBlock.class)
public abstract class IronBarsBlockMixin extends CrossCollisionBlock
{
    protected IronBarsBlockMixin(float f, float g, float h, float i, float j, Properties properties)
    {
        super(f, g, h, i, j, properties);
    }

    @Inject(method = "attachsTo", at = @At("HEAD"), cancellable = true)
    public void connectTo(BlockState blockState, boolean bl, CallbackInfoReturnable<Boolean> cir)
    {
        cir.setReturnValue(!isExceptionForConnection(blockState) && bl || blockState.getBlock() instanceof IronBarsBlock || blockState.getBlock() instanceof WallBannerBlock || blockState.getBlock() instanceof FenceBlock || blockState.getBlock() instanceof FenceGateBlock || blockState.getBlock() instanceof WallBlock || blockState.getBlock() instanceof LightningRodBlock || blockState.getBlock() instanceof EndRodBlock || blockState.getBlock() instanceof WallSkullBlock || blockState.getBlock() instanceof PlayerWallHeadBlock || blockState.getBlock() instanceof PiglinWallSkullBlock || blockState.is(BlockTags.WALLS));
    }
}
