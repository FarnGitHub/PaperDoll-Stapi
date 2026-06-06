package farn.paperdoll.modmenu.gui;

import farn.paperdoll.PaperDoll;
import farn.paperdoll.modmenu.Options;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.resource.language.TranslationStorage;
import org.lwjgl.input.Keyboard;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PaperDollScreen extends Screen {
	private final Screen parent;
	private final List<FloatWidget> widgetList = new ArrayList<>();

	public PaperDollScreen(Screen screen) {
		super();
		this.parent = screen;
	}

	@SuppressWarnings("unchecked")
	@Override
	public void init() {
		this.buttons.clear();
		for(Options option : Options.values()) {
			int widgetOffset = (option.ordinal() + 1) * 30 + 15;
			FloatWidget widget = new FloatWidget(
					this,
					this.width / 2 - 100,
					this.height / 4 - 48 + widgetOffset,
					option
			);
			widgetList.add(widget);
		}
		int centerX = this.width / 2;
		int centerY = this.height / 4 + 120;
		this.buttons.add(new ButtonWidget(
				101, centerX - 100, centerY, 100,20,
				paperDollEnabled())
		);
		this.buttons.add(new ButtonWidget(
				102,
				centerX, centerY, 100,20,
				PaperDoll.translate("reset","Reset"))
		);
		this.buttons.add(new ButtonWidget(
				100,
				centerX - 100, centerY + 22,
				TranslationStorage.getInstance().get("gui.done"))
		);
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
		eachWidget(widget -> {
			Options option = widget.option;
			option.value = reset ? option.defaultVal : widget.getValue();
			widget.setValue(option.value);
		});
		PaperDoll.readOptions(true);
	}

	protected void mouseClicked(int x, int y, int mb) {
		super.mouseClicked(x, y, mb);
		eachWidget(widget -> widget.mouseClicked(x, y, mb));
	}

	protected void keyPressed(char chr, int key) {
		super.keyPressed(chr, key);
		eachWidget(widget -> widget.keyPressed(chr, key));
	}

	public void render(int x, int y, float tick) {
		this.renderBackground();
		this.drawCenteredTextWithShadow(
				this.textRenderer,
				PaperDoll.translate("title","Paper Doll Config"),
				this.width / 2,
				20,
				16777215
		);
		super.render(x, y, tick);
		eachWidget(FloatWidget::render);
	}

	private void eachWidget(Consumer<FloatWidget> consumer) {
		widgetList.forEach(consumer);
	}

	private String paperDollEnabled() {
		return PaperDoll.translate(
				PaperDoll.enabled ? "enabled.on" : "enabled.off",
				"Enabled: " + (PaperDoll.enabled ? "§aON" : "§cOFF")
		);
	}

}
