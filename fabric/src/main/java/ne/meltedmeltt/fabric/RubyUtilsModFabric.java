package ne.meltedmeltt.fabric;

import net.fabricmc.api.ModInitializer;

import ne.meltedmeltt.RubyUtilsMod;

public final class RubyUtilsModFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        RubyUtilsMod.init();
    }
}
