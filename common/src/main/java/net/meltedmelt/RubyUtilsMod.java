package net.meltedmelt;

import dev.architectury.event.events.client.ClientTickEvent;
import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;

public final class RubyUtilsMod
{
    public static final String MOD_ID = "rubyshort";
    private static volatile boolean renderLight = false;

    public static boolean shouldRenderLightBlockModel() {
        return renderLight;
    }

    public static void init()
    {
    }

    public static ResourceLocation id (String path)
    {
        return ResourceLocation.fromNamespaceAndPath(RubyUtilsMod.MOD_ID, path);
    }
}
