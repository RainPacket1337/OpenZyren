package a;

import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "TimeChanger",
   c = "Change the time of the world",
   d = ModuleCategory.RENDER
)
public class TimeChangerModule extends Module {
   cm__636d m = cI__6349.a(this, "World Time").a(8000.0F).d(1.0F).b(0.0F).c(24000.0F).a().d();

   @b
   public void a(Z__5a var1) {
      if (var1.c() == n__6e.PRE) {
         b.level.setTimeFromServer(b.level.getGameTime(), (long)this.m.p(), false);
      }
   }

   @b
   public void a(V__56 var1) {
      if (var1.e() instanceof ClientboundSetTimePacket) {
         var1.a(true);
      }
   }
}
