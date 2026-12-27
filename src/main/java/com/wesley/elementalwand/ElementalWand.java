package com.wesley.elementalwand;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.item.Item;

@Mod(modid = ElementalWand.MODID, name = "Elemental Wand", version = "1.0")
public class ElementalWand {
    public static final String MODID = "elementalwand";

    @Mod.Instance(MODID)
    public static ElementalWand instance;

    @SidedProxy(
        clientSide = "com.wesley.elementalwand.client.ClientProxy",
        serverSide = "com.wesley.elementalwand.CommonProxy")
    public static CommonProxy proxy;

    public static Item elementalWand;
    public static SimpleNetworkWrapper network;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        elementalWand = new ItemElementalWand();
        GameRegistry.registerItem(elementalWand, "elemental_wand");
        network = NetworkRegistry.INSTANCE.newSimpleChannel(MODID);
        network.registerMessage(MessageSelect.Handler.class, MessageSelect.class, 0, Side.SERVER);
        proxy.registerKeys();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.registerHandlers();
    }
}
