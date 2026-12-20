package a;

import net.minecraft.client.player.LocalPlayer;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "LegitKeepSprint",
   c = "Keeps sprint while attacking, with the legit 0.6x slowdown",
   d = ModuleCategory.COMBAT
)
public class LegitKeepSprintModule extends Module {
   private boolean m = true;

   @b
   public void a(cy__6379 var1) {
      this.m = true;
   }

   @b
   public void a(U__55 var1) {
      if (this.m() && b.player != null) {
         var1.a(true);
         if (this.m) {
            this.m = false;
            LocalPlayer var2 = b.player;
            var2.setDeltaMovement(var2.getDeltaMovement().multiply(0.6, 1.0, 0.6));
         } else {
            this.m = true;
         }
      }
   }
}
