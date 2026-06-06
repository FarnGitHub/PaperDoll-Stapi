package farn.paperdoll;

import farn.paperdoll.modmenu.Options;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.platform.Lighting;
import net.minecraft.client.util.ScreenScaler;
import org.lwjgl.opengl.GL11;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Properties;


public class PaperDoll {

    public static final Properties prop = new Properties();
    public static final File optionsFile = new File(FabricLoader.getInstance().getConfigDir().toFile(), "paper_doll.properties");

    public static boolean enabled = true;
    public static boolean init = false;
    public static boolean stapiLoad = false;

    public static void renderPaperDoll(float tick, Minecraft mc) {
        if(!enabled || mc.player == null) return;
        try {
            ScreenScaler scaler = new ScreenScaler(mc.options, mc.displayWidth, mc.displayHeight);
            float newScale = getScale() * scaler.getScaledWidth();
            GL11.glEnable(3042);
            GL11.glEnable(GL11.GL_COLOR_MATERIAL);
            GL11.glPushMatrix();
            GL11.glTranslatef(getX() * scaler.getScaledWidth(), getY() * scaler.getScaledHeight(), 50.0F);
            GL11.glScalef(-newScale, newScale, newScale);
            GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
            GL11.glRotatef(mc.player.yaw + getYawOffset(), 0.0F, 1.0F, 0.0F);

            GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
            Lighting.turnOn();
            GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);

            GL11.glTranslatef(0.0F, mc.player.standingEyeHeight, 0.0F);
            GL11.glColor3f(1.0F, 1.0F, 1.0F);
            EntityRenderDispatcher.INSTANCE.render(mc.player, 0.0D, 0.0D, 0.0D, 0, tick);

            GL11.glEnable(3042);
            GL11.glPopMatrix();
            Lighting.turnOff();
            GL11.glDisable(32826);
        } catch (Exception ignored) {
        }
    }

    public static float getX() {
        return Options.X.value;
    }

    public static float getY() {
        return Options.Y.value;
    }

    public static float getScale() {
        return Options.SCALE.value;
    }

    public static float getYawOffset() {
        return Options.YAW.value;
    }

    public static void init() {
        if(!init) {
            init = true;
            putDefaultOption();
            applyOptions(false);
        }
    }

    public static void putDefaultOption() {
        for(Options option : Options.values())
            option.value = option.defaultVal;
    }

    public static void applyOptions(boolean forceWrite) {
        if (forceWrite || !optionsFile.exists())
            writeOptions();

        try (FileInputStream in = new FileInputStream(optionsFile)) {
            prop.load(in);
            for(Options option : Options.values()) {
                try {
                    option.value = Float.parseFloat(prop.getProperty(option.name()));
                } catch (NumberFormatException e) {
                    option.value = option.defaultVal;
                }
            }
            enabled = prop.getProperty("ENABLED", "true").equals("true");
        } catch (Exception e) {
            error("Fail to apply option for paperDoll.cfg: " + e);
        }
    }

    public static void writeOptions() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(optionsFile))) {
            for(Options option : Options.values())
                writer.println(option.name() + "=" + option.value);
            writer.println("ENABLED=" + enabled);
        } catch (Exception e) {
            error("Fail to write option for paperDoll.cfg: " + e);
        }

    }

    public static void error(Object text) {
        if(stapiLoad)
            PaperDollStapi.LOGGER.error(text);
        else
            System.out.println(text);
    }

}
