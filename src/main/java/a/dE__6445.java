package a;

public class dE__6445 {
   public static byte[] a;
   private f__66 b;
   private String c;
   private long d;
   private long e = System.currentTimeMillis();
   private bJ__624a f = new bJ__624a(0.0F);
   private bJ__624a g = new bJ__624a(0.0F);

   public dE__6445(f__66 var1, String var2, long var3) {
      this.b = var1;
      this.c = var2;
      this.d = var3;
   }

   public float a() {
      float var1 = bl__626c.c.a(this.c, 0.35);
      return var1 + 12.0F;
   }

   public float b() {
      return 24.0F;
   }

   public f__66 c() {
      return this.b;
   }

   public String d() {
      return this.c;
   }

   public long e() {
      return this.d;
   }

   public long f() {
      return this.e;
   }

   public bJ__624a g() {
      return this.f;
   }

   public bJ__624a h() {
      return this.g;
   }

   public void a(f__66 var1) {
      this.b = var1;
   }

   public void a(String var1) {
      this.c = var1;
   }

   public void a(long var1) {
      this.d = var1;
   }

   public void b(long var1) {
      this.e = var1;
   }

   public void a(bJ__624a var1) {
      this.f = var1;
   }

   public void b(bJ__624a var1) {
      this.g = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof dE__6445 var2) {
         if (!var2.a(this)) {
            return false;
         } else if (this.e() != var2.e()) {
            return false;
         } else if (this.f() != var2.f()) {
            return false;
         } else {
            f__66 var3 = this.c();
            f__66 var4 = var2.c();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               String var5 = this.d();
               String var6 = var2.d();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  bJ__624a var7 = this.g();
                  bJ__624a var8 = var2.g();
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     bJ__624a var9 = this.h();
                     bJ__624a var10 = var2.h();
                     return var9 == null ? var10 == null : var9.equals(var10);
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean a(Object var1) {
      return var1 instanceof dE__6445;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      long var3 = this.e();
      var2 = var2 * 59 + (int)(var3 >>> 32 ^ var3);
      long var5 = this.f();
      var2 = var2 * 59 + (int)(var5 >>> 32 ^ var5);
      f__66 var7 = this.c();
      var2 = var2 * 59 + (var7 == null ? 43 : var7.hashCode());
      String var8 = this.d();
      var2 = var2 * 59 + (var8 == null ? 43 : var8.hashCode());
      bJ__624a var9 = this.g();
      var2 = var2 * 59 + (var9 == null ? 43 : var9.hashCode());
      bJ__624a var10 = this.h();
      return var2 * 59 + (var10 == null ? 43 : var10.hashCode());
   }

   @Override
   public String toString() {
      return "Notification(level="
         + this.c()
         + ", message="
         + this.d()
         + ", maxAge="
         + this.e()
         + ", createTime="
         + this.f()
         + ", widthTimer="
         + this.g()
         + ", heightTimer="
         + this.h()
         + ")";
   }
}
