package a;

import java.util.Objects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

final class d6 {
   final Entity d;
   final Vec3 e;
   final Vec3 f;
   final int g;

   d6(Entity var1, Vec3 var2, Vec3 var3, int var4) {
      this.d = var1;
      this.e = var2;
      this.f = var3;
      this.g = var4;
   }

   public final String b() {
      return "d6[d=" + d + ", e=" + e + ", f=" + f + ", g=" + g + "]";
   }

   public final int c() {
      return ((Objects.hashCode(d) * 31 + Objects.hashCode(e)) * 31 + Objects.hashCode(f)) * 31 + g;
   }

   public final boolean b(Object var1) {
      return var1 instanceof d6 other && Objects.equals(d, other.d) && Objects.equals(e, other.e) && Objects.equals(f, other.f) && g == other.g;
   }

   public Entity d() { return d; }
   public Vec3 e() { return e; }
   public Vec3 f() { return f; }
   public int g() { return g; }
}
