package a;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class cm__636d extends ci__6369 {
   private final float d;
   private final float e;
   private final float f;
   private final float g;
   private final Consumer<ci__6369> h;
   private float i;

   public cm__636d(NamedComponent var1, String var2, float var3, float var4, float var5, float var6, Consumer<ci__6369> var7, Supplier<Boolean> var8) {
      super(var1, var2, var8);
      this.h = var7;
      this.i = this.d = var3;
      this.e = var4;
      this.f = var5;
      this.g = var6;
   }

   @Override
   public c__63 b() {
      return c__63.FLOAT;
   }

   @Override
   public cm__636d d() {
      return this;
   }

   public void b(float var1) {
      this.i = cc__6363.c(var1, this.e, this.f);
      if (this.h != null) {
         this.h.accept(this);
      }
   }

   public float a() {
      return this.d;
   }

   public float l() {
      return this.e;
   }

   public float m() {
      return this.f;
   }

   public float n() {
      return this.g;
   }

   public Consumer<ci__6369> o() {
      return this.h;
   }

   public float p() {
      return this.i;
   }
}
