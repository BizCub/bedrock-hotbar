package io.github.bizcub.bedrockHotbar.mixin;

import io.github.bizcub.bedrockHotbar.config.Config;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphicsExtractor.class)
public abstract class RenderBottomOfTextureMixin {

    @Unique
    private static final Identifier bedrockHotbar$selection = Identifier.withDefaultNamespace("hud/hotbar_selection");

    @Shadow
    public abstract void blitSprite(GuiPipeline guiPipeline, Identifier location, int spriteWidth, int spriteHeight,
                                    int textureX, int textureY, int x, int y, int width, int height);

    @Inject(method = "blitSprite(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIII)V", at = @At("RETURN"))
    private void renderTexture(GuiPipeline guiPipeline, Identifier location, int x, int y, int width, int height, CallbackInfo ci) {
        if (bedrockHotbar$selection.equals(location) && Config.get().renderTexture()) {
            blitSprite(guiPipeline, location, width, height, 0, 0, x, y + height, width, 1);
        }
    }
}
