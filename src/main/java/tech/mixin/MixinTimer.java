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
   private void beginRenderTickHook(long paramLong, boolean paramBoolean, CallbackInfoReturnable<Integer> paramCallbackInfoReturnable) {
      if (NavenClient.r != 1.0F) {
         this.realtimeDeltaTicks = (float)(paramLong - this.lastUiMs) / this.msPerTick;
         this.lastUiMs = paramLong;
         if (!paramBoolean) {
            paramCallbackInfoReturnable.setReturnValue(0);
         } else {
            this.deltaTicks = (float)(paramLong - this.lastMs) / this.msPerTick * NavenClient.r;
            this.lastMs = paramLong;
            this.deltaTickResidual = this.deltaTickResidual + this.deltaTicks;
            int localInt = (int)this.deltaTickResidual;
            this.deltaTickResidual -= (float)localInt;
            paramCallbackInfoReturnable.setReturnValue(localInt);
         }
      }
   }
}
