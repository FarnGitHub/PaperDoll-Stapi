package farn.paperdoll.modmenu.gui;

import farn.paperdoll.PaperDoll;
import farn.paperdoll.modmenu.Options;
import it.unimi.dsi.fastutil.ints.Int2ReferenceArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ReferenceMap;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.resource.language.TranslationStorage;
import org.lwjgl.input.Keyboard;

import java.util.function.Consumer;

public class PaperDollScreen extends Screen {
	private final Screen parent;
	private final Int2ReferenceArrayMap<FloatWidget> option2Widget = new Int2ReferenceArrayMap<>();

	public PaperDollScreen(Screen screen) {
		super();
		this.parent = screen;
	}

	@SuppressWarnings("unchecked")
	@Override
	public void init() {
		this.buttons.clear();
		for(Options option : Options.values()) {
			FloatWidget widget = new FloatWidget(this, this.width / 2 - 100, this.height / 4 - 48 + ((option.ordinal() + 1) * 30 + 15), option.value);
			option2Widget.put(option.ordinal(), widget);
		}
		this.buttons.add(new ButtonWidget(101, this.width / 2 - 100, this.height / 4 + 120, 100,20, paperDollEnabled()));
		this.buttons.add(new ButtonWidget(102, this.width / 2, this.height / 4 + 120, 100,20, PaperDoll.translate("reset","Reset")));
		this.buttons.add(new ButtonWidget(100, this.width / 2 - 100, this.height / 4 + 144, TranslationStorage.getInstance().get("gui.done")));
	}

	public void removed() {
		saveOptions(false);
		Keyboard.enableRepeatEvents(false);
	}

	protected void buttonClicked(ButtonWidget button) {
		switch (button.id) {
			case 100:
				this.minecraft.setScreen(this.parent);
				break;
			case 101:
				PaperDoll.enabled = !PaperDoll.enabled;
				button.text = paperDollEnabled();
				break;
			case 102:
				saveOptions(true);
		}
	}

	private void saveOptions(boolean reset) {
		eachOption(e -> {
			Options option = Options.values()[e.getIntKey()];
			if(reset)
				option.value = option.defaultVal;
			else
				option.value = e.getValue().getValue();
			e.getValue().setValue(option.value);
		});
		PaperDoll.readOptions(true);
	}

	protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
		super.mouseClicked(mouseX, mouseY, mouseButton);
		eachOption(e ->
				e.getValue().mouseClicked(mouseX, mouseY, mouseButton)
		);
	}

	protected void keyPressed(char chr, int key) {
		super.keyPressed(chr, key);
		eachOption(e ->
				e.getValue().keyPressed(chr, key)
		);
	}

	public void render(int mouseX, int mouseY, float tickDelta) {
		this.renderBackground();
		this.drawCenteredTextWithShadow(this.textRenderer, PaperDoll.translate("title","Paper Doll Config"), this.width / 2, 20, 16777215);
		super.render(mouseX, mouseY, tickDelta);
		eachOption(entry -> {
			Options option = Options.values()[entry.getIntKey()];
			this.drawTextWithShadow(this.textRenderer, PaperDoll.translate(option.langKey, option.displayName), this.width / 2 - 100, entry.getValue().y - 12, 16777215);
			entry.getValue().render();
		});
	}

	private void eachOption(Consumer<Int2ReferenceMap.Entry<FloatWidget>> consumer) {
		option2Widget.int2ReferenceEntrySet().fastForEach(consumer);
	}

	private String paperDollEnabled() {
		return PaperDoll.translate(
				PaperDoll.enabled ? "enabled.on" : "enabled.off",
				"Enabled: " + (PaperDoll.enabled ? "§aON" : "§cOFF")
		);
	}

}
