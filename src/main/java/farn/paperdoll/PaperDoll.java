package farn.paperdoll;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.platform.Lighting;
import net.minecraft.client.util.ScreenScaler;
import net.minecraft.entity.player.PlayerEntity;
import org.lwjgl.opengl.GL11;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;


public class PaperDoll {

    public static Map<String, Float> optionsMap = new HashMap<>();
    public static Map<String, String> optionsMapName = new HashMap<>();
    public static final Properties prop = new Properties();
    public static final File optionsFile = new File(Minecraft.getRunDirectory(), "paperDoll.cfg");

    public static boolean init = false;
    public static boolean stapiLoad = false;

    public static void renderPaperDoll(float tick, Minecraft mc) {
        if(mc.player == null) return;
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
        } catch (Exception e) {
        }
    }

    public static float getX() {
        return optionsMap.getOrDefault("x", 0.2F);
    }

    public static float getY() {
        return optionsMap.getOrDefault("y",1.3F);
    }

    public static float getScale() {
        return optionsMap.getOrDefault("scale",0.15F);
    }

    public static float getYawOffset() {
        return optionsMap.getOrDefault("yaw",5.0F);
    }

    public static void init() {
        if(!init) {
            init = true;
            putDefaultOption();
            optionsMapName.put("x", "X Offset");
            optionsMapName.put("y", "Y Offset");
            optionsMapName.put("scale", "Scale Offset");
            optionsMapName.put("yaw", "Yaw Offset");
            applyOptions(false);
        }
    }

    public static void putDefaultOption() {
        optionsMap.put("x", 0.2F);
        optionsMap.put("y", 1.3F);
        optionsMap.put("scale", 0.15F);
        optionsMap.put("yaw", 5.0F);
    }

    public static void applyOptions(boolean forceWrite) {
        if (!optionsFile.exists() || forceWrite) {
            writeOptions();
        }

        try (FileInputStream in = new FileInputStream(optionsFile)) {
            prop.load(in);
            for (String key : optionsMap.keySet()) {
                String value = prop.getProperty(key, String.valueOf(optionsMap.get(key)));
                optionsMap.put(key, Float.valueOf(value));
            }
        } catch (Exception e) {
            logInfo("Fail to apply effect for paperDoll.cfg");
            e.printStackTrace();
        }
    }

    public static void writeOptions() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(optionsFile))) {
            for (Map.Entry<String, Float> entry : optionsMap.entrySet()) {
                writer.println(entry.getKey() + "=" + entry.getValue());
            }
        } catch (Exception e) {
            logInfo("Failed to write paperDoll.cfg");
            e.printStackTrace();
        }

    }

    public static void logInfo(String text) {
        if(stapiLoad) {
            PaperDollLogger.LOGGER.info(text);
        } else {
            System.out.println(text);
        }
    }

}
