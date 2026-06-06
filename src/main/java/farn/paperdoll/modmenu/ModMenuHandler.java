package farn.paperdoll.modmenu;

import farn.paperdoll.modmenu.gui.PaperDollScreen;
import net.danygames2014.modmenu.api.ConfigScreenFactory;
import net.danygames2014.modmenu.api.ModMenuApi;

public class ModMenuHandler implements ModMenuApi {

	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return PaperDollScreen::new;
	}

}
