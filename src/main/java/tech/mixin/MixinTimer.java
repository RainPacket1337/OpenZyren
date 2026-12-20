package tech.mixin;

import a.NavenClient;
import net.minecraft.client.DeltaTracker.Timer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Timer.class})
public class MixinTimer {
   @Shadow
   private float deltaTicks;
   @Shadow
   private float deltaTickResidual;
   @Shadow
   private long lastMs;
   @Shadow
   private long lastUiMs;
   @Shadow
   private float realtimeDeltaTicks;
   @Final
   @Shadow
   private float msPerTick;

   @Inject(
      method = {"advanceTime"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void beginRenderTickHook(long var1, boolean var3, CallbackInfoReturnable<Integer> var4) {
      if (NavenClient.r != 1.0F) {
         this.realtimeDeltaTicks = (float)(var1 - this.lastUiMs) / this.msPerTick;
         this.lastUiMs = var1;
         if (!var3) {
            var4.setReturnValue(0);
         } else {
            this.deltaTicks = (float)(var1 - this.lastMs) / this.msPerTick * NavenClient.r;
            this.lastMs = var1;
            this.deltaTickResidual = this.deltaTickResidual + this.deltaTicks;
            int var5 = (int)this.deltaTickResidual;
            this.deltaTickResidual -= (float)var5;
            var4.setReturnValue(var5);
         }
      }
   }
}
