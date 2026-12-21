package a;

import java.util.Arrays;

final class FloatVertexBuffer {
   private float[] a = new float[64];
   private int b;

   void a(float paramFloat) {
      this.b(1);
      this.a[this.b++] = paramFloat;
   }

   void a(float paramFloat, float paramFloat2) {
      this.b(2);
      this.a[this.b++] = paramFloat;
      this.a[this.b++] = paramFloat2;
   }

   float a(int paramInt) {
      return this.a[paramInt];
   }

   int a() {
      return this.b;
   }

   void b() {
      this.b = 0;
   }

   private void b(int paramInt) {
      int localInt = this.b + paramInt;
      if (localInt > this.a.length) {
         int localInt2 = Math.max(localInt, this.a.length * 2);
         this.a = Arrays.copyOf(this.a, localInt2);
      }
   }

   float[] c() {
      return Arrays.copyOf(this.a, this.b);
   }
}
