package a;

import java.util.Objects;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;

public class LoadedChunkStream {
   private static final Minecraft client = Minecraft.getInstance();

   public static Stream<BlockEntity> a() {
      return b().flatMap(LoadedChunkStream::a);
   }

   public static Stream<LevelChunk> b() {
      int localInt = Math.max(2, client.options.getEffectiveRenderDistance()) + 3;
      int localInt2 = localInt * 2 + 1;
      ChunkPos localChunkPos = client.player.chunkPosition();
      ChunkPos localChunkPos2 = new ChunkPos(localChunkPos.x - localInt, localChunkPos.z - localInt);
      ChunkPos localChunkPos3 = new ChunkPos(localChunkPos.x + localInt, localChunkPos.z + localInt);
      return Stream.<ChunkPos>iterate(localChunkPos2, candidate -> LoadedChunkStream.a(localChunkPos3, localChunkPos2, candidate)).limit((long)localInt2 * (long)localInt2).filter(LoadedChunkStream::b).map(LoadedChunkStream::a).filter(Objects::nonNull);
   }

   private static LevelChunk a(ChunkPos paramChunkPos) {
      return client.level.getChunk(paramChunkPos.x, paramChunkPos.z);
   }

   private static boolean b(ChunkPos paramChunkPos) {
      return client.level.hasChunk(paramChunkPos.x, paramChunkPos.z);
   }

   private static ChunkPos a(ChunkPos paramChunkPos, ChunkPos paramChunkPos2, ChunkPos paramChunkPos3) {
      int localInt = paramChunkPos3.x;
      int localInt2 = paramChunkPos3.z;
      if (++localInt > paramChunkPos.x) {
         localInt = paramChunkPos2.x;
         localInt2++;
      }

      if (localInt2 > paramChunkPos.z) {
         throw new IllegalStateException("Stream limit didn't work.");
      } else {
         return new ChunkPos(localInt, localInt2);
      }
   }

   private static Stream a(LevelChunk paramLevelChunk) {
      return paramLevelChunk.getBlockEntities().values().stream();
   }
}

