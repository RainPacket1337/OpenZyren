package a;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.Vec3;

public class RegionOrigin {
   private int a;
   private int b;

   public static RegionOrigin a(BlockPos paramBlockPos) {
      return new RegionOrigin(paramBlockPos.getX() >> 9 << 9, paramBlockPos.getZ() >> 9 << 9);
   }

   public static RegionOrigin a(ChunkPos paramChunkPos) {
      return new RegionOrigin(paramChunkPos.x >> 5 << 9, paramChunkPos.z >> 5 << 9);
   }

   public RegionOrigin a() {
      return new RegionOrigin(-this.a, -this.b);
   }

   public Vec3 b() {
      return new Vec3((double)this.a, 0.0, (double)this.b);
   }

   public BlockPos c() {
      return new BlockPos(this.a, 0, this.b);
   }

   public RegionOrigin(int paramInt, int paramInt2) {
      this.a = paramInt;
      this.b = paramInt2;
   }
}
