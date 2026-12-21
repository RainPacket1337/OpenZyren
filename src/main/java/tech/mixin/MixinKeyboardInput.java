package tech.mixin;

import a.NavenClient;
import a.Event;
import a.MoveInputEvent;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KeyboardInput.class})
public class MixinKeyboardInput extends ClientInput {
   @Inject(
      at = {@At("TAIL")},
      method = {"tick"}
   )
   private void onTickTail(CallbackInfo paramCallbackInfo) {
      Input localInput = this.keyPresses;
      float localFloat = localInput.forward() == localInput.backward() ? 0.0F : (localInput.forward() ? 1.0F : -1.0F);
      float localFloat2 = localInput.left() == localInput.right() ? 0.0F : (localInput.left() ? 1.0F : -1.0F);
      MoveInputEvent localMoveInputEvent = new MoveInputEvent(localFloat, localFloat2, localInput.jump(), localInput.shift(), 0.3);
      NavenClient.getInstance().getEventBus().post((Event)localMoveInputEvent);
      localFloat = localMoveInputEvent.getForward();
      localFloat2 = localMoveInputEvent.getStrafe();
      this.keyPresses = new Input(localFloat > 0.0F, localFloat < 0.0F, localFloat2 > 0.0F, localFloat2 < 0.0F, localMoveInputEvent.isJumping(), localMoveInputEvent.isSneaking(), localInput.sprint());
      this.moveVector = new Vec2(localFloat2, localFloat);
   }
}
