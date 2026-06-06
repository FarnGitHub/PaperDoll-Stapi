package farn.paperdoll.modmenu.gui;

import farn.paperdoll.PaperDoll;
import farn.paperdoll.modmenu.Options;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;

public class FloatWidget extends TextFieldWidget {
    public final Options option;

    public FloatWidget(Screen parent, int x, int y, Options option) {
        super(parent, Minecraft.INSTANCE.textRenderer, x, y, 200, 15, "" + option.value);
        this.option = option;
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

            if ("0123456789.".indexOf(character) >= 0 &&
               (this.text.length() < this.maxLength || this.maxLength == 0))
            {
                this.text = this.text + character;
            }

        }
    }

    public void render() {
        Minecraft.INSTANCE.textRenderer.drawWithShadow(
                PaperDoll.translate(option.key, option.displayName),
                this.x, this.y - 12, 16777215
        );
        super.render();
    }

    public float getValue() {
        try {
            return Float.parseFloat(this.getText());
        } catch (NumberFormatException e) {
            return option.value;
        }
    }

    public void setValue(float value) {
        this.setText(String.valueOf(value));
    }
}
