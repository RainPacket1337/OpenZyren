package a;

import tech.mixin.accessors.LivingEntityAccessor;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "NoJumpDelay",
   description = "Removes the delay when jumping",
   category = ModuleCategory.MOVEMENT
)
public class NoJumpDelayModule extends Module {
   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         ((LivingEntityAccessor)minecraft.player).setNoJumpDelay(0);
      }
   }
}
