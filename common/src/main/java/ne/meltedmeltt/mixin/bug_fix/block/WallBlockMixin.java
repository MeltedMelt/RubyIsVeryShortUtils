package ne.meltedmeltt.mixin.bug_fix.block;

import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WallBlock.class)
public class WallBlockMixin extends Block implements SimpleWaterloggedBlock
{
    public WallBlockMixin(Properties properties) {
        super(properties);
    }

    @Inject(method = "connectsTo", at = @At("TAIL"), cancellable = true)
    public void connectTo(BlockState blockState, boolean bl, Direction direction, CallbackInfoReturnable<Boolean> cir)
    {
        Block block = blockState.getBlock();
        boolean bl2 = block instanceof FenceGateBlock && FenceGateBlock.connectsToDirection(blockState, direction);
        cir.setReturnValue(blockState.is(BlockTags.WALLS) || !isExceptionForConnection(blockState) && bl || block instanceof IronBarsBlock || bl2 || block instanceof FenceBlock || block instanceof FenceGateBlock || block instanceof WallBannerBlock || block instanceof LightningRodBlock || block instanceof EndRodBlock || block instanceof WallSkullBlock  || block instanceof PlayerWallHeadBlock || block instanceof PiglinWallSkullBlock);
    }
}
