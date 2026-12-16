package makamys.coretweaks.mixin.tweak.synctweak;

import net.minecraft.client.Minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Minecraft.class)
abstract class MixinMinecraft {

    @Redirect(
        method = "runGameLoop()V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;isFramerateLimitBelowMax()Z"))
    public boolean redirectIsFramelimitBelowMax(Minecraft minecraft) {
        return false;
    }

}
