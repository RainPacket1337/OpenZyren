package a;

public final class MillisTimer {
   private long a = 0L;
   private long b = -1L;

   public boolean a(long paramLong) {
      if (this.b() >= paramLong) {
         this.a();
         return true;
      } else {
         return false;
      }
   }

   public boolean a(float paramFloat) {
      return (float)(System.currentTimeMillis() - this.b) >= paramFloat;
   }

   public boolean a(double paramDouble) {
      return this.a(paramDouble, false);
   }

   public boolean a(double paramDouble, boolean paramBoolean) {
      boolean localBoolean = (double)AngleUtils.a((float)(this.c() - this.a), 0.0F, (float)paramDouble) >= paramDouble;
      if (localBoolean && paramBoolean) {
         this.a();
      }

      return localBoolean;
   }

   public void a() {
      this.b = System.currentTimeMillis();
      this.a = this.c();
   }

   public void b(long paramLong) {
      this.b = System.currentTimeMillis();
      this.a = this.c() + paramLong;
   }

   public long b() {
      return System.nanoTime() / 1000000L - this.a;
   }

   public long c() {
      return System.nanoTime() / 1000000L;
   }

   public double d() {
      return (double)(this.c() - this.e());
   }

   public long e() {
      return this.a;
   }
}
