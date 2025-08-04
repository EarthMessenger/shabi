package xyz.earthmessenger.shabi.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.earthmessenger.shabi.Shabi;

@Mixin(MinecraftClient.class)
public class onDoAttack {
    @Inject(at = @At("TAIL"), method = "doAttack")
    private void LogAttack(CallbackInfoReturnable<Boolean> cir) {
        Shabi.getFeatureManager().onDoAttack();
    }
}
