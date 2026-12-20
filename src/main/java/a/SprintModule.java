package a;

import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Sprint",
   c = "Automatically sprints",
   d = ModuleCategory.MOVEMENT
)
public class SprintModule extends Module {
   @b
   public void a(cy__6379 var1) {
      if (b.player != null && !b4.a()) {
         if (!b.player.isUsingItem()) {
            ScaffoldModule var2 = (ScaffoldModule)NavenClient.b().h().a(ScaffoldModule.class);
            if (var2 != null && var2.m() && var2.r.b("Telly") && !var2.G.l()) {
               b.options.keySprint.setDown(false);
               b.player.setSprinting(false);
            } else if (CriticalModule.y) {
               b.options.keySprint.setDown(false);
            } else {
               InventoryManagerModule var3 = (InventoryManagerModule)NavenClient.b().h().a(InventoryManagerModule.class);
               if (!var3.x()) {
                  if (NavenClient.b().h().a(StuckModule.class).m()) {
                     b.options.keySprint.setDown(false);
                     b.player.setSprinting(false);
                  } else {
                     b.options.toggleSprint().set(false);
                     b.options.keySprint.setDown(true);
                     if (b.player.input.getMoveVector().y != 0.0F) {
                        b.player.setSprinting(true);
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void f() {
      b.options.keySprint.setDown(false);
   }
}
