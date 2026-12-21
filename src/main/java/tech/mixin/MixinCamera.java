package tech.mixin;

import a.NavenClient;
import a.ViewClipModule;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Camera.class})
public class MixinCamera {
   @Inject(
      at = {@At("HEAD")},
      method = {"getMaxZoom"},
      cancellable = true
   )
   private void getMaxZoom(float paramFloat, CallbackInfoReturnable<Float> paramCallbackInfoReturnable) {
      if (NavenClient.getInstance() != null && NavenClient.getInstance().getModuleManager() != null) {
         ViewClipModule localViewClipModule = (ViewClipModule)NavenClient.getInstance().getModuleManager().getModule(ViewClipModule.class);
         if (localViewClipModule.isEnabled()) {
            paramCallbackInfoReturnable.setReturnValue((float)((double)paramFloat * (double)localViewClipModule.settingScale.getValue() * (double)localViewClipModule.animation.c / 100.0));
            paramCallbackInfoReturnable.cancel();
         }
      }
   }
}
