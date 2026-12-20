package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class ck__636b extends ci__6369 {
   private final String[] d;
   private final Consumer<ci__6369> e;
   private int f;

   public ck__636b(NamedComponent var1, String var2, String[] var3, int var4, Consumer<ci__6369> var5, Supplier<Boolean> var6) {
      super(var1, var2, var6);
      this.e = var5;
      this.d = var3;
      this.f = var4;
   }

   public boolean b(String var1) {
      return this.a().equalsIgnoreCase(var1);
   }

   @Override
   public c__63 b() {
      return c__63.MODE;
   }

   @Override
   public ck__636b f() {
      return this;
   }

   public String a() {
      return this.d[this.f];
   }

   public void b(int var1) {
      this.f = var1;
      if (this.e != null) {
         this.e.accept(this);
      }
   }

   public String[] l() {
      return this.d;
   }

   public Consumer<ci__6369> m() {
      return this.e;
   }

   public int n() {
      return this.f;
   }
}
