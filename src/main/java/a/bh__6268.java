package a;

public class bh__6268 {
   public float a;
   public float b;

   public bh__6268() {
   }

   public bh__6268(float var1, float var2) {
      this.a(var1, var2);
   }

   public static float a(bh__6268 var0, bh__6268 var1) {
      return var0.a * var1.a + var0.b * var1.b;
   }

   public static float b(bh__6268 var0, bh__6268 var1) {
      float var2 = a(var0, var1) / (var0.a() * var1.a());
      if (var2 < -1.0F) {
         var2 = -1.0F;
      } else if (var2 > 1.0F) {
         var2 = 1.0F;
      }

      return (float)Math.acos((double)var2);
   }

   public static bh__6268 a(bh__6268 var0, bh__6268 var1, bh__6268 var2) {
      if (var2 == null) {
         return new bh__6268(var0.a + var1.a, var0.b + var1.b);
      } else {
         var2.a(var0.a + var1.a, var0.b + var1.b);
         return var2;
      }
   }

   public static bh__6268 b(bh__6268 var0, bh__6268 var1, bh__6268 var2) {
      if (var2 == null) {
         return new bh__6268(var0.a - var1.a, var0.b - var1.b);
      } else {
         var2.a(var0.a - var1.a, var0.b - var1.b);
         return var2;
      }
   }

   public void a(float var1, float var2) {
      this.a = var1;
      this.b = var2;
   }

   public final float a() {
      return (float)Math.sqrt((double)this.b());
   }

   public float b() {
      return this.a * this.a + this.b * this.b;
   }

   public bh__6268 b(float var1, float var2) {
      this.a += var1;
      this.b += var2;
      return this;
   }

   public bh__6268 a(bh__6268 var1) {
      if (var1 == null) {
         var1 = new bh__6268();
      }

      var1.a = -this.a;
      var1.b = -this.b;
      return var1;
   }

   public bh__6268 b(bh__6268 var1) {
      float var2 = this.a();
      if (var1 == null) {
         var1 = new bh__6268(this.a / var2, this.b / var2);
      } else {
         var1.a(this.a / var2, this.b / var2);
      }

      return var1;
   }

   @Override
   public String toString() {
      return "Vector2f[" + this.a + ", " + this.b + "]";
   }

   public final float c() {
      return this.a;
   }

   public final void a(float var1) {
      this.a = var1;
   }

   public final float d() {
      return this.b;
   }

   public final void b(float var1) {
      this.b = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         bh__6268 var2 = (bh__6268)var1;
         return this.a == var2.a && this.b == var2.b;
      }
   }
}
