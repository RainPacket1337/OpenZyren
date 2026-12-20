package a;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "FastWeb",
   d = ModuleCategory.MOVEMENT,
   c = "Allows you to walk faster on cobwebs"
)
public class FastWebModule extends Module {
   private int m = 0;
   private int o = 0;

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.POST && this.m < b.player.tickCount) {
         this.o = 0;
      }
   }

   @b
   public void a(cz__637a var1) {
      if (this.o > 1) {
         var1.a(false);
      }
   }

   @b
   public void a(S__53 var1) {
      if (var1.c().getBlock() == Blocks.COBWEB) {
         this.m = b.player.tickCount;
         this.o++;
         if (this.o > 5) {
            Vec3 var2 = new Vec3(0.88, 1.88, 0.88);
            var1.a(var2);
         }
      }
   }
}
