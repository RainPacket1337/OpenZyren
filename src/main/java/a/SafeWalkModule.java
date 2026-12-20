package a;

import com.mojang.blaze3d.platform.InputConstants;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "SafeWalk",
   c = "Prevents you from falling off blocks",
   d = ModuleCategory.MOVEMENT
)
public class SafeWalkModule extends Module {
   public static boolean a(float var0) {
      return !b.level
         .getCollisions(b.player, b.player.getBoundingBox().move(0.0, -0.5, 0.0).inflate((double)(-var0), 0.0, (double)(-var0)))
         .iterator()
         .hasNext();
   }

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         b.options.keyShift.setDown(b.player.onGround() && a(0.3F));
      }
   }

   @Override
   public void f() {
      boolean var1 = InputConstants.isKeyDown(b.getWindow(), b.options.keyShift.getKey().getValue());
      b.options.keyShift.setDown(var1);
   }
}
