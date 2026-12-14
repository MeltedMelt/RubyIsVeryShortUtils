package net.meltedmelt.fabric;

import net.fabricmc.api.ModInitializer;

import net.meltedmelt.RubyUtilsMod;

public final class RubyUtilsModFabric implements ModInitializer
{
    @Override
    public void onInitialize()
    {
        RubyUtilsMod.init();
    }
}
