package io.github.bizcub.bedrockHotbar.neoforge.mixin;

import io.github.bizcub.bedrockHotbar.Main;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "squeek.appleskin.client.HUDOverlayHandler$Overlay", remap = false)
public class AppleskinCompat {

    @Redirect(method = "render(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;guiHeight()I"), require = 0)
    private int onRender(GuiGraphicsExtractor instance) {
        return Main.operation(instance.guiHeight());
    }
}
