package com.example.gui;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GUIMod implements ModInitializer {
    public static final String MOD_ID = "gui";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("{} 已加载（Minecraft {}）", MOD_ID, "1.21.1");
    }
}
