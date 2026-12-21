package a;

import net.minecraft.world.phys.BlockHitResult;

final class BlockHitCandidate {
   final BlockHitResult a;
   final float b;
   final float c;

   BlockHitCandidate(BlockHitResult paramBlockHitResult, float paramFloat, float paramFloat2) {
      this.a = paramBlockHitResult;
      this.b = paramFloat;
      this.c = paramFloat2;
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
      return other instanceof BlockHitCandidate value && java.util.Objects.equals(a, value.a)
             && Float.compare(b, value.b) == 0 && Float.compare(c, value.c) == 0;
   }
}
