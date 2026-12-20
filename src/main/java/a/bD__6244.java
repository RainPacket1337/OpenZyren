package a;

import tech.naven.b.b;

public abstract class bD__6244 {
   private String a;
   private String b;
   private String[] c;

   protected void a() {
      if (this.getClass().isAnnotationPresent(b.class)) {
         b var1 = this.getClass().getAnnotation(b.class);
         this.a = var1.b();
         this.b = var1.c();
         this.c = var1.d();
      }
   }

   public abstract void a(String[] var1);

   public abstract String[] b(String[] var1);

   public bD__6244(String var1, String var2, String[] var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public bD__6244() {
   }

   public String b() {
      return this.a;
   }

   public String c() {
      return this.b;
   }

   public String[] d() {
      return this.c;
   }
}
