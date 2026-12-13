package ne.meltedmeltt.mixin.bug_fix.packet;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin extends ClientCommonPacketListenerImpl
{
    @Shadow
    private ClientLevel level;

    protected ClientPacketListenerMixin()
    {
        super(null, null, null);
    }

    @WrapOperation(method = "handleSetEntityData", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ClientboundSetEntityDataPacket;packedItems()Ljava/util/List;"))
    public List<SynchedEntityData.DataValue<?>> res(ClientboundSetEntityDataPacket instance, Operation<List<SynchedEntityData.DataValue<?>>> original)
    {
        if (level.getEntity(instance.id()) == minecraft.player)
        {
            instance.packedItems().removeIf(v -> v.serializer() == EntityDataSerializers.POSE);
        }
        return instance.packedItems();
    }
}
