package br.vns.cheater;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.ChatComponentText;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod.EventHandler;

@Mod(modid = VNSCheater.MODID, name = VNSCheater.NAME, version = VNSCheater.VERSION,
     acceptedMinecraftVersions = "[1.8.9]")
public class VNSCheater {
    public static final String MODID = "vnscheater";
    public static final String NAME = "VNS CHEATER";
    public static final String VERSION = "1.0.0";

    public static boolean menuOpen = false;
    public static boolean esp = true;
    public static boolean chams = false;
    public static boolean hitboxPreview = false;
    public static boolean customCrosshair = true;
    public static boolean cpsCounter = true;
    public static boolean rhythmTrainer = false;

    public static int visualHitboxSize = 5;
    public static double rate = 7.0;
    public static int targetCps = 40;
    public static int currentCps = 0;
    public static int totalClicks = 0;

    private static KeyBinding menuKey;

    @EventHandler
    public void init(FMLInitializationEvent event) {
        menuKey = new KeyBinding("VNS CHEATER Menu", Keyboard.KEY_RSHIFT, "VNS CHEATER");
        ClientRegistry.registerKeyBinding(menuKey);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new WorldVisuals());
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (menuKey != null && menuKey.isPressed() && mc.thePlayer != null) {
            mc.displayGuiScreen(new VNSMenu());
        }
        ClickTracker.tick();
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.theWorld == null) return;
        int y = 8;
        int purple = 0xFFCB75FF;
        mc.fontRendererObj.drawString("VNS CHEATER §d1.0", 8, y, purple, true);
        y += 12;
        if (cpsCounter) {
            mc.fontRendererObj.drawString("CPS: " + currentCps + "  |  Clicks: " + totalClicks, 8, y, 0xFFFFFFFF, true);
            y += 12;
        }
        if (rhythmTrainer) {
            mc.fontRendererObj.drawString("TRAINING TARGET: " + targetCps + " CPS", 8, y, purple, true);
        }
    }
}
