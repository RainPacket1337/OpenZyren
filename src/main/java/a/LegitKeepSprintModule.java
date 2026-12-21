package a;

import net.minecraft.client.player.LocalPlayer;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "LegitKeepSprint",
   description = "Keeps sprint while attacking, with the legit 0.6x slowdown",
   category = ModuleCategory.COMBAT
)
public class LegitKeepSprintModule extends Module {
   private boolean m = true;

   @Subscribe
   public void onPlayerTick(PlayerTickEvent paramPlayerTickEvent) {
      this.m = true;
   }

   @Subscribe
   public void onAttackMotion(AttackMotionEvent paramAttackMotionEvent) {
      if (this.isEnabled() && minecraft.player != null) {
         paramAttackMotionEvent.setCancelled(true);
         if (this.m) {
            this.m = false;
            LocalPlayer localLocalPlayer = minecraft.player;
            localLocalPlayer.setDeltaMovement(localLocalPlayer.getDeltaMovement().multiply(0.6, 1.0, 0.6));
         } else {
            this.m = true;
         }
      }
   }
}
