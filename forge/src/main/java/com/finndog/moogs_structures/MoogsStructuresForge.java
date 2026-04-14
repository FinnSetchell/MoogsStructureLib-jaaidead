package com.finndog.moogs_structures;

import com.finndog.moogs_structures.commands.DebugCommand;
import com.finndog.moogs_structures.events.lifecycle.RegisterReloadListenerEvent;
import com.finndog.moogs_structures.events.lifecycle.ServerGoingToStartEvent;
import com.finndog.moogs_structures.events.lifecycle.ServerGoingToStopEvent;
import com.finndog.moogs_structures.events.lifecycle.SetupEvent;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Constants.MOD_ID)
public class MoogsStructuresForge {

    public static BusGroup modEventBusTempHolder = null;

    public MoogsStructuresForge() {
        BusGroup modBusGroup = FMLJavaModLoadingContext.get().getModBusGroup();

        modEventBusTempHolder = modBusGroup;
        MoogsStructuresCommon.init();
        modEventBusTempHolder = null;

        FMLCommonSetupEvent.getBus(modBusGroup).addListener(event ->
                SetupEvent.EVENT.invoke(new SetupEvent(event::enqueueWork)));

        ServerAboutToStartEvent.BUS.addListener(event ->
                ServerGoingToStartEvent.EVENT.invoke(new ServerGoingToStartEvent(event.getServer())));

        ServerStoppingEvent.BUS.addListener(event ->
                ServerGoingToStopEvent.EVENT.invoke(ServerGoingToStopEvent.INSTANCE));

        AddReloadListenerEvent.BUS.addListener(event ->
                RegisterReloadListenerEvent.EVENT.invoke(new RegisterReloadListenerEvent((id, listener) -> event.addListener(listener))));

        RegisterCommandsEvent.BUS.addListener(event ->
                DebugCommand.register(event.getDispatcher()));
    }
}
