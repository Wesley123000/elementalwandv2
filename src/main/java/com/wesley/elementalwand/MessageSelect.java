package com.wesley.elementalwand;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class MessageSelect implements IMessage {
    public int element;
    public int skill;

    public MessageSelect() {
    }

    public MessageSelect(int element, int skill) {
        this.element = element;
        this.skill = skill;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        element = buf.readInt();
        skill = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(element);
        buf.writeInt(skill);
    }

    public static class Handler implements IMessageHandler<MessageSelect, IMessage> {
        @Override
        public IMessage onMessage(MessageSelect msg, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().playerEntity;
            ItemStack held = player.getHeldItem();
            if (held != null && held.getItem() instanceof ItemElementalWand) {
                ItemElementalWand.setElement(held, msg.element);
                ItemElementalWand.setSkill(held, msg.skill);
            }
            return null;
        }
    }
}
