package tech.mixin;

import a.NavenClient;
import a.O__4f;
import a.c2;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KeyboardHandler.class})
public class MixinKeyboardHandler {
   @Inject(
      at = {@At("HEAD")},
      method = {"keyPress"}
   )
   private void onKeyPress(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      int var6 = var4.key();
      if (var6 != -1 && NavenClient.b() != null && NavenClient.b().c() != null) {
         NavenClient.b().c().a((c2)(new O__4f(var6, var3 != 0)));
      }
   }
}
