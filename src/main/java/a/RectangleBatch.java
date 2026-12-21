package a;

final class RectangleBatch implements RectangleConsumer {
   private float[] a = new float[256];
   private int[] b = new int[64];
   int c;

   @Override
   public void a(double paramDouble, double paramDouble2, double paramDouble3, double paramDouble4, int paramInt) {
      if (this.c == this.b.length) {
         int localInt = this.b.length * 2;
         float[] localFloatArray = new float[localInt * 4];
         System.arraycopy(this.a, 0, localFloatArray, 0, this.c * 4);
         this.a = localFloatArray;
         int[] localIntArray = new int[localInt];
         System.arraycopy(this.b, 0, localIntArray, 0, this.c);
         this.b = localIntArray;
      }

      int localInt2 = this.c * 4;
      this.a[localInt2] = (float)paramDouble;
      this.a[localInt2 + 1] = (float)paramDouble2;
      this.a[localInt2 + 2] = (float)paramDouble3;
      this.a[localInt2 + 3] = (float)paramDouble4;
      this.b[this.c] = paramInt;
      this.c++;
   }

   float[] a() {
      if (this.a.length == this.c * 4) {
         return this.a;
      } else {
         float[] localFloatArray = new float[this.c * 4];
         System.arraycopy(this.a, 0, localFloatArray, 0, localFloatArray.length);
         return localFloatArray;
      }
   }

   int[] b() {
      if (this.b.length == this.c) {
         return this.b;
      } else {
         int[] localIntArray = new int[this.c];
         System.arraycopy(this.b, 0, localIntArray, 0, this.c);
         return localIntArray;
      }
   }
}
