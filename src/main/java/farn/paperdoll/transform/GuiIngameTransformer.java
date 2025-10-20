package farn.paperdoll.transform;

import farn.paperdoll.PaperDoll;
import net.lenni0451.classtransform.InjectionCallback;
import net.lenni0451.classtransform.annotations.CShadow;
import net.lenni0451.classtransform.annotations.CTarget;
import net.lenni0451.classtransform.annotations.CTransformer;
import net.lenni0451.classtransform.annotations.injection.CInject;
import net.minecraft.client.Minecraft;
import net.minecraft.src.GuiIngame;

@CTransformer(GuiIngame.class)
public class GuiIngameTransformer {

    @CShadow
    private Minecraft mc;

    @CInject(method="renderGameOverlay", target = @CTarget("TAIL"))
    public void paperdoll_renderGameOverlay(float f, boolean bl, int i, int j, InjectionCallback callback) {
        PaperDoll.renderPaperDoll(f, mc.thePlayer);
    }
}
