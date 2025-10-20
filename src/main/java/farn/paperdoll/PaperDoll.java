package farn.paperdoll;

import net.fabricmc.loader.api.FabricLoader;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.platform.Lighting;
import net.minecraft.entity.player.PlayerEntity;
import net.modificationstation.stationapi.api.event.init.InitFinishedEvent;
import org.lwjgl.opengl.GL11;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;
import org.apache.logging.log4j.Logger;


public class PaperDoll {

    @Entrypoint.Namespace
    public static Namespace NAMESPACE;

    @Entrypoint.Logger
    public static Logger LOGGER = Null.get();

    public static boolean hasGcapi = false;

    public static void renderPaperDoll(float tick, PlayerEntity player) {
        if(player == null) return;
        try {
            GL11.glEnable(3042);
            GL11.glEnable(GL11.GL_COLOR_MATERIAL);
            GL11.glPushMatrix();
            GL11.glTranslatef(getX(), getY(), -500.0F);
            GL11.glScalef(-getScale(), getScale(), getScale());
            GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
            GL11.glRotatef(player.yaw + getYawOffset(), 0.0F, 1.0F, 0.0F);

            GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
            Lighting.turnOn();
            GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);

            GL11.glTranslatef(0.0F, player.standingEyeHeight, 0.0F);
            GL11.glColor3f(1.0F, 1.0F, 1.0F);
            EntityRenderDispatcher.INSTANCE.render(player, 0.0D, 0.0D, 0.0D, 0, tick);

            GL11.glEnable(3042);
            GL11.glPopMatrix();
            Lighting.turnOff();
            GL11.glDisable(32826);
        } catch (Exception e) {
        }
    }

    @EventListener
    public void initFinished(InitFinishedEvent event) {
        hasGcapi = FabricLoader.getInstance().isModLoaded("gcapi3");
    }

    public static float getX() {
        if(hasGcapi) {
            return PaperDollConfig.instance.positionX;
        }
        return 50.0F;
    }

    public static float getY() {
        if(hasGcapi) {
            return PaperDollConfig.instance.positionY;
        }
        return 320.0F;
    }

    public static float getScale() {
        if(hasGcapi) {
            return PaperDollConfig.instance.scale;
        }
        return 80.0F;
    }

    public static float getYawOffset() {
        if(hasGcapi) {
            return PaperDollConfig.instance.yawOffset;
        }
        return 5.0F;
    }


}
