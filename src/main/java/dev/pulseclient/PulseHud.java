package dev.pulseclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.util.Mth;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayDeque;
import java.util.Deque;

public final class PulseHud {
    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();
    private static boolean lastLeft, lastRight;

    private PulseHud() {}

    public static void render(GuiGraphics g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (!PulseConfig.enabled || mc.player == null || mc.level == null || mc.options.hideGui) return;

        int x = 8, y = 8;
        int accent = PulseConfig.accent;
        int white = 0xFFF4F0FF;
        int muted = 0xFFB8B0C9;

        updateClicks(mc);
        if (PulseConfig.showFps) {
            panel(g, x, y, 92, 30, accent);
            text(g, mc, "FPS", x + 8, y + 5, muted);
            text(g, mc, Integer.toString(mc.getFps()), x + 48, y + 5, white);
            y += 36;
        }
        if (PulseConfig.showCoords) {
            panel(g, x, y, 142, 43, accent);
            text(g, mc, "XYZ", x + 8, y + 5, accent);
            text(g, mc, mc.player.getBlockX() + " / " + mc.player.getBlockY() + " / " + mc.player.getBlockZ(), x + 8, y + 21, white);
            y += 49;
        }
        if (PulseConfig.showCps) {
            panel(g, x, y, 142, 30, accent);
            text(g, mc, "CPS", x + 8, y + 5, muted);
            text(g, mc, "L " + leftClicks.size() + "  R " + rightClicks.size(), x + 48, y + 5, white);
            y += 36;
        }
        if (PulseConfig.showKeystrokes) {
            drawKeys(g, mc, x, y, accent, white);
        }
        if (PulseConfig.showArmor) {
            int ax = mc.getWindow().getGuiScaledWidth() / 2 - 45;
            int ay = mc.getWindow().getGuiScaledHeight() - 72;
            int index = 0;
            for (ItemStack stack : new ItemStack[]{mc.player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD), mc.player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST), mc.player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS), mc.player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET)}) {
                int ix = ax + index * 20;
                g.renderItem(stack, ix, ay);
                g.renderItemDecorations(mc.font, stack, ix, ay);
                index++;
            }
        }
        if (PulseConfig.showTarget && mc.crosshairPickEntity instanceof LivingEntity target && target.isAlive()) {
            int tx = mc.getWindow().getGuiScaledWidth() - 150;
            int ty = 12;
            panel(g, tx, ty, 140, 43, accent);
            text(g, mc, target.getName().getString(), tx + 8, ty + 6, white);
            float hp = target.getHealth();
            float max = Math.max(1, target.getMaxHealth());
            text(g, mc, String.format("%.1f / %.1f HP", hp, max), tx + 8, ty + 22, muted);
            g.fill(tx + 8, ty + 34, tx + 132, ty + 38, 0xFF373044);
            g.fill(tx + 8, ty + 34, tx + 8 + (int)(124 * Mth.clamp(hp / max, 0, 1)), ty + 38, accent);
        }
        if (PulseConfig.showPotions) {
            int count = mc.player.getActiveEffects().size();
            int px = mc.getWindow().getGuiScaledWidth() - 105;
            int py = mc.getWindow().getGuiScaledHeight() - 35;
            panel(g, px, py, 96, 25, accent);
            text(g, mc, "EFFECTS  " + count, px + 8, py + 7, white);
        }
    }

    private static void drawKeys(GuiGraphics g, Minecraft mc, int x, int y, int accent, int white) {
        int s = 20;
        key(g, mc, x + s + 3, y, "W", mc.options.keyUp.isDown(), accent, white);
        key(g, mc, x, y + s + 3, "A", mc.options.keyLeft.isDown(), accent, white);
        key(g, mc, x + s + 3, y + s + 3, "S", mc.options.keyDown.isDown(), accent, white);
        key(g, mc, x + 2 * (s + 3), y + s + 3, "D", mc.options.keyRight.isDown(), accent, white);
        key(g, mc, x, y + 2 * (s + 3), "SHIFT", mc.options.keyShift.isDown(), accent, white, 43);
        key(g, mc, x + 46, y + 2 * (s + 3), "SPACE", mc.options.keyJump.isDown(), accent, white, 43);
    }

    private static void key(GuiGraphics g, Minecraft mc, int x, int y, String label, boolean down, int accent, int white) {
        key(g, mc, x, y, label, down, accent, white, 20);
    }

    private static void key(GuiGraphics g, Minecraft mc, int x, int y, String label, boolean down, int accent, int white, int width) {
        int bg = down ? accent : 0xCC171321;
        g.fill(x, y, x + width, y + 20, bg);
        g.fill(x, y, x + width, y + 1, down ? 0xFFFFFFFF : 0xFF51445F);
        g.drawCenteredString(mc.font, label, x + width / 2, y + 6, white);
    }

    private static void updateClicks(Minecraft mc) {
        long now = System.currentTimeMillis();
        long window = mc.getWindow().handle();
        boolean left = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_1) == GLFW.GLFW_PRESS;
        boolean right = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_2) == GLFW.GLFW_PRESS;
        if (left && !lastLeft) leftClicks.addLast(now);
        if (right && !lastRight) rightClicks.addLast(now);
        lastLeft = left; lastRight = right;
        while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000) leftClicks.removeFirst();
        while (!rightClicks.isEmpty() && now - rightClicks.peekFirst() > 1000) rightClicks.removeFirst();
    }

    private static void panel(GuiGraphics g, int x, int y, int w, int h, int accent) {
        g.fill(x, y, x + w, y + h, 0xCC11101B);
        g.fill(x, y, x + w, y + 1, accent);
        g.fill(x, y + h - 1, x + w, y + h, 0x665A476F);
    }

    private static void text(GuiGraphics g, Minecraft mc, String value, int x, int y, int color) {
        g.drawString(mc.font, value, x, y, color, false);
    }
}
