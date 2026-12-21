package a;

public final class Stopwatch {
   private long b = -1L;
   private long c;

   public boolean b(long paramLong) {
      return System.currentTimeMillis() - this.b > paramLong;
   }

   public boolean c(long paramLong) {
      return System.currentTimeMillis() >= this.b + paramLong;
   }

   public long d(long paramLong) {
      return paramLong + this.b - System.currentTimeMillis();
   }

   public long b() {
      return System.currentTimeMillis() - this.b;
   }

   private long c() {
      return System.nanoTime() / 1000000L;
   }

   public boolean b(double paramDouble) {
      return paramDouble == 0.0 ? true : (double)(this.c() - this.c) >= paramDouble;
   }

   public void d() {
      this.b = System.currentTimeMillis();
      this.c = this.c();
   }

   public void e(long paramLong) {
      this.b = paramLong;
   }
}
