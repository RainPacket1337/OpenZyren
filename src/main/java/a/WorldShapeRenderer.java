package a;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShapeRenderer;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import org.joml.Matrix4f;

public final class WorldShapeRenderer {
   private static GpuBufferSlice a;
   private static ProjectionType b = ProjectionType.PERSPECTIVE;

   private WorldShapeRenderer() {
   }

   private static Minecraft b() {
      return Minecraft.getInstance();
   }

   public static void c() {
      NeoForge.EVENT_BUS.register(new WorldRenderListener());
   }

   public static BufferSource d() {
      return b().renderBuffers().bufferSource();
   }

   public static void a(PoseStack paramPoseStack, AABB paramAABB, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      BufferSource localBufferSource = b().renderBuffers().bufferSource();
      VertexConsumer localVertexConsumer = localBufferSource.getBuffer(RenderPipelineRegistry.a());
      a(() -> b(paramPoseStack, localVertexConsumer, paramAABB, paramFloat, paramFloat2, paramFloat3, paramFloat4, localBufferSource));
   }

   public static void b(PoseStack paramPoseStack, AABB paramAABB, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      BufferSource localBufferSource = b().renderBuffers().bufferSource();
      VertexConsumer localVertexConsumer = localBufferSource.getBuffer(RenderPipelineRegistry.b());
      a(() -> a(paramPoseStack, localVertexConsumer, paramAABB, paramFloat, paramFloat2, paramFloat3, paramFloat4, localBufferSource));
   }

   public static void a(PoseStack paramPoseStack, List<Vec3> paramList, Vec3 paramVec3, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, double paramDouble) {
      if (paramList.size() >= 2) {
         BufferSource localBufferSource = b().renderBuffers().bufferSource();
         VertexConsumer localVertexConsumer = localBufferSource.getBuffer(RenderPipelineRegistry.a(paramDouble));
         Matrix4f localMatrix4f = paramPoseStack.last().pose();
         a(() -> a(paramList, localVertexConsumer, localMatrix4f, paramVec3, paramFloat, paramFloat2, paramFloat3, paramFloat4, localBufferSource));
      }
   }

   private static void a(Runnable paramRunnable) {
      GpuBufferSlice localGpuBufferSlice = RenderSystem.getProjectionMatrixBuffer();
      ProjectionType localProjectionType = RenderSystem.getProjectionType();
      GpuBufferSlice localGpuBufferSlice2 = a;
      boolean localBoolean = localGpuBufferSlice2 != null && localGpuBufferSlice2 != localGpuBufferSlice;
      if (localBoolean) {
         RenderSystem.setProjectionMatrix(localGpuBufferSlice2, b);
      }

      try {
         paramRunnable.run();
      } finally {
         if (localBoolean) {
            RenderSystem.setProjectionMatrix(localGpuBufferSlice, localProjectionType);
         }
      }
   }

   static void f() {
      GpuBufferSlice localGpuBufferSlice = RenderSystem.getProjectionMatrixBuffer();
      if (localGpuBufferSlice != null) {
         a = localGpuBufferSlice;
         b = RenderSystem.getProjectionType();
      }
   }

   private static void a(List<Vec3> paramList, VertexConsumer paramVertexConsumer, Matrix4f paramMatrix4f, Vec3 paramVec3, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, BufferSource paramBufferSource) {
      for (Vec3 localVec3 : (Iterable<Vec3>)paramList) {
         paramVertexConsumer.addVertex(paramMatrix4f, (float)(localVec3.x - paramVec3.x), (float)(localVec3.y - paramVec3.y), (float)(localVec3.z - paramVec3.z)).setColor(paramFloat, paramFloat2, paramFloat3, paramFloat4);
      }

      paramBufferSource.endLastBatch();
   }

   private static void a(PoseStack paramPoseStack, VertexConsumer paramVertexConsumer, AABB paramAABB, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, BufferSource paramBufferSource) {
      ShapeRenderer.renderLineBox(paramPoseStack.last(), paramVertexConsumer, paramAABB, paramFloat, paramFloat2, paramFloat3, paramFloat4);
      paramBufferSource.endLastBatch();
   }

   private static void b(PoseStack paramPoseStack, VertexConsumer paramVertexConsumer, AABB paramAABB, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, BufferSource paramBufferSource) {
      ShapeRenderer.addChainedFilledBoxVertices(paramPoseStack, paramVertexConsumer, paramAABB.minX, paramAABB.minY, paramAABB.minZ, paramAABB.maxX, paramAABB.maxY, paramAABB.maxZ, paramFloat, paramFloat2, paramFloat3, paramFloat4);
      paramBufferSource.endLastBatch();
   }
}



