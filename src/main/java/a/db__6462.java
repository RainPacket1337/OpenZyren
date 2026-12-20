package a;

import net.minecraft.world.phys.Vec3;

class db__6462 {
   private final String a;
   private final double b;
   private final double c;
   private final double d;
   private final Vec3 e;
   private final bh__6268 f;

   public String a() {
      return this.a;
   }

   public double b() {
      return this.b;
   }

   public double c() {
      return this.c;
   }

   public double d() {
      return this.d;
   }

   public Vec3 e() {
      return this.e;
   }

   public bh__6268 f() {
      return this.f;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof db__6462 var2)) {
         return false;
      } else if (!var2.a(this)) {
         return false;
      } else if (Double.compare(this.b(), var2.b()) != 0) {
         return false;
      } else if (Double.compare(this.c(), var2.c()) != 0) {
         return false;
      } else if (Double.compare(this.d(), var2.d()) != 0) {
         return false;
      } else {
         String var3 = this.a();
         String var4 = var2.a();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            Vec3 var5 = this.e();
            Vec3 var6 = var2.e();
            if (var5 == null ? var6 == null : var5.equals(var6)) {
               bh__6268 var7 = this.f();
               bh__6268 var8 = var2.f();
               return var7 == null ? var8 == null : var7.equals(var8);
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   protected boolean a(Object var1) {
      return var1 instanceof db__6462;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      long var3 = Double.doubleToLongBits(this.b());
      var2 = var2 * 59 + (int)(var3 >>> 32 ^ var3);
      long var5 = Double.doubleToLongBits(this.c());
      var2 = var2 * 59 + (int)(var5 >>> 32 ^ var5);
      long var7 = Double.doubleToLongBits(this.d());
      var2 = var2 * 59 + (int)(var7 >>> 32 ^ var7);
      String var9 = this.a();
      var2 = var2 * 59 + (var9 == null ? 43 : var9.hashCode());
      Vec3 var10 = this.e();
      var2 = var2 * 59 + (var10 == null ? 43 : var10.hashCode());
      bh__6268 var11 = this.f();
      return var2 * 59 + (var11 == null ? 43 : var11.hashCode());
   }

   @Override
   public String toString() {
      return "NameTags.NameTagData(displayName="
         + this.a()
         + ", health="
         + this.b()
         + ", maxHealth="
         + this.c()
         + ", absorption="
         + this.d()
         + ", position="
         + this.e()
         + ", render="
         + this.f()
         + ")";
   }

   public db__6462(String var1, double var2, double var4, double var6, Vec3 var8, bh__6268 var9) {
      this.a = var1;
      this.b = var2;
      this.c = var4;
      this.d = var6;
      this.e = var8;
      this.f = var9;
   }
}
