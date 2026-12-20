package a;

import java.util.Arrays;

final class cb__6362 {
   private float[] a = new float[64];
   private int b;

   void a(float var1) {
      this.b(1);
      this.a[this.b++] = var1;
   }

   void a(float var1, float var2) {
      this.b(2);
      this.a[this.b++] = var1;
      this.a[this.b++] = var2;
   }

   float a(int var1) {
      return this.a[var1];
   }

   int a() {
      return this.b;
   }

   void b() {
      this.b = 0;
   }

   private void b(int var1) {
      int var2 = this.b + var1;
      if (var2 > this.a.length) {
         int var3 = Math.max(var2, this.a.length * 2);
         this.a = Arrays.copyOf(this.a, var3);
      }
   }

   float[] c() {
      return Arrays.copyOf(this.a, this.b);
   }
}
