package com.finndog.moogs_structures;

import net.minecraftforge.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class MoogsStructuresForge {

    public MoogsStructuresForge() {

        // This method is invoked by the Forge mod loader when it is ready
        // to load your mod. You can access Forge and Common code in this
        // project.

        // Use Forge to bootstrap the Common mod.
        Constants.LOGGER.info("Hello Forge world!");
        MoogsStructuresCommon.init();

    }
}