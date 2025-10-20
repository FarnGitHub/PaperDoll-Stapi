package net.minecraft.src;

import farn.paperdoll.GuiPaperDoll;
import farn.paperdoll.PaperDoll;
import org.lwjgl.input.Keyboard;

@SuppressWarnings("unused")
public class mod_PaperDoll extends BaseMod {

    @Override
    public String Version() {
        return "1.0.0";
    }

    /* Mod Menu Information */

    public String Name() {
        return "Paper Doll";
    }

    public String Description() {
        return "Render a player entity on the screen";
    }

    public String Icon() {
        return "/farn/paperdoll/icon.png";
    }

    public void KeyboardEvent(KeyBinding event) {
        if (event.keyCode == PaperDoll.optionKey.keyCode && ModLoader.getMinecraftInstance().currentScreen == null) {
            ModLoader.getMinecraftInstance().displayGuiScreen(new GuiPaperDoll(null));
        }
    }

    public mod_PaperDoll() {
        ModLoader.RegisterKey(this, PaperDoll.optionKey, false);
    }
}
