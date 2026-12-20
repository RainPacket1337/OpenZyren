package a;

import java.util.Objects;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;

public class b6 {
   private static final Minecraft a = Minecraft.getInstance();

   public static Stream<BlockEntity> a() {
      return b().flatMap(b6::a);
   }

   public static Stream<LevelChunk> b() {
      int var0 = Math.max(2, a.options.getEffectiveRenderDistance()) + 3;
      int var1 = var0 * 2 + 1;
      ChunkPos var2 = a.player.chunkPosition();
      ChunkPos var3 = new ChunkPos(var2.x - var0, var2.z - var0);
      ChunkPos var4 = new ChunkPos(var2.x + var0, var2.z + var0);
      return Stream.<ChunkPos>iterate(var3, candidate -> b6.a(var4, var3, candidate)).limit((long)var1 * (long)var1).filter(b6::b).map(b6::a).filter(Objects::nonNull);
   }

   private static LevelChunk a(ChunkPos var0) {
      return a.level.getChunk(var0.x, var0.z);
   }

   private static boolean b(ChunkPos var0) {
      return a.level.hasChunk(var0.x, var0.z);
   }

   private static ChunkPos a(ChunkPos var0, ChunkPos var1, ChunkPos var2) {
      int var3 = var2.x;
      int var4 = var2.z;
      if (++var3 > var0.x) {
         var3 = var1.x;
         var4++;
      }

      if (var4 > var0.z) {
         throw new IllegalStateException("Stream limit didn't work.");
      } else {
         return new ChunkPos(var3, var4);
      }
   }

   private static Stream a(LevelChunk var0) {
      return var0.getBlockEntities().values().stream();
   }
}

