package a;

import net.minecraft.world.item.BlockItem;
import tech.mixin.accessors.MinecraftAccessor;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "FastPlace",
   c = "Place blocks faster",
   d = ModuleCategory.MISC
)
public class FastPlaceModule extends Module {
   private final cm__636d m = cI__6349.a(this, "CPS").a(10.0F).d(1.0F).b(5.0F).c(20.0F).a().d();
   private float o = 0.0F;

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         MinecraftAccessor var2 = (MinecraftAccessor)b;
         if (b.options.keyUse.isDown() && b.player.getMainHandItem().getItem() instanceof BlockItem) {
            this.o = this.o + this.m.p() / 20.0F;
            if (this.o >= 1.0F / this.m.p()) {
               var2.setRightClickDelay(0);
               this.o--;
            }
         } else {
            this.o = 0.0F;
         }
      }
   }
}
