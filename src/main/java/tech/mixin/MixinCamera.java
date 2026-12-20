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
   private void getMaxZoom(float var1, CallbackInfoReturnable<Float> var2) {
      if (NavenClient.b() != null && NavenClient.b().h() != null) {
         ViewClipModule var3 = (ViewClipModule)NavenClient.b().h().a(ViewClipModule.class);
         if (var3.m()) {
            var2.setReturnValue((float)((double)var1 * (double)var3.m.p() * (double)var3.q.c / 100.0));
            var2.cancel();
         }
      }
   }
}
