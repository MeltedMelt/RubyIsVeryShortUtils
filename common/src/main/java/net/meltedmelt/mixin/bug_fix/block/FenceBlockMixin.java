package net.meltedmelt.mixin.bug_fix.block;

import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FenceBlock.class)
public abstract class FenceBlockMixin extends CrossCollisionBlock
{
    protected FenceBlockMixin(float f, float g, float h, float i, float j, Properties properties)
    {
        super(f, g, h, i, j, properties);
    }

    @Inject(method = "connectsTo", at = @At("RETURN"), cancellable = true)
    public void connectTo(BlockState blockState, boolean bl, Direction direction, CallbackInfoReturnable<Boolean> cir)
    {
        Block block = blockState.getBlock();
        boolean bl3 = block instanceof FenceGateBlock && FenceGateBlock.connectsToDirection(blockState, direction);
        cir.setReturnValue(blockState.is(BlockTags.WALLS) || !isExceptionForConnection(blockState) && bl || block instanceof IronBarsBlock || bl3 || block instanceof FenceGateBlock || block instanceof FenceBlock || block instanceof WallBannerBlock || block instanceof WallSkullBlock || block instanceof LightningRodBlock || block instanceof EndRodBlock || block instanceof PlayerWallHeadBlock || block instanceof PiglinWallSkullBlock);
    }
}
