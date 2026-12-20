package tech.mixin;

import a.NavenClient;
import a.c2;
import a.cs__6373;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractClientPlayer.class})
public abstract class MixinAbstractClientPlayer {
   @Inject(
      method = {"getFieldOfViewModifier"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void hookFoV(CallbackInfoReturnable<Float> var1) {
      Float var2 = (Float)var1.getReturnValue();
      cs__6373 var3 = new cs__6373(var2);
      NavenClient.b().c().a((c2)var3);
      var1.setReturnValue(var3.a());
   }
}
