package a;

final class cv__6376 {
   private float[] a;
   private int b;

   cv__6376(int var1) {
      this.a = new float[Math.max(8, var1 * 2)];
   }

   void a(float var1, float var2) {
      if (this.b + 2 > this.a.length) {
         float[] var3 = new float[this.a.length * 2];
         System.arraycopy(this.a, 0, var3, 0, this.b);
         this.a = var3;
      }

      this.a[this.b++] = var1;
      this.a[this.b++] = var2;
   }

   int a() {
      return this.b / 2;
   }

   float[] b() {
      float[] var1 = new float[this.b];
      System.arraycopy(this.a, 0, var1, 0, this.b);
      return var1;
   }
}
