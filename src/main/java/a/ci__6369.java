package a;

import java.util.function.Supplier;

public abstract class ci__6369 {
   private final NamedComponent a;
   private final String b;
   private final Supplier<Boolean> c;

   protected ci__6369(NamedComponent var1, String var2, Supplier<Boolean> var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      NavenClient.b().e().a(this);
   }

   public abstract c__63 b();

   public cl__636c c() {
      throw new ec();
   }

   public cm__636d d() {
      throw new ec();
   }

   public cj__636a e() {
      throw new ec();
   }

   public ck__636b f() {
      throw new ec();
   }

   public boolean g() {
      return this.c == null || this.c.get();
   }

   public NamedComponent h() {
      return this.a;
   }

   public String i() {
      return this.b;
   }

   public Supplier<Boolean> j() {
      return this.c;
   }
}
