package com.luxof.hextoration.fabric;

import static com.luxof.hextoration.Hextoration.LOGGER;
import static com.luxof.hextoration.Hextoration.init;

import net.fabricmc.api.ModInitializer;

public class HextorationFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        init();
        LOGGER.info("Fabrique...!!");
    }
}
