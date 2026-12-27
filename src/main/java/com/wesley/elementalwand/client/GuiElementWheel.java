package com.wesley.elementalwand.client;

import com.wesley.elementalwand.Element;
import com.wesley.elementalwand.ElementalWand;
import com.wesley.elementalwand.ItemElementalWand;
import com.wesley.elementalwand.MessageSelect;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiElementWheel extends GuiScreen {
    private final ItemStack stack;
    private int selected;

    public GuiElementWheel(ItemStack stack) {
        this.stack = stack;
        this.selected = ItemElementalWand.getElement(stack);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void updateScreen() {
        if (!Keyboard.isKeyDown(KeyBindings.wheel.getKeyCode())) {
            int skill = ItemElementalWand.getSkill(stack);
            ItemElementalWand.setElement(stack, selected);
            ElementalWand.network.sendToServer(new MessageSelect(selected, skill));
            mc.displayGuiScreen(null);
            mc.setIngameFocus();
        }
    }

    private void drawCircle(int cx, int cy, int r, int color) {
        float a = ((color >> 24) & 255) / 255f;
        float red = ((color >> 16) & 255) / 255f;
        float g = ((color >> 8) & 255) / 255f;
        float b = (color & 255) / 255f;
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        GL11.glColor4f(red, g, b, a);
        Tessellator t = Tessellator.instance;
        t.startDrawing(GL11.GL_TRIANGLE_FAN);
        t.addVertex(cx, cy, 0);
        for (int i = 0; i <= 40; i++) {
            double ang = Math.PI * 2 * i / 40;
            t.addVertex(cx + Math.cos(ang) * r, cy + Math.sin(ang) * r, 0);
        }
        t.draw();
        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glColor4f(1, 1, 1, 1);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partial) {
        drawDefaultBackground();
        int cx = width / 2;
        int cy = height / 2;
        double dx = mouseX - cx;
        double dy = mouseY - cy;
        if (Math.sqrt(dx * dx + dy * dy) > 20) {
            double ang = Math.toDegrees(Math.atan2(dy, dx)) + 90;
            if (ang < 0) ang += 360;
            selected = (int) ((ang + 36) % 360) / 72;
        }
        Element[] elements = Element.values();
        for (int i = 0; i < elements.length; i++) {
            double ang = Math.toRadians(i * 72 - 90);
            int x = cx + (int) (Math.cos(ang) * 75);
            int y = cy + (int) (Math.sin(ang) * 75);
            if (i == selected) drawCircle(x, y, 34, 0xFFFFFFFF);
            drawCircle(x, y, i == selected ? 30 : 26, 0xFF000000 | elements[i].color);
            String name = elements[i].displayName;
            fontRendererObj.drawStringWithShadow(name,
                x - fontRendererObj.getStringWidth(name) / 2, y - 4, 0xFFFFFF);
        }
        String center = elements[selected].displayName;
        fontRendererObj.drawStringWithShadow(center,
            cx - fontRendererObj.getStringWidth(center) / 2, cy - 4, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partial);
    }
}
