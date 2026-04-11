package com.finndog.moogs_structures;

import com.finndog.moogs_structures.events.lifecycle.RegisterReloadListenerEvent;
import com.finndog.moogs_structures.events.lifecycle.ServerGoingToStartEvent;
import com.finndog.moogs_structures.events.lifecycle.ServerGoingToStopEvent;
import com.finndog.moogs_structures.events.lifecycle.SetupEvent;
import com.finndog.moogs_structures.modinit.*;
import com.finndog.moogs_structures.utils.AsyncLocator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// This class is part of the common project meaning it is shared between all supported loaders. Code written here can only
// import and access the vanilla codebase, libraries used by vanilla, and optionally third party libraries that provide
// common compatible binaries. This means common code can not directly use loader specific concepts such as Forge events
// however it will be compatible with all supported mod loaders.
public class MoogsStructuresCommon {
    public static final String MODID = "moogs_structures";
    public static final String MOD_NAME = "MoogsStructuresLib";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);
    // The loader specific projects are able to import and use any code from the common project. This allows you to
    // write the majority of your code here and load it from your loader specific projects. This example has some
    // code that gets invoked by the entry point of the loader specific projects.
/*
    public static void init() {

        Constants.LOGGER.info("Hello from Common init on {}! we are currently in a {} environment!", Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
        Constants.LOGGER.info("The ID for diamonds is {}", BuiltInRegistries.ITEM.getKey(Items.DIAMOND));

        // It is common for all supported loaders to provide a similar feature that can not be used directly in the
        // common code. A popular way to get around this is using Java's built-in service loader feature to create
        // your own abstraction layer. You can learn more about this in our provided services class. In this example
        // we have an interface in the common code and use a loader specific implementation to delegate our call to
        // the platform specific approach.
        if (Services.PLATFORM.isModLoaded("moogs_structures")) {
            Constants.LOGGER.info("Hello to Moogs Structure Lib");
        }
    }
*/


    public static void init() {
        MoogsStructuresTags.initTags();

        MoogsStructuresStructures.STRUCTURE_TYPE.init();
        MoogsStructuresPlacements.PLACEMENT_MODIFIER.init();
        MoogsStructuresProcessors.STRUCTURE_PROCESSOR.init();
        MoogsStructuresStructurePieces.STRUCTURE_PIECE.init();
        MoogsStructuresStructurePieces.STRUCTURE_POOL_ELEMENT.init();
        MoogsStructuresStructurePlacementType.STRUCTURE_PLACEMENT_TYPE.init();

        SetupEvent.EVENT.addListener(MoogsStructuresCommon::setup);
        RegisterReloadListenerEvent.EVENT.addListener(MoogsStructuresCommon::registerDatapackListener);
        ServerGoingToStartEvent.EVENT.addListener(MoogsStructuresCommon::serverAboutToStart);
        ServerGoingToStopEvent.EVENT.addListener(MoogsStructuresCommon::onServerStopping);
    }

    private static void setup(final SetupEvent event) {
    }

    private static void serverAboutToStart(final ServerGoingToStartEvent event) {

        AsyncLocator.handleServerAboutToStartEvent();
    }

    private static void onServerStopping(final ServerGoingToStopEvent event) {
        AsyncLocator.handleServerStoppingEvent();
    }

    public static void registerDatapackListener(final RegisterReloadListenerEvent event) {
    }
}
