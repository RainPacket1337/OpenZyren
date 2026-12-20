package a;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.Vec3;

public class bz__627a {
   private int a;
   private int b;

   public static bz__627a a(BlockPos var0) {
      return new bz__627a(var0.getX() >> 9 << 9, var0.getZ() >> 9 << 9);
   }

   public static bz__627a a(ChunkPos var0) {
      return new bz__627a(var0.x >> 5 << 9, var0.z >> 5 << 9);
   }

   public bz__627a a() {
      return new bz__627a(-this.a, -this.b);
   }

   public Vec3 b() {
      return new Vec3((double)this.a, 0.0, (double)this.b);
   }

   public BlockPos c() {
      return new BlockPos(this.a, 0, this.b);
   }

   public bz__627a(int var1, int var2) {
      this.a = var1;
      this.b = var2;
   }
}
