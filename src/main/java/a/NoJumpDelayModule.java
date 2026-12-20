package a;

import tech.mixin.accessors.LivingEntityAccessor;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "NoJumpDelay",
   c = "Removes the delay when jumping",
   d = ModuleCategory.MOVEMENT
)
public class NoJumpDelayModule extends Module {
   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         ((LivingEntityAccessor)b.player).setNoJumpDelay(0);
      }
   }
}
