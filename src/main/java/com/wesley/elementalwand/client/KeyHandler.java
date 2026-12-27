package com.wesley.elementalwand.client;

import com.wesley.elementalwand.Element;
import com.wesley.elementalwand.ElementalWand;
import com.wesley.elementalwand.ItemElementalWand;
import com.wesley.elementalwand.MessageSelect;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;

public class KeyHandler {
    @SubscribeEvent
    public void onKeyInput(InputEvent.KeyInputEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayer player = mc.thePlayer;
        if (player == null) return;
        ItemStack held = player.getHeldItem();
        if (held == null || !(held.getItem() instanceof ItemElementalWand)) return;

        if (KeyBindings.wheel.isPressed()) {
            mc.displayGuiScreen(new GuiElementWheel(held));
        }
        if (KeyBindings.skill.isPressed()) {
            int element = ItemElementalWand.getElement(held);
            int skill = (ItemElementalWand.getSkill(held) + 1) % 10;
            ItemElementalWand.setSkill(held, skill);
            ElementalWand.network.sendToServer(new MessageSelect(element, skill));
            player.addChatMessage(new ChatComponentText(
                Element.byIndex(element).displayName + " skill: " +
                Element.byIndex(element).skills[skill]));
        }
    }
}
