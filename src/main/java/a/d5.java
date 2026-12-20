package a;

import net.minecraft.world.phys.BlockHitResult;

final class d5 {
   final BlockHitResult a;
   final float b;
   final float c;

   d5(BlockHitResult var1, float var2, float var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public BlockHitResult a() { return a; }
   public float b() { return b; }
   public float c() { return c; }

   @Override
   public String toString() {
      return "d5[a=" + a + ", b=" + b + ", c=" + c + "]";
   }

   @Override
   public int hashCode() {
      return (java.util.Objects.hashCode(a) * 31 + Float.hashCode(b)) * 31 + Float.hashCode(c);
   }

   @Override
   public boolean equals(Object other) {
      return other instanceof d5 value && java.util.Objects.equals(a, value.a)
             && Float.compare(b, value.b) == 0 && Float.compare(c, value.c) == 0;
   }
}
