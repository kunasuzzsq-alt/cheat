package br.vns.cheater;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import java.io.IOException;

public class VNSMenu extends GuiScreen {
    private int purple = 0xFFB45CFF;

    @Override
    public void initGui() {
        buttonList.clear();
        int x = width / 2 - 105;
        int y = height / 2 - 105;
        buttonList.add(new GuiButton(0, x, y, 210, 20, label("ESP", VNSCheater.esp)));
        buttonList.add(new GuiButton(1, x, y + 25, 210, 20, label("CHAMS VISUAL", VNSCheater.chams)));
        buttonList.add(new GuiButton(2, x, y + 50, 210, 20, label("HITBOX PREVIEW", VNSCheater.hitboxPreview)));
        buttonList.add(new GuiButton(3, x, y + 75, 210, 20, label("CROSSHAIR", VNSCheater.customCrosshair)));
        buttonList.add(new GuiButton(4, x, y + 100, 210, 20, label("CPS COUNTER", VNSCheater.cpsCounter)));
        buttonList.add(new GuiButton(5, x, y + 125, 210, 20, label("RHYTHM TRAINER", VNSCheater.rhythmTrainer)));
        buttonList.add(new GuiButton(6, x, y + 150, 102, 20, "Rate: " + VNSCheater.rate));
        buttonList.add(new GuiButton(7, x + 108, y + 150, 102, 20, "Target: " + VNSCheater.targetCps));
        buttonList.add(new GuiButton(8, x, y + 175, 210, 20, "Done"));
    }

    private String label(String name, boolean enabled) {
        return name + ": " + (enabled ? "ON" : "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        switch (b.id) {
            case 0: VNSCheater.esp = !VNSCheater.esp; break;
            case 1: VNSCheater.chams = !VNSCheater.chams; break;
            case 2: VNSCheater.hitboxPreview = !VNSCheater.hitboxPreview; break;
            case 3: VNSCheater.customCrosshair = !VNSCheater.customCrosshair; break;
            case 4: VNSCheater.cpsCounter = !VNSCheater.cpsCounter; break;
            case 5: VNSCheater.rhythmTrainer = !VNSCheater.rhythmTrainer; break;
            case 6: VNSCheater.rate = VNSCheater.rate >= 10.0 ? 1.0 : Math.round((VNSCheater.rate + 0.5) * 10.0) / 10.0; break;
            case 7: VNSCheater.targetCps = VNSCheater.targetCps >= 40 ? 5 : VNSCheater.targetCps + 5; break;
            case 8: mc.displayGuiScreen(null); return;
        }
        initGui();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(width / 2 - 125, height / 2 - 132, width / 2 + 125, height / 2 + 215, 0xE9160D22);
        drawCenteredString(fontRendererObj, "VNS CHEATER", width / 2, height / 2 - 125, purple);
        drawCenteredString(fontRendererObj, "PRIVATE WORLD TRAINING MENU", width / 2, height / 2 - 110, 0xFFFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
        drawCenteredString(fontRendererObj, "Right Shift: open menu", width / 2, height - 18, 0xFFBFA7D8);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
