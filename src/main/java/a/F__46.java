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

public final class F__46 {
   private static GpuBufferSlice a;
   private static ProjectionType b = ProjectionType.PERSPECTIVE;

   private F__46() {
   }

   private static Minecraft b() {
      return Minecraft.getInstance();
   }

   public static void c() {
      NeoForge.EVENT_BUS.register(new G__47());
   }

   public static BufferSource d() {
      return b().renderBuffers().bufferSource();
   }

   public static void a(PoseStack var0, AABB var1, float var2, float var3, float var4, float var5) {
      BufferSource var6 = b().renderBuffers().bufferSource();
      VertexConsumer var7 = var6.getBuffer(c4.a());
      a(() -> b(var0, var7, var1, var2, var3, var4, var5, var6));
   }

   public static void b(PoseStack var0, AABB var1, float var2, float var3, float var4, float var5) {
      BufferSource var6 = b().renderBuffers().bufferSource();
      VertexConsumer var7 = var6.getBuffer(c4.b());
      a(() -> a(var0, var7, var1, var2, var3, var4, var5, var6));
   }

   public static void a(PoseStack var0, List<Vec3> var1, Vec3 var2, float var3, float var4, float var5, float var6, double var7) {
      if (var1.size() >= 2) {
         BufferSource var9 = b().renderBuffers().bufferSource();
         VertexConsumer var10 = var9.getBuffer(c4.a(var7));
         Matrix4f var11 = var0.last().pose();
         a(() -> a(var1, var10, var11, var2, var3, var4, var5, var6, var9));
      }
   }

   private static void a(Runnable var0) {
      GpuBufferSlice var1 = RenderSystem.getProjectionMatrixBuffer();
      ProjectionType var2 = RenderSystem.getProjectionType();
      GpuBufferSlice var3 = a;
      boolean var4 = var3 != null && var3 != var1;
      if (var4) {
         RenderSystem.setProjectionMatrix(var3, b);
      }

      try {
         var0.run();
      } finally {
         if (var4) {
            RenderSystem.setProjectionMatrix(var1, var2);
         }
      }
   }

   static void f() {
      GpuBufferSlice var0 = RenderSystem.getProjectionMatrixBuffer();
      if (var0 != null) {
         a = var0;
         b = RenderSystem.getProjectionType();
      }
   }

   private static void a(List<Vec3> var0, VertexConsumer var1, Matrix4f var2, Vec3 var3, float var4, float var5, float var6, float var7, BufferSource var8) {
      for (Vec3 var10 : (Iterable<Vec3>)var0) {
         var1.addVertex(var2, (float)(var10.x - var3.x), (float)(var10.y - var3.y), (float)(var10.z - var3.z)).setColor(var4, var5, var6, var7);
      }

      var8.endLastBatch();
   }

   private static void a(PoseStack var0, VertexConsumer var1, AABB var2, float var3, float var4, float var5, float var6, BufferSource var7) {
      ShapeRenderer.renderLineBox(var0.last(), var1, var2, var3, var4, var5, var6);
      var7.endLastBatch();
   }

   private static void b(PoseStack var0, VertexConsumer var1, AABB var2, float var3, float var4, float var5, float var6, BufferSource var7) {
      ShapeRenderer.addChainedFilledBoxVertices(var0, var1, var2.minX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ, var3, var4, var5, var6);
      var7.endLastBatch();
   }
}



