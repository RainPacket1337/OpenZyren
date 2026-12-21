package tech.mixin;

import a.NavenClient;
import a.Event;
import a.UpdateFovEvent;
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
   private void hookFoV(CallbackInfoReturnable<Float> paramCallbackInfoReturnable) {
      Float localFloat = (Float)paramCallbackInfoReturnable.getReturnValue();
      UpdateFovEvent localUpdateFovEvent = new UpdateFovEvent(localFloat);
      NavenClient.getInstance().getEventBus().post((Event)localUpdateFovEvent);
      paramCallbackInfoReturnable.setReturnValue(localUpdateFovEvent.getFov());
   }
}
