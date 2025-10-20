package farn.paperdoll;

import net.minecraft.client.Minecraft;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.KeyBinding;
import net.minecraft.src.RenderHelper;
import net.minecraft.src.RenderManager;
import org.lwjgl.input.Keyboard;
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
    public static final File optionsFile = new File(Minecraft.getMinecraftDir(), "paperDoll.cfg");
    public static final KeyBinding optionKey = new KeyBinding("Paper Doll Config", Keyboard.KEY_N);
    public static boolean hasJarModAgent = false;

    public static void renderPaperDoll(float tick, EntityPlayer player) {
        if(player == null) return;
        try {
            GL11.glEnable(3042);
            GL11.glEnable(GL11.GL_COLOR_MATERIAL);
            GL11.glPushMatrix();
            GL11.glTranslatef(getX(), getY(), -500.0F);
            GL11.glScalef(-getScale(), getScale(), getScale());
            GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
            GL11.glRotatef(player.rotationYaw + getYawOffset(), 0.0F, 1.0F, 0.0F);

            GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
            RenderHelper.enableStandardItemLighting();
            GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);

            GL11.glTranslatef(0.0F, player.yOffset, 0.0F);
            GL11.glColor3f(1.0F, 1.0F, 1.0F);
            RenderManager.instance.renderEntityWithPosYaw(player, 0.0D, 0.0D, 0.0D, 0, 1.0F);

            GL11.glEnable(3042);
            GL11.glPopMatrix();
            RenderHelper.disableStandardItemLighting();
            GL11.glDisable(32826);
        } catch (Exception e) {
        }
    }

    public static void putDefaultOption() {
        optionsMap.put("x", 50.0F);
        optionsMap.put("y", 320.0F);
        optionsMap.put("scale", 80.0F);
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
            System.out.println("paperDoll.cfg");
            e.printStackTrace();
        }
    }

    public static void writeOptions() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(optionsFile))) {
            for (Map.Entry<String, Float> entry : optionsMap.entrySet()) {
                writer.println(entry.getKey() + "=" + entry.getValue());
            }
        } catch (Exception e) {
            System.out.println("Failed to save AlphaWorldGen cfg");
            e.printStackTrace();
        }

    }

    public static float getX() {
        return optionsMap.getOrDefault("x", 50.0F);
    }

    public static float getY() {
        return optionsMap.getOrDefault("y",320.0F);
    }

    public static float getScale() {
        return optionsMap.getOrDefault("scale",80.0F);
    }

    public static float getYawOffset() {
        return optionsMap.getOrDefault("yaw",5.0F);
    }

    static {
        try {
            hasJarModAgent = Class.forName("xyz.wagyourtail.unimined.jarmodagent.JarModAgent") != null;
        } catch (ClassNotFoundException e) {
            hasJarModAgent = false;
        }
        putDefaultOption();
        optionsMapName.put("x", "X Position");
        optionsMapName.put("y", "Y Position");
        optionsMapName.put("scale", "Scale");
        optionsMapName.put("yaw", "Yaw Offset");
        applyOptions(false);
    }
}
