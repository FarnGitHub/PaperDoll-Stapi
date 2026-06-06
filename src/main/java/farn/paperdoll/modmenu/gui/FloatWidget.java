package farn.paperdoll.modmenu.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;

public class FloatWidget extends TextFieldWidget {
    final float defaultValue;

    public FloatWidget(Screen parent, int x, int y, float defaultValue) {
        super(parent, Minecraft.INSTANCE.textRenderer, x, y, 200, 15, "" + defaultValue);
        this.defaultValue = defaultValue;
    }

    public void keyPressed(char character, int keyCode) {
        if (this.enabled && this.focused) {
            if (character == '\t') {
                this.parent.handleTab();
            }

            if (character == 22) {
                String copied = Screen.getClipboard();
                if (copied == null) {
                    copied = "";
                }

                int copiedLength = 32 - this.text.length();
                if (copiedLength > copied.length()) {
                    copiedLength = copied.length();
                }

                if (copiedLength > 0) {
                    this.text = this.text + copied.substring(0, copiedLength);
                }
            }

            if (keyCode == 14 && !this.text.isEmpty()) {
                this.text = this.text.substring(0, this.text.length() - 1);
            }

            if ("0123456789.".indexOf(character) >= 0 && (this.text.length() < this.maxLength || this.maxLength == 0)) {
                this.text = this.text + character;
            }

        }
    }

    public float getValue() {
        try {
            return Float.parseFloat(this.getText());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public void setValue(float value) {
        this.setText(String.valueOf(value));
    }
}
