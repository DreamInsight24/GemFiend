package com.example.gemfiend;

import com.example.gemfiend.blocks.GemFiendBlocks;
import com.example.gemfiend.items.GemFiendItems;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GemFiend implements ModInitializer {

    public static final String MOD_ID = "gemfiend";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        GemFiendItems.initialize();
        GemFiendBlocks.initialize();
        GemFiendTab.initialize();
        LOGGER.info("GemFiend has been initialized!");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
