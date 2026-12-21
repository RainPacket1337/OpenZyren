package a;

final class DampedSpring {
   double a;
   double b;
   double c;
   long d = -1L;
   static final double e = 8.7;
   static final double f = 8.0;

   float a(float paramFloat, long paramLong, double paramDouble) {
      if (this.d < 0L) {
         this.a = this.b = (double)paramFloat;
         this.c = 0.0;
      } else {
         double localDouble = (double)Math.max(0L, paramLong - this.d) / 1000.0;
         double localDouble2 = this.a - this.b;
         double localDouble3 = (this.c + 8.7 * localDouble2) / 8.0;
         double localDouble4 = Math.cos(8.0 * localDouble);
         double localDouble5 = Math.sin(8.0 * localDouble);
         double localDouble6 = Math.exp(-8.7 * localDouble);
         double localDouble7 = localDouble2 * localDouble4 + localDouble3 * localDouble5;
         this.a = this.b + localDouble6 * localDouble7;
         this.c = localDouble6 * (-8.7 * localDouble7 + 8.0 * (-localDouble2 * localDouble5 + localDouble3 * localDouble4));
         if ((double)paramFloat != this.b) {
            this.b = (double)paramFloat;
            if (Math.abs(this.c) < Math.max(0.1, Math.abs((double)paramFloat - this.a) * 0.1)) {
               this.c = ((double)paramFloat - this.a) * paramDouble;
            }
         }

         if (Math.abs(this.a - this.b) < 0.01 && Math.abs(this.c) < 0.1) {
            this.a = this.b;
            this.c = 0.0;
         }
      }

      this.d = paramLong;
      return (float)this.a;
   }

   void a() {
      this.d = -1L;
      this.a = this.b = this.c = 0.0;
   }
}
