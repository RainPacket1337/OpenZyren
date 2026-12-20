package a;

final class cD__6344 implements b1 {
   private float[] a = new float[256];
   private int[] b = new int[64];
   int c;

   @Override
   public void a(double var1, double var3, double var5, double var7, int var9) {
      if (this.c == this.b.length) {
         int var10 = this.b.length * 2;
         float[] var11 = new float[var10 * 4];
         System.arraycopy(this.a, 0, var11, 0, this.c * 4);
         this.a = var11;
         int[] var12 = new int[var10];
         System.arraycopy(this.b, 0, var12, 0, this.c);
         this.b = var12;
      }

      int var13 = this.c * 4;
      this.a[var13] = (float)var1;
      this.a[var13 + 1] = (float)var3;
      this.a[var13 + 2] = (float)var5;
      this.a[var13 + 3] = (float)var7;
      this.b[this.c] = var9;
      this.c++;
   }

   float[] a() {
      if (this.a.length == this.c * 4) {
         return this.a;
      } else {
         float[] var1 = new float[this.c * 4];
         System.arraycopy(this.a, 0, var1, 0, var1.length);
         return var1;
      }
   }

   int[] b() {
      if (this.b.length == this.c) {
         return this.b;
      } else {
         int[] var1 = new int[this.c];
         System.arraycopy(this.b, 0, var1, 0, this.c);
         return var1;
      }
   }
}
