package br.vns.cheater;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.opengl.GL11;

public class WorldVisuals {
    @SubscribeEvent
    public void onRenderWorld(RenderWorldLastEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.theWorld == null || mc.thePlayer == null) return;
        if (!VNSCheater.esp && !VNSCheater.chams && !VNSCheater.hitboxPreview) return;

        double px = mc.getRenderManager().viewerPosX;
        double py = mc.getRenderManager().viewerPosY;
        double pz = mc.getRenderManager().viewerPosZ;

        GlStateManager.pushMatrix();
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GL11.glLineWidth(2.0F);

        for (Object obj : mc.theWorld.loadedEntityList) {
            if (!(obj instanceof Entity)) continue;
            Entity e = (Entity)obj;
            if (e == mc.thePlayer || e.isDead || !(e instanceof EntityPlayer)) continue;

            // Visual-only player bounding-box overlay for the current local world.
            AxisAlignedBB bb = e.getEntityBoundingBox().expand(
                VNSCheater.hitboxPreview ? VNSCheater.visualHitboxSize * 0.02 : 0.02, 0.02, 
                VNSCheater.hitboxPreview ? VNSCheater.visualHitboxSize * 0.02 : 0.02
            ).offset(-px, -py, -pz);

            if (VNSCheater.esp || VNSCheater.hitboxPreview) {
                GlStateManager.color(0.78F, 0.35F, 1.0F, 0.95F);
                drawBox(bb);
            }
            if (VNSCheater.chams) {
                // Translucent outline-style highlight; does not change entity rendering or hit registration.
                GlStateManager.color(0.95F, 0.45F, 1.0F, 0.30F);
                drawBox(bb);
            }
        }

        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.disableBlend();
        GlStateManager.enableTexture2D();
        GlStateManager.popMatrix();
    }

    private void drawBox(AxisAlignedBB b) {
        GL11.glBegin(GL11.GL_LINE_LOOP);
        GL11.glVertex3d(b.minX,b.minY,b.minZ); GL11.glVertex3d(b.maxX,b.minY,b.minZ);
        GL11.glVertex3d(b.maxX,b.minY,b.maxZ); GL11.glVertex3d(b.minX,b.minY,b.maxZ);
        GL11.glEnd();
        GL11.glBegin(GL11.GL_LINE_LOOP);
        GL11.glVertex3d(b.minX,b.maxY,b.minZ); GL11.glVertex3d(b.maxX,b.maxY,b.minZ);
        GL11.glVertex3d(b.maxX,b.maxY,b.maxZ); GL11.glVertex3d(b.minX,b.maxY,b.maxZ);
        GL11.glEnd();
        GL11.glBegin(GL11.GL_LINES);
        GL11.glVertex3d(b.minX,b.minY,b.minZ); GL11.glVertex3d(b.minX,b.maxY,b.minZ);
        GL11.glVertex3d(b.maxX,b.minY,b.minZ); GL11.glVertex3d(b.maxX,b.maxY,b.minZ);
        GL11.glVertex3d(b.maxX,b.minY,b.maxZ); GL11.glVertex3d(b.maxX,b.maxY,b.maxZ);
        GL11.glVertex3d(b.minX,b.minY,b.maxZ); GL11.glVertex3d(b.minX,b.maxY,b.maxZ);
        GL11.glEnd();
    }
}
