package farn.paperdoll;

import farn.paperdoll.modmenu.Options;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.platform.Lighting;
import net.minecraft.client.resource.language.TranslationStorage;
import net.minecraft.client.util.ScreenScaler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Properties;


public class PaperDoll implements ClientModInitializer {

    public static final Properties prop = new Properties();
    public static final File optionsFile = new File(FabricLoader.getInstance().getConfigDir().toFile(), "paper_doll.properties");
    public static Logger LOGGER = LogManager.getLogger("Paper Doll");

    public static boolean enabled = true;
    public static boolean stapiLoad = FabricLoader.getInstance().isModLoaded("stationapi");

    public static void render() {
        if(!enabled || Minecraft.INSTANCE.player == null) return;
        Minecraft mc = Minecraft.INSTANCE;
        ScreenScaler scaler = new ScreenScaler(mc.options, mc.displayWidth, mc.displayHeight);
        float newScale = scale() * scaler.getScaledWidth();
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_COLOR_MATERIAL);
        GL11.glPushMatrix();
        GL11.glTranslatef(x() * scaler.getScaledWidth(), y() * scaler.getScaledHeight(), 50.0F);
        GL11.glScalef(-newScale, newScale, newScale);
        GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
        GL11.glRotatef(mc.player.yaw + yaw(), 0.0F, 1.0F, 0.0F);

        GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
        Lighting.turnOn();
        GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);

        GL11.glTranslatef(0.0F, mc.player.standingEyeHeight, 0.0F);
        GL11.glColor3f(1.0F, 1.0F, 1.0F);
        try {
            EntityRenderDispatcher.INSTANCE.render(
                    mc.player,
                    0.0D, 0.0D, 0.0D,
                    0, 1.0F
            );
        } catch (Exception ignored) {
        }
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glPopMatrix();
        Lighting.turnOff();
        GL11.glDisable(GL12.GL_RESCALE_NORMAL);
    }

    public static float x() {
        return Options.X.value;
    }

    public static float y() {
        return Options.Y.value;
    }

    public static float scale() {
        return Options.SCALE.value;
    }

    public static float yaw() {
        return Options.YAW.value;
    }

    public static void readOptions(boolean forceWrite) {
        if (forceWrite || !optionsFile.exists())
            writeOptions();

        try (FileInputStream in = new FileInputStream(optionsFile)) {
            prop.load(in);
            for(Options option : Options.values()) {
                try {
                    option.value = Float.parseFloat(prop.getProperty(option.name()));
                } catch (NumberFormatException e) {
                    LOGGER.warn("Unable to parse value for {}", option.displayName);
                    option.value = option.defaultVal;
                }
            }
            enabled = prop.getProperty("ENABLED", "true").equals("true");
        } catch (Exception e) {
            LOGGER.error("Fail to apply option for paperDoll.cfg: {}", e);
        }
    }

    public static void writeOptions() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(optionsFile))) {
            for(Options option : Options.values())
                writer.println(option.name() + "=" + option.value);
            writer.println("ENABLED=" + enabled);
        } catch (Exception e) {
            LOGGER.error("Fail to write option for paperDoll.cfg: {}", e);
        }

    }

    public static String translate(String key, String defName) {
        return stapiLoad ?
                TranslationStorage.getInstance().get("paper_doll." + key) : defName;
    }

    @Override
    public void onInitializeClient() {
        readOptions(false);
    }
}
