package a;

import java.util.List;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class dN__644e {
   private final List<Vec3> a;
   final HitResult b;

   public dN__644e(List<Vec3> var1, HitResult var2) {
      this.a = var1;
      this.b = var2;
   }

   public List<Vec3> a() {
      return this.a;
   }

   public HitResult b() {
      return this.b;
   }

   public boolean a(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof dN__644e var2) {
         if (!var2.c(this)) {
            return false;
         } else {
            List var3 = this.a();
            List var4 = var2.a();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               HitResult var5 = this.b();
               HitResult var6 = var2.b();
               return var5 == null ? var6 == null : var5.equals(var6);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean c(Object var1) {
      return var1 instanceof dN__644e;
   }

   public int c() {
      byte var1 = 59;
      int var2 = 1;
      List var3 = this.a();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      HitResult var4 = this.b();
      return var2 * 59 + (var4 == null ? 43 : var4.hashCode());
   }

   public String d() {
      return "Projectile.Path(path=" + this.a() + ", result=" + this.b() + ")";
   }
}
