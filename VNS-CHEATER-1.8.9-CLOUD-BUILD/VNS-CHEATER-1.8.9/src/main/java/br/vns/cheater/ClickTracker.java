package br.vns.cheater;

import net.minecraft.client.Minecraft;
import org.lwjgl.input.Mouse;

public class ClickTracker {
    private static boolean wasDown = false;
    private static long windowStart = System.currentTimeMillis();
    private static int clicksInWindow = 0;

    public static void tick() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.currentScreen != null) {
            wasDown = false;
            return;
        }
        boolean down = Mouse.isButtonDown(0);
        if (down && !wasDown) {
            clicksInWindow++;
            VNSCheater.totalClicks++;
        }
        wasDown = down;

        long now = System.currentTimeMillis();
        if (now - windowStart >= 1000L) {
            VNSCheater.currentCps = clicksInWindow;
            clicksInWindow = 0;
            windowStart = now;
        }
    }
}
