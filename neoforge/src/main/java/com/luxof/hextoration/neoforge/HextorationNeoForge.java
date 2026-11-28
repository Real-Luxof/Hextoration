package com.luxof.hextoration.neoforge;

import static com.luxof.hextoration.Hextoration.LOGGER;
import static com.luxof.hextoration.Hextoration.MOD_ID;
import static com.luxof.hextoration.Hextoration.init;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(MOD_ID)
public class HextorationNeoForge {
    public HextorationNeoForge(
        IEventBus modBus,
        ModContainer mod
    ) {
        init();
        LOGGER.info("On NeoForge! Wowzers!");
    }
}
