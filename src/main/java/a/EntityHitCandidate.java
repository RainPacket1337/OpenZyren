package a;

import java.util.Objects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

final class EntityHitCandidate {
   final Entity d;
   final Vec3 e;
   final Vec3 f;
   final int g;

   EntityHitCandidate(Entity paramEntity, Vec3 paramVec3, Vec3 paramVec32, int paramInt) {
      this.d = paramEntity;
      this.e = paramVec3;
      this.f = paramVec32;
      this.g = paramInt;
   }

   public final String b() {
      return "d6[d=" + d + ", e=" + e + ", f=" + f + ", g=" + g + "]";
   }

   public final int c() {
      return ((Objects.hashCode(d) * 31 + Objects.hashCode(e)) * 31 + Objects.hashCode(f)) * 31 + g;
   }

   public final boolean b(Object paramObject) {
      return paramObject instanceof EntityHitCandidate other && Objects.equals(d, other.d) && Objects.equals(e, other.e) && Objects.equals(f, other.f) && g == other.g;
   }

   public Entity d() { return d; }
   public Vec3 e() { return e; }
   public Vec3 f() { return f; }
   public int g() { return g; }
}
