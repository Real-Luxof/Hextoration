package com.luxof.hextoration.forge;

import static com.luxof.hextoration.Hextoration.MOD_ID;
import static com.luxof.hextoration.Hextoration.LOGGER;
import static com.luxof.hextoration.Hextoration.init;

import com.luxof.hextoration.Hextoration;

import dev.architectury.platform.forge.EventBuses;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MOD_ID)
public class HextorationForge {
    public HextorationForge() {
        Hextoration.WOE();
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        // Submit our event bus to let Architectury API register our content on the right time.
        EventBuses.registerModEventBus(MOD_ID, modEventBus);

        // Run our common setup.
        init();
        LOGGER.info("On Forge!!1!11");
    }
}
