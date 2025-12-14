package farn.paperdoll.mixin;

import farn.paperdoll.PaperDoll;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class IngameGuiMixin {

    @Shadow
    private Minecraft minecraft;

    @Inject(method="render", at = @At("TAIL"))
    public void paperdoll_afterUiRender(float tick, boolean screenOpen, int mouseX, int mouseY, CallbackInfo ci) {
        PaperDoll.renderPaperDoll(tick, minecraft);
    }

    @Inject(method="<clinit>", at = @At("TAIL"))
    private static void paperdoll_staticInit(CallbackInfo ci) {
        PaperDoll.init();
    }
}
