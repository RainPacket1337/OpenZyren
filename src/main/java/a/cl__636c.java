package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class cl__636c extends ci__6369 {
   private final boolean d;
   private final Consumer<ci__6369> f;
   public boolean g;

   public cl__636c(NamedComponent var1, String var2, boolean var3, Consumer<ci__6369> var4, Supplier<Boolean> var5) {
      super(var1, var2, var5);
      this.f = var4;
      this.g = this.d = var3;
   }

   @Override
   public c__63 b() {
      return c__63.BOOLEAN;
   }

   @Override
   public cl__636c c() {
      return this;
   }

   public boolean a() {
      return this.d;
   }

   public boolean l() {
      return this.g;
   }

   public void b(boolean var1) {
      this.g = var1;
      if (this.f != null) {
         this.f.accept(this);
      }
   }
}
