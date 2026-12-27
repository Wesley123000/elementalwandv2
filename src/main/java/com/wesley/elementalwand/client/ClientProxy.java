package com.wesley.elementalwand.client;

import com.wesley.elementalwand.CommonProxy;
import cpw.mods.fml.common.FMLCommonHandler;

public class ClientProxy extends CommonProxy {
    @Override
    public void registerKeys() {
        KeyBindings.register();
    }

    @Override
    public void registerHandlers() {
        FMLCommonHandler.instance().bus().register(new KeyHandler());
    }
}
