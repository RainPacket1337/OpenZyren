package tech.mixin;

import a.D__44;
import a.NavenClient;
import a.c2;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({MouseHandler.class})
public class MixinMouseHandler {
   @Inject(
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;set(Lcom/mojang/blaze3d/platform/InputConstants$Key;Z)V"
      )},
      method = {"onButton"}
   )
   private void onPress(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      D__44 var6 = new D__44(var3.button(), var4 == 0);
      NavenClient.b().c().a((c2)var6);
   }
}
