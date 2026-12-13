package ne.meltedmeltt;

import net.minecraft.resources.ResourceLocation;

public final class RubyUtilsMod
{
    public static final String MOD_ID = "rubyshort";

    public static void init()
    {

    }

    public static ResourceLocation id (String path)
    {
        return ResourceLocation.fromNamespaceAndPath(RubyUtilsMod.MOD_ID, path);
    }
}
