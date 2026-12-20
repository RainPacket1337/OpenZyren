package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class cj__636a extends ci__6369 {
   private final String d;
   private final Consumer<ci__6369> e;
   private String f;

   public cj__636a(NamedComponent var1, String var2, String var3, Consumer<ci__6369> var4, Supplier<Boolean> var5) {
      super(var1, var2, var5);
      this.e = var4;
      this.d = var3;
   }

   @Override
   public c__63 b() {
      return c__63.STRING;
   }

   @Override
   public cj__636a e() {
      return this;
   }

   public void b(String var1) {
      this.f = var1;
      if (this.e != null) {
         this.e.accept(this);
      }
   }

   public String a() {
      return this.d;
   }

   public Consumer<ci__6369> l() {
      return this.e;
   }

   public String m() {
      return this.f;
   }
}
