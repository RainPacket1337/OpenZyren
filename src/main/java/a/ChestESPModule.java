package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "ChestESP",
   description = "Highlights chests",
   category = ModuleCategory.RENDER
)
public class ChestESPModule extends Module {
   private static final float[] m = new float[]{0.0F, 0.8F, 0.0F};
   private static final float[] o = new float[]{0.8F, 0.0F, 0.0F};
   private final List<BlockPos> p = new CopyOnWriteArrayList<>();
   private final List<AABB> q = new CopyOnWriteArrayList<>();

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      this.p.clear();
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.RECEIVE && paramMonitoredPacketEvent.getPacket() instanceof ClientboundBlockEventPacket) {
         ClientboundBlockEventPacket localClientboundBlockEventPacket = (ClientboundBlockEventPacket)paramMonitoredPacketEvent.getPacket();
         if ((localClientboundBlockEventPacket.getBlock() == Blocks.CHEST || localClientboundBlockEventPacket.getBlock() == Blocks.TRAPPED_CHEST) && localClientboundBlockEventPacket.getB0() == 1 && localClientboundBlockEventPacket.getB1() == 1) {
            this.p.add(localClientboundBlockEventPacket.getPos());
         }
      }
   }

   @Subscribe
   public void onMovementPacket(MovementPacketEvent paramMovementPacketEvent) {
      if (paramMovementPacketEvent.getPhase() == EventPhase.PRE) {
         ArrayList localArrayList = LoadedChunkStream.a().collect(Collectors.toCollection(ArrayList::new));
         this.q.clear();

         for (BlockEntity localBlockEntity : (Iterable<BlockEntity>)localArrayList) {
            if (localBlockEntity instanceof ChestBlockEntity) {
               ChestBlockEntity localChestBlockEntity = (ChestBlockEntity)localBlockEntity;
               AABB localAABB = this.a(localChestBlockEntity);
               if (localAABB != null) {
                  this.q.add(localAABB);
               }
            }
         }
      }
   }

   private AABB a(ChestBlockEntity paramChestBlockEntity) {
      BlockState localBlockState = paramChestBlockEntity.getBlockState();
      if (!localBlockState.hasProperty(ChestBlock.TYPE)) {
         return null;
      } else {
         ChestType localChestType = (ChestType)localBlockState.getValue(ChestBlock.TYPE);
         if (localChestType == ChestType.LEFT) {
            return null;
         } else {
            BlockPos localBlockPos = paramChestBlockEntity.getBlockPos();
            AABB localAABB = BlockStateUtils.a(localBlockPos);
            if (localChestType != ChestType.SINGLE) {
               BlockPos localBlockPos2 = localBlockPos.relative(ChestBlock.getConnectedDirection(localBlockState));
               if (BlockStateUtils.d(localBlockPos2)) {
                  AABB localAABB2 = BlockStateUtils.a(localBlockPos2);
                  localAABB = localAABB.minmax(localAABB2);
               }
            }

            return localAABB;
         }
      }
   }

   @Subscribe
   public void onRenderWorld(RenderWorldEvent paramRenderWorldEvent) {
      PoseStack localPoseStack = paramRenderWorldEvent.getPoseStack();
      localPoseStack.pushPose();
      Vec3 localVec3 = RenderUtils.b();

      for (AABB localAABB : this.q) {
         BlockPos localBlockPos = BlockPos.containing(localAABB.minX, localAABB.minY, localAABB.minZ);
         float[] localFloatArray = this.p.contains(localBlockPos) ? o : m;
         AABB localAABB2 = localAABB.move(-localVec3.x, -localVec3.y, -localVec3.z);
         WorldShapeRenderer.a(localPoseStack, localAABB2, localFloatArray[0], localFloatArray[1], localFloatArray[2], 0.25F);
      }

      localPoseStack.popPose();
   }
}

