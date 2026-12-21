package a;

import com.mojang.blaze3d.platform.InputConstants;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "SafeWalk",
   description = "Prevents you from falling off blocks",
   category = ModuleCategory.MOVEMENT
)
public class SafeWalkModule extends Module {
   public static boolean a(float paramFloat) {
      return !minecraft.level
         .getCollisions(minecraft.player, minecraft.player.getBoundingBox().move(0.0, -0.5, 0.0).inflate((double)(-paramFloat), 0.0, (double)(-paramFloat)))
         .iterator()
         .hasNext();
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         minecraft.options.keyShift.setDown(minecraft.player.onGround() && a(0.3F));
      }
   }

   @Override
   public void onDisable() {
      boolean localBoolean = InputConstants.isKeyDown(minecraft.getWindow(), minecraft.options.keyShift.getKey().getValue());
      minecraft.options.keyShift.setDown(localBoolean);
   }
}
