package a;

import java.util.List;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class ProjectilePath {
   private final List<Vec3> a;
   final HitResult b;

   public ProjectilePath(List<Vec3> paramList, HitResult paramHitResult) {
      this.a = paramList;
      this.b = paramHitResult;
   }

   public List<Vec3> a() {
      return this.a;
   }

   public HitResult b() {
      return this.b;
   }

   public boolean a(Object paramObject) {
      if (paramObject == this) {
         return true;
      } else if (paramObject instanceof ProjectilePath localProjectilePath) {
         if (!localProjectilePath.c(this)) {
            return false;
         } else {
            List localList = this.a();
            List localList2 = localProjectilePath.a();
            if (localList == null ? localList2 == null : localList.equals(localList2)) {
               HitResult localHitResult = this.b();
               HitResult localHitResult2 = localProjectilePath.b();
               return localHitResult == null ? localHitResult2 == null : localHitResult.equals(localHitResult2);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean c(Object paramObject) {
      return paramObject instanceof ProjectilePath;
   }

   public int c() {
      byte localByte = 59;
      int localInt = 1;
      List localList = this.a();
      localInt = localInt * 59 + (localList == null ? 43 : localList.hashCode());
      HitResult localHitResult = this.b();
      return localInt * 59 + (localHitResult == null ? 43 : localHitResult.hashCode());
   }

   public String d() {
      return "Projectile.Path(path=" + this.a() + ", result=" + this.b() + ")";
   }
}
