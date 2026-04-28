package pl.jepson.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.client.Minecraft;

import pl.jepson.client.MiningOverlayRenderer;

@Mixin(DebugRenderer.class)
public abstract class DebugRendererMixin {
    @Shadow List<DebugRenderer.SimpleDebugRenderer> renderers;

    @Inject(method = "refreshRendererList",
            at = @At(value = "TAIL"))
    public void refreshRendererList(CallbackInfo ci) {
        if (Minecraft.getInstance().debugEntries.isCurrentlyEnabled(DebugScreenEntriesAccessor.MINING_OVERLAY())) {
            this.renderers.add(new MiningOverlayRenderer(Minecraft.getInstance()));
        }
    }
}
