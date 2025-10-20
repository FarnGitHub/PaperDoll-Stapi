package farn.paperdoll.transform;

import farn.paperdoll.TextFieldWidgetAccessor;
import net.lenni0451.classtransform.annotations.CShadow;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.minecraft.src.GuiTextField;

@CTransformer(GuiTextField.class)
public class GuiTextFieldTransformer implements TextFieldWidgetAccessor {

    @CShadow
    private int yPos;

    @Override
    public int getY() {
        return yPos;
    }
}
