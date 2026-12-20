package a;

import net.minecraft.world.phys.Vec3;

public class dH__6448 {
   private final Vec3 a;
   private final Vec3 b;
   private final double c;
   private final bh__6268 d;

   public dH__6448(Vec3 var1, Vec3 var2, double var3, bh__6268 var5) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var5;
   }

   public Vec3 a() {
      return this.a;
   }

   public Vec3 b() {
      return this.b;
   }

   public double c() {
      return this.c;
   }

   public bh__6268 d() {
      return this.d;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof dH__6448 var2)) {
         return false;
      } else if (!var2.a(this)) {
         return false;
      } else if (Double.compare(this.c(), var2.c()) != 0) {
         return false;
      } else {
         Vec3 var3 = this.a();
         Vec3 var4 = var2.a();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            Vec3 var5 = this.b();
            Vec3 var6 = var2.b();
            if (var5 == null ? var6 == null : var5.equals(var6)) {
               bh__6268 var7 = this.d();
               bh__6268 var8 = var2.d();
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
      return var1 instanceof dH__6448;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      long var3 = Double.doubleToLongBits(this.c());
      var2 = var2 * 59 + (int)(var3 >>> 32 ^ var3);
      Vec3 var5 = this.a();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      Vec3 var6 = this.b();
      var2 = var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      bh__6268 var7 = this.d();
      return var2 * 59 + (var7 == null ? 43 : var7.hashCode());
   }

   @Override
   public String toString() {
      return "RotationUtils.Data(eye=" + this.a() + ", hitVec=" + this.b() + ", distance=" + this.c() + ", rotation=" + this.d() + ")";
   }
}
