package com.luxof.hextoration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.util.Identifier;

public class Hextoration {
    public static final String MOD_ID = "hextoration";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        
    }

    public static void WOE() {}

    public static Identifier id(String name) {
        // should work on both 1.20.1 and 1.21.1
        return Identifier.of(MOD_ID, name);
    }
}
