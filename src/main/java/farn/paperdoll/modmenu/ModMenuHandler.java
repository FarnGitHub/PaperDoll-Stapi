package farn.paperdoll.modmenu;

import io.github.prospector.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.screen.Screen;

import java.util.function.Function;

public class ModMenuHandler implements ModMenuApi {

	public Function<Screen, ? extends Screen> getConfigScreenFactory() {
		return screen -> getConfig(screen);
	}


	@Override
	public String getModId() {
		return "paper_doll";
	}

	private Screen getConfig(Screen parent) {
		return new GuiPaperDoll(parent);
	}
}
