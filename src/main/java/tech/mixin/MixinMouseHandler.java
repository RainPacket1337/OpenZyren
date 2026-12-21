package tech.mixin;

import a.MouseClickEvent;
import a.NavenClient;
import a.Event;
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
   private void onPress(long paramLong, MouseButtonInfo paramMouseButtonInfo, int paramInt, CallbackInfo paramCallbackInfo) {
      MouseClickEvent localMouseClickEvent = new MouseClickEvent(paramMouseButtonInfo.button(), paramInt == 0);
      NavenClient.getInstance().getEventBus().post((Event)localMouseClickEvent);
   }
}
