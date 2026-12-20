package a;

final class dn__646e {
   double a;
   double b;
   double c;
   long d = -1L;
   static final double e = 8.7;
   static final double f = 8.0;

   float a(float var1, long var2, double var4) {
      if (this.d < 0L) {
         this.a = this.b = (double)var1;
         this.c = 0.0;
      } else {
         double var6 = (double)Math.max(0L, var2 - this.d) / 1000.0;
         double var8 = this.a - this.b;
         double var10 = (this.c + 8.7 * var8) / 8.0;
         double var12 = Math.cos(8.0 * var6);
         double var14 = Math.sin(8.0 * var6);
         double var16 = Math.exp(-8.7 * var6);
         double var18 = var8 * var12 + var10 * var14;
         this.a = this.b + var16 * var18;
         this.c = var16 * (-8.7 * var18 + 8.0 * (-var8 * var14 + var10 * var12));
         if ((double)var1 != this.b) {
            this.b = (double)var1;
            if (Math.abs(this.c) < Math.max(0.1, Math.abs((double)var1 - this.a) * 0.1)) {
               this.c = ((double)var1 - this.a) * var4;
            }
         }

         if (Math.abs(this.a - this.b) < 0.01 && Math.abs(this.c) < 0.1) {
            this.a = this.b;
            this.c = 0.0;
         }
      }

      this.d = var2;
      return (float)this.a;
   }

   void a() {
      this.d = -1L;
      this.a = this.b = this.c = 0.0;
   }
}
