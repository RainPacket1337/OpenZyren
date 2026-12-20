package a;

import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Island",
   c = "Zyren style dynamic island",
   d = ModuleCategory.RENDER
)
public class IslandModule extends Module {
   public cm__636d m = cI__6349.a(this, "X Offset").a(0.0F).d(1.0F).b(-10000.0F).c(10000.0F).a().d();
   public cm__636d o = cI__6349.a(this, "Y Offset").a(0.0F).d(1.0F).b(-10000.0F).c(10000.0F).a().d();
   private final dX__6458 p = new dX__6458();

   public IslandModule() {
      this.p.b(new d0());
      this.p.b(new dZ__645a());
      this.p.b(new dW__6457());
      this.p.b(new dU__6455());
      this.p.b(new dY__6459());
   }

   @b
   public void a(dz__647a var1) {
      this.p.b(var1.b());
   }

   @b
   public void a(dD__6444 var1) {
      if (var1.b() == n__6e.BLUR) {
         this.p.b(var1.a());
      }
   }

   @Override
   public void e() {
      this.p.b();
   }

   @Override
   public void f() {
      this.p.b();
   }

   public static IslandModule c() {
      try {
         return (IslandModule)NavenClient.b().h().a(IslandModule.class);
      } catch (Throwable var1) {
         return null;
      }
   }
}
