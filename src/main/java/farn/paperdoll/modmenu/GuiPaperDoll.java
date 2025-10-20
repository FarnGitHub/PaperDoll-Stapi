package farn.paperdoll.modmenu;

import farn.paperdoll.PaperDoll;
import farn.paperdoll.mixin.TextFieldWidgetAccessor;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.options.GameOptions;
import org.lwjgl.input.Keyboard;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class GuiPaperDoll extends Screen {
	private Screen parent;
	private Map<String, TextFieldWidget> fieldWidgetMap = new HashMap<>();

	public GuiPaperDoll(Screen screen) {
		super();
		this.parent = screen;
	}

	@Override
	public void init() {
		this.buttons.clear();
		int buttonsId = 0;
		for (Map.Entry<String, Float> entry : PaperDoll.optionsMap.entrySet()) {
			++buttonsId;
			TextFieldWidget textFieldWidget = new TextFieldWidget(this, this.textRenderer, this.width / 2 - 100, this.height / 4 - 48 + (buttonsId * 30), 200, 15, entry.getValue().toString());
			fieldWidgetMap.put(entry.getKey(), textFieldWidget);
		}
		this.buttons.add(new ButtonWidget(101, this.width / 2 - 100, this.height / 4 + 120, 100,20, "Save"));
		this.buttons.add(new ButtonWidget(102, this.width / 2, this.height / 4 + 120, 100,20, "Reset"));
		this.buttons.add(new ButtonWidget(100, this.width / 2 - 100, this.height / 4 + 144, "Done"));
	}

	public void removed() {
		Keyboard.enableRepeatEvents(false);
	}

	protected void buttonClicked(ButtonWidget button) {
		if (button.id == 101) {
			saveOptions();
		} else if(button.id == 102) {
			PaperDoll.putDefaultOption();
			PaperDoll.applyOptions(true);
			this.minecraft.openScreen(this);
		} else if(button.id == 100){
			saveOptions();
			this.minecraft.openScreen(this.parent);
		}
	}

	private void saveOptions() {
		for (Map.Entry<String, TextFieldWidget> entry : fieldWidgetMap.entrySet()) {
			if (PaperDoll.optionsMap.containsKey(entry.getKey())) {
				try {
					PaperDoll.optionsMap.put(entry.getKey(), Float.parseFloat(entry.getValue().getText()));
				} catch (NumberFormatException e) {
				}
			}
		}
		PaperDoll.applyOptions(true);
	}

	protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
		super.mouseClicked(mouseX, mouseY, mouseButton);
		for (Map.Entry<String, TextFieldWidget> entry : fieldWidgetMap.entrySet()) {
			entry.getValue().mouseClicked(mouseX, mouseY, mouseButton);
		}
	}

	protected void keyPressed(char chr, int key) {
		super.keyPressed(chr, key);
		for (Map.Entry<String, TextFieldWidget> entry : fieldWidgetMap.entrySet()) {
			if (entry.getValue().focused) {
				entry.getValue().keyPressed(chr, key);
			}
		}
	}

	public void render(int mouseX, int mouseY, float tickDelta) {
		this.renderBackground();
		this.drawCenteredString(this.textRenderer, "Paper Doll Config", this.width / 2, 20, 16777215);
		super.render(mouseX, mouseY, tickDelta);
		for (Map.Entry<String, TextFieldWidget> entry : fieldWidgetMap.entrySet()) {
			String theKey = PaperDoll.optionsMapName.get(entry.getKey());
			if(!isValidText(entry.getValue().getText())) {
				theKey = PaperDoll.optionsMapName.get(entry.getKey()) + " §4(INVALID INPUT)";
			}
			this.drawString(this.textRenderer, theKey, this.width / 2 - 100, ((TextFieldWidgetAccessor)entry.getValue()).getY() - 12, 16777215);
			entry.getValue().render();
		}
	}

	private boolean isValidText(String string) {
		try {
			if(string == null || string.isEmpty()) return false;
			Float.parseFloat(string);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

}
