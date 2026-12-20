package a;

public final class q__71 {
   private long b = -1L;
   private long c;

   public boolean b(long var1) {
      return System.currentTimeMillis() - this.b > var1;
   }

   public boolean c(long var1) {
      return System.currentTimeMillis() >= this.b + var1;
   }

   public long d(long var1) {
      return var1 + this.b - System.currentTimeMillis();
   }

   public long b() {
      return System.currentTimeMillis() - this.b;
   }

   private long c() {
      return System.nanoTime() / 1000000L;
   }

   public boolean b(double var1) {
      return var1 == 0.0 ? true : (double)(this.c() - this.c) >= var1;
   }

   public void d() {
      this.b = System.currentTimeMillis();
      this.c = this.c();
   }

   public void e(long var1) {
      this.b = var1;
   }
}
