package farn.paperdoll;

import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiTextField;
import org.lwjgl.input.Keyboard;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class GuiPaperDoll extends GuiScreen {
	private GuiScreen parent;
	private Map<String, GuiTextField> fieldWidgetMap = new HashMap<>();

	public GuiPaperDoll(GuiScreen screen) {
		super();
		this.parent = screen;
	}

	@Override
	public void initGui() {
		this.controlList.clear();
		int buttonsId = 0;
		for (Map.Entry<String, Float> entry : PaperDoll.optionsMap.entrySet()) {
			++buttonsId;
			GuiTextField textFieldWidget = new GuiTextField(this, this.fontRenderer, this.width / 2 - 100, this.height / 4 - 48 + (buttonsId * 30), 200, 15, entry.getValue().toString());
			fieldWidgetMap.put(entry.getKey(), textFieldWidget);
		}
		if(PaperDoll.hasJarModAgent) {
			this.controlList.add(new GuiButton(101, this.width / 2 - 100, this.height / 4 + 120, 100,20, "Save"));
			this.controlList.add(new GuiButton(102, this.width / 2, this.height / 4 + 120, 100,20, "Reset"));
		}
		this.controlList.add(new GuiButton(100, this.width / 2 - 100, this.height / 4 + 144, "Done"));
	}

	public void onGuiClosed() {
		Keyboard.enableRepeatEvents(false);
	}

	protected void actionPerformed(GuiButton button) {
		if (button.id == 101) {
			saveOptions();
		} else if(button.id == 102) {
			PaperDoll.putDefaultOption();
			PaperDoll.applyOptions(true);
			this.mc.displayGuiScreen(this);
		} else if(button.id == 100){
			saveOptions();
			this.mc.displayGuiScreen(this.parent);
		}
	}

	private void saveOptions() {
		for (Map.Entry<String, GuiTextField> entry : fieldWidgetMap.entrySet()) {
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
		for (Map.Entry<String, GuiTextField> entry : fieldWidgetMap.entrySet()) {
			entry.getValue().mouseClicked(mouseX, mouseY, mouseButton);
		}
	}

	protected void keyTyped(char chr, int key) {
		super.keyTyped(chr, key);
		for (Map.Entry<String, GuiTextField> entry : fieldWidgetMap.entrySet()) {
			if (entry.getValue().isFocused) {
				entry.getValue().textboxKeyTyped(chr, key);
			}
		}
	}

	public void drawScreen(int mouseX, int mouseY, float tickDelta) {
		this.drawDefaultBackground();
		this.drawCenteredString(this.fontRenderer, "Paper Doll Config", this.width / 2, 20, 16777215);
		super.drawScreen(mouseX, mouseY, tickDelta);
		if(PaperDoll.hasJarModAgent) {
			for (Map.Entry<String, GuiTextField> entry : fieldWidgetMap.entrySet()) {
				String theKey = PaperDoll.optionsMapName.get(entry.getKey());
				if(!isValidText(entry.getValue().getText())) {
					theKey = PaperDoll.optionsMapName.get(entry.getKey()) + " §4(INVALID INPUT)";
				}
				this.drawString(this.fontRenderer, theKey, this.width / 2 - 100, ((TextFieldWidgetAccessor)entry.getValue()).getY() - 12, 16777215);
				entry.getValue().drawTextBox();
			}
		} else {
			this.drawCenteredString(this.fontRenderer, "§4JARMODAGENT NOT FOUND", this.width / 2, this.height / 2, 16777215);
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
