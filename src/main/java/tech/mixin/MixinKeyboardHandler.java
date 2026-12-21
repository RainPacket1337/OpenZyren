package tech.mixin;

import a.NavenClient;
import a.ClientKeyEvent;
import a.Event;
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
   private void onKeyPress(long paramLong, int paramInt, KeyEvent paramKeyEvent, CallbackInfo paramCallbackInfo) {
      int localInt = paramKeyEvent.key();
      if (localInt != -1 && NavenClient.getInstance() != null && NavenClient.getInstance().getEventBus() != null) {
         NavenClient.getInstance().getEventBus().post((Event)(new ClientKeyEvent(localInt, paramInt != 0)));
      }
   }
}
