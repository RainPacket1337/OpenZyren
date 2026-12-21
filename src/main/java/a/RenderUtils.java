package a;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import java.awt.Color;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.ColoredRectangleRenderState;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;

public class RenderUtils {
   private static final Minecraft client = Minecraft.getInstance();
   private static final AABB b = new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
   private static final int c = 45;

   private static int a(int paramInt) {
      return MathUtils.a(paramInt >> 24 & 0xFF, 0, 255);
   }

   private static int b(int paramInt) {
      return MathUtils.a(paramInt >> 16 & 0xFF, 0, 255);
   }

   private static int c(int paramInt) {
      return MathUtils.a(paramInt >> 8 & 0xFF, 0, 255);
   }

   private static int d(int paramInt) {
      return MathUtils.a(paramInt & 0xFF, 0, 255);
   }

   public static int a(int paramInt, float paramFloat) {
      int localInt = MathUtils.a((int)(paramFloat * 255.0F), 0, 255);
      return ARGB.color(localInt, b(paramInt), c(paramInt), d(paramInt));
   }

   public static int a(int paramInt, float paramFloat, float paramFloat2, float paramFloat3) {
      float localFloat = (float)((System.currentTimeMillis() + (long)paramInt) % (long)((int)paramFloat3)) / paramFloat3;
      return Color.HSBtoRGB(localFloat, paramFloat, paramFloat2);
   }

   private static void a(Mode paramMode, RenderType paramRenderType, VertexConsumerCallback paramVertexConsumerCallback) {
      a(paramMode, DefaultVertexFormat.POSITION_COLOR, paramRenderType, paramVertexConsumerCallback);
   }

   private static void a(Mode paramMode, VertexFormat paramVertexFormat, RenderType paramRenderType, VertexConsumerCallback paramVertexConsumerCallback) {
      BufferBuilder localBufferBuilder = Tesselator.getInstance().begin(paramMode, paramVertexFormat);
      paramVertexConsumerCallback.b(localBufferBuilder);
      MeshData localMeshData = localBufferBuilder.build();
      if (localMeshData != null) {
         paramRenderType.draw(localMeshData);
      }
   }

   private static void a(Matrix4f paramMatrix4f, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      float localFloat = Math.min(paramFloat, paramFloat3);
      float localFloat2 = Math.max(paramFloat, paramFloat3);
      float localFloat3 = Math.min(paramFloat2, paramFloat4);
      float localFloat4 = Math.max(paramFloat2, paramFloat4);
      a(Mode.QUADS, RenderType.debugQuads(), consumer -> a(paramMatrix4f, localFloat, localFloat3, localFloat2, localFloat4, paramInt, consumer));
   }

   private static void a(VertexConsumer paramVertexConsumer, Matrix4f paramMatrix4f, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      paramVertexConsumer.addVertex(paramMatrix4f, paramFloat, paramFloat2, 0.0F).setColor(paramInt);
      paramVertexConsumer.addVertex(paramMatrix4f, paramFloat, paramFloat4, 0.0F).setColor(paramInt);
      paramVertexConsumer.addVertex(paramMatrix4f, paramFloat3, paramFloat4, 0.0F).setColor(paramInt);
      paramVertexConsumer.addVertex(paramMatrix4f, paramFloat3, paramFloat2, 0.0F).setColor(paramInt);
   }

   private static void a(GuiGraphics paramGuiGraphics, Matrix3x2f paramMatrix3x2f, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      int localInt = Math.round(Math.min(paramFloat, paramFloat3));
      int localInt2 = Math.round(Math.min(paramFloat2, paramFloat4));
      int localInt3 = Math.round(Math.max(paramFloat, paramFloat3));
      int localInt4 = Math.round(Math.max(paramFloat2, paramFloat4));
      paramGuiGraphics.submitGuiElementRenderState(
         new ColoredRectangleRenderState(RenderPipelines.GUI, TextureSetup.noTexture(), paramMatrix3x2f, localInt, localInt2, localInt3, localInt4, paramInt, paramInt, paramGuiGraphics.peekScissorStack())
      );
   }

   private static void a(GuiGraphics paramGuiGraphics, float[] paramFloatArray, int paramInt) {
      if (paramFloatArray != null && paramFloatArray.length >= 6) {
         paramGuiGraphics.submitGuiElementRenderState(new PolygonRenderState(paramFloatArray, new Matrix3x2f(paramGuiGraphics.pose()), paramInt, paramGuiGraphics.peekScissorStack()));
      }
   }

   private static float[] a(float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      return new float[]{paramFloat, paramFloat4, paramFloat3, paramFloat4, paramFloat3, paramFloat2, paramFloat, paramFloat2};
   }

   private static void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      if (paramGuiGraphics != null) {
         float localFloat = Math.min(paramFloat, paramFloat3);
         float localFloat2 = Math.max(paramFloat, paramFloat3);
         float localFloat3 = Math.min(paramFloat2, paramFloat4);
         float localFloat4 = Math.max(paramFloat2, paramFloat4);
         float[] localFloatArray = a(localFloat, localFloat3, localFloat2, localFloat4);
         if (PolygonClipper.isMask()) {
            PolygonClipper.setMaskPolygon(localFloatArray);
            if (!PolygonClipper.shouldRenderMask()) {
               return;
            }
         } else if (PolygonClipper.isClipping()) {
            float[] localFloatArray2 = PolygonClipper.clipPolygon(localFloatArray);
            if (localFloatArray2 == null || localFloatArray2.length < 6) {
               return;
            }

            if (localFloatArray2 != localFloatArray) {
               a(paramGuiGraphics, localFloatArray2, paramInt);
               return;
            }
         }

         a(paramGuiGraphics, new Matrix3x2f(paramGuiGraphics.pose()), localFloat, localFloat3, localFloat2, localFloat4, paramInt);
      }
   }

   public static BlockPos a() {
      Camera localCamera = client.getEntityRenderDispatcher().camera;
      return localCamera.getBlockPosition();
   }

   public static Vec3 b() {
      Camera localCamera = client.getEntityRenderDispatcher().camera;
      return localCamera.getPosition();
   }

   public static RegionOrigin c() {
      return RegionOrigin.a(a());
   }

   public static void a(PoseStack paramPoseStack) {
      a(paramPoseStack, c());
   }

   public static void a(PoseStack paramPoseStack, RegionOrigin paramRegionOrigin) {
      Vec3 localVec3 = paramRegionOrigin.b().subtract(b());
      paramPoseStack.translate(localVec3.x, localVec3.y, localVec3.z);
   }

   public static void a(PoseStack paramPoseStack, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt) {
      Matrix4f localMatrix4f = paramPoseStack.last().pose();
      float localFloat = paramFloat3 / paramFloat4;
      float localFloat2 = paramFloat3 / paramFloat5;
      a(Mode.TRIANGLE_FAN, RenderType.debugTriangleFan(), consumer -> a(localMatrix4f, paramFloat, paramFloat2, paramInt, localFloat, paramFloat3, localFloat2, consumer));
   }

   public static void a(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt) {
      if (paramGuiGraphics != null) {
         float localFloat = paramFloat3 / paramFloat4;
         float localFloat2 = paramFloat3 / paramFloat5;
         a(paramGuiGraphics, new Matrix3x2f(paramGuiGraphics.pose()), paramFloat - localFloat, paramFloat2, paramFloat + localFloat, paramFloat2 + Math.max(paramFloat3, localFloat2), paramInt);
      }
   }

   public static void a(PoseStack paramPoseStack, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      a(paramPoseStack.last().pose(), paramFloat, paramFloat2, paramFloat3, paramFloat4, paramInt);
   }

   public static void c(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      b(paramGuiGraphics, paramFloat, paramFloat2, paramFloat3, paramFloat4, paramInt);
   }

   public static void b(PoseStack paramPoseStack, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      a(paramPoseStack.last().pose(), paramFloat, paramFloat2, paramFloat + paramFloat3, paramFloat2 + paramFloat4, paramInt);
   }

   public static void d(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      b(paramGuiGraphics, paramFloat, paramFloat2, paramFloat + paramFloat3, paramFloat2 + paramFloat4, paramInt);
   }

   private static float a(float paramFloat, float paramFloat2, float paramFloat3) {
      float localFloat = Math.max(paramFloat3, 0.0F);
      if (localFloat > paramFloat / 2.0F) {
         localFloat = paramFloat / 2.0F;
      }

      if (localFloat > paramFloat2 / 2.0F) {
         localFloat = paramFloat2 / 2.0F;
      }

      return localFloat;
   }

   private static float[] a(float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
      float localFloat = paramFloat + paramFloat3;
      float localFloat2 = paramFloat2 + paramFloat4;
      float[][] localFloatArrayArray = new float[][]{{localFloat - paramFloat5, localFloat2 - paramFloat5}, {localFloat - paramFloat5, paramFloat2 + paramFloat5}, {paramFloat + paramFloat5, paramFloat2 + paramFloat5}, {paramFloat + paramFloat5, localFloat2 - paramFloat5}};
      float[] localFloatArray = new float[368];
      int localInt = 0;
      float localFloat3 = 90.0F / (float)Math.max(1, 45);

      for (int index = 0; index < 4; index++) {
         float localFloat4 = localFloatArrayArray[index][0];
         float localFloat5 = localFloatArrayArray[index][1];
         float localFloat6 = (float)index * 90.0F;
         float localFloat7 = localFloat6 + 90.0F;

         for (float index2 = localFloat6; index2 < localFloat7; index2 += localFloat3) {
            float localFloat8 = (float)Math.toRadians((double)index2);
            localFloatArray[localInt++] = localFloat4 + (float)(Math.sin((double)localFloat8) * (double)paramFloat5);
            localFloatArray[localInt++] = localFloat5 + (float)(Math.cos((double)localFloat8) * (double)paramFloat5);
         }

         float localFloat9 = (float)Math.toRadians((double)localFloat7);
         localFloatArray[localInt++] = localFloat4 + (float)(Math.sin((double)localFloat9) * (double)paramFloat5);
         localFloatArray[localInt++] = localFloat5 + (float)(Math.cos((double)localFloat9) * (double)paramFloat5);
      }

      return localFloatArray;
   }

   public static void b(PoseStack paramPoseStack, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt) {
      if (paramFloat3 != 0.0F && paramFloat4 != 0.0F) {
         if (paramFloat3 < 0.0F) {
            paramFloat += paramFloat3;
            paramFloat3 = -paramFloat3;
         }

         if (paramFloat4 < 0.0F) {
            paramFloat2 += paramFloat4;
            paramFloat4 = -paramFloat4;
         }

         if (paramInt == 16777215) {
            paramInt = -1;
         }

         float localFloat = a(paramFloat3, paramFloat4, paramFloat5);
         if (localFloat <= 0.0F) {
            a(paramPoseStack, paramFloat, paramFloat2, paramFloat + paramFloat3, paramFloat2 + paramFloat4, paramInt);
         } else {
            float[] localFloatArray = a(paramFloat, paramFloat2, paramFloat3, paramFloat4, localFloat);
            Matrix4f localMatrix4f = paramPoseStack.last().pose();
            int color = paramInt;
             a(Mode.QUADS, RenderType.debugQuads(), consumer -> a(localMatrix4f, localFloatArray, color, consumer));
         }
      }
   }

   public static void b(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, int paramInt) {
      if (paramGuiGraphics != null && paramFloat3 != 0.0F && paramFloat4 != 0.0F) {
         if (paramFloat3 < 0.0F) {
            paramFloat += paramFloat3;
            paramFloat3 = -paramFloat3;
         }

         if (paramFloat4 < 0.0F) {
            paramFloat2 += paramFloat4;
            paramFloat4 = -paramFloat4;
         }

         if (paramInt == 16777215) {
            paramInt = -1;
         }

         float localFloat = a(paramFloat3, paramFloat4, paramFloat5);
         if (localFloat <= 0.0F) {
            b(paramGuiGraphics, paramFloat, paramFloat2, paramFloat + paramFloat3, paramFloat2 + paramFloat4, paramInt);
         } else {
            float[] localFloatArray = a(paramFloat, paramFloat2, paramFloat3, paramFloat4, localFloat);
            if (PolygonClipper.isMask()) {
               PolygonClipper.setMaskPolygon(localFloatArray);
               if (!PolygonClipper.shouldRenderMask()) {
                  return;
               }
            } else if (PolygonClipper.isClipping()) {
               float[] localFloatArray2 = PolygonClipper.clipPolygon(localFloatArray);
               if (localFloatArray2 == null || localFloatArray2.length < 6) {
                  return;
               }

               localFloatArray = localFloatArray2;
            }

            a(paramGuiGraphics, localFloatArray, paramInt);
         }
      }
   }

   private static void a(VertexConsumer paramVertexConsumer, Matrix4f paramMatrix4f, float[] paramFloatArray, int paramInt) {
      int localInt = paramFloatArray.length / 2;
      if (localInt >= 3) {
         float localFloat = paramFloatArray[0];
         float localFloat2 = paramFloatArray[1];
         float localFloat3 = paramFloatArray[(localInt - 1) * 2];
         float localFloat4 = paramFloatArray[(localInt - 1) * 2 + 1];

         for (int index = 0; index < localInt; index++) {
            float localFloat5 = paramFloatArray[index * 2];
            float localFloat6 = paramFloatArray[index * 2 + 1];
            paramVertexConsumer.addVertex(paramMatrix4f, localFloat, localFloat2, 0.0F).setColor(paramInt);
            paramVertexConsumer.addVertex(paramMatrix4f, localFloat3, localFloat4, 0.0F).setColor(paramInt);
            paramVertexConsumer.addVertex(paramMatrix4f, localFloat5, localFloat6, 0.0F).setColor(paramInt);
            paramVertexConsumer.addVertex(paramMatrix4f, localFloat, localFloat2, 0.0F).setColor(paramInt);
            localFloat3 = localFloat5;
            localFloat4 = localFloat6;
         }
      }
   }

   public static void b(PoseStack paramPoseStack) {
      a(b, paramPoseStack);
   }

   public static void a(AABB paramAABB, PoseStack paramPoseStack) {
      Matrix4f localMatrix4f = paramPoseStack.last().pose();
      a(Mode.QUADS, RenderType.debugQuads(), consumer -> b(localMatrix4f, paramAABB, consumer));
   }

   public static void c(PoseStack paramPoseStack) {
      b(b, paramPoseStack);
   }

   public static void b(AABB paramAABB, PoseStack paramPoseStack) {
      Matrix4f localMatrix4f = paramPoseStack.last().pose();
      a(Mode.DEBUG_LINES, RenderType.lines(), consumer -> a(localMatrix4f, paramAABB, consumer));
   }

   public static void a(AABB paramAABB, BufferBuilder paramBufferBuilder) {
      a(paramBufferBuilder, null, paramAABB, -1);
   }

   public static void b(AABB paramAABB, BufferBuilder paramBufferBuilder) {
      b(paramBufferBuilder, null, paramAABB, -1);
   }

   private static void a(VertexConsumer paramVertexConsumer, Matrix4f paramMatrix4f, AABB paramAABB, int paramInt) {
      float localFloat = (float)paramAABB.minX;
      float localFloat2 = (float)paramAABB.minY;
      float localFloat3 = (float)paramAABB.minZ;
      float localFloat4 = (float)paramAABB.maxX;
      float localFloat5 = (float)paramAABB.maxY;
      float localFloat6 = (float)paramAABB.maxZ;
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat2, localFloat3, localFloat4, localFloat2, localFloat3, localFloat4, localFloat2, localFloat6, localFloat, localFloat2, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat5, localFloat3, localFloat, localFloat5, localFloat6, localFloat4, localFloat5, localFloat6, localFloat4, localFloat5, localFloat3, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat2, localFloat3, localFloat, localFloat5, localFloat3, localFloat4, localFloat5, localFloat3, localFloat4, localFloat2, localFloat3, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat4, localFloat2, localFloat3, localFloat4, localFloat5, localFloat3, localFloat4, localFloat5, localFloat6, localFloat4, localFloat2, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat2, localFloat6, localFloat4, localFloat2, localFloat6, localFloat4, localFloat5, localFloat6, localFloat, localFloat5, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat2, localFloat3, localFloat, localFloat2, localFloat6, localFloat, localFloat5, localFloat6, localFloat, localFloat5, localFloat3, paramInt);
   }

   private static void b(VertexConsumer paramVertexConsumer, Matrix4f paramMatrix4f, AABB paramAABB, int paramInt) {
      float localFloat = (float)paramAABB.minX;
      float localFloat2 = (float)paramAABB.minY;
      float localFloat3 = (float)paramAABB.minZ;
      float localFloat4 = (float)paramAABB.maxX;
      float localFloat5 = (float)paramAABB.maxY;
      float localFloat6 = (float)paramAABB.maxZ;
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat2, localFloat3, localFloat4, localFloat2, localFloat3, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat4, localFloat2, localFloat3, localFloat4, localFloat2, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat4, localFloat2, localFloat6, localFloat, localFloat2, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat2, localFloat6, localFloat, localFloat2, localFloat3, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat2, localFloat3, localFloat, localFloat5, localFloat3, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat4, localFloat2, localFloat3, localFloat4, localFloat5, localFloat3, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat4, localFloat2, localFloat6, localFloat4, localFloat5, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat2, localFloat6, localFloat, localFloat5, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat5, localFloat3, localFloat4, localFloat5, localFloat3, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat4, localFloat5, localFloat3, localFloat4, localFloat5, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat4, localFloat5, localFloat6, localFloat, localFloat5, localFloat6, paramInt);
      a(paramVertexConsumer, paramMatrix4f, localFloat, localFloat5, localFloat6, localFloat, localFloat5, localFloat3, paramInt);
   }

   private static void a(
      VertexConsumer paramVertexConsumer,
      Matrix4f paramMatrix4f,
      float paramFloat,
      float paramFloat2,
      float paramFloat3,
      float paramFloat4,
      float paramFloat5,
      float paramFloat6,
      float paramFloat7,
      float paramFloat8,
      float paramFloat9,
      float paramFloat10,
      float paramFloat11,
      float paramFloat12,
      int paramInt
   ) {
      if (paramMatrix4f != null) {
         paramVertexConsumer.addVertex(paramMatrix4f, paramFloat, paramFloat2, paramFloat3).setColor(paramInt);
         paramVertexConsumer.addVertex(paramMatrix4f, paramFloat4, paramFloat5, paramFloat6).setColor(paramInt);
         paramVertexConsumer.addVertex(paramMatrix4f, paramFloat7, paramFloat8, paramFloat9).setColor(paramInt);
         paramVertexConsumer.addVertex(paramMatrix4f, paramFloat10, paramFloat11, paramFloat12).setColor(paramInt);
      } else {
         paramVertexConsumer.addVertex(paramFloat, paramFloat2, paramFloat3).setColor(paramInt);
         paramVertexConsumer.addVertex(paramFloat4, paramFloat5, paramFloat6).setColor(paramInt);
         paramVertexConsumer.addVertex(paramFloat7, paramFloat8, paramFloat9).setColor(paramInt);
         paramVertexConsumer.addVertex(paramFloat10, paramFloat11, paramFloat12).setColor(paramInt);
      }
   }

   private static void a(VertexConsumer paramVertexConsumer, Matrix4f paramMatrix4f, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, int paramInt) {
      float localFloat = paramFloat4 - paramFloat;
      float localFloat2 = paramFloat5 - paramFloat2;
      float localFloat3 = paramFloat6 - paramFloat3;
      float localFloat4 = (float)Math.sqrt((double)(localFloat * localFloat + localFloat2 * localFloat2 + localFloat3 * localFloat3));
      float localFloat5 = localFloat4 > 0.0F ? localFloat / localFloat4 : 1.0F;
      float localFloat6 = localFloat4 > 0.0F ? localFloat2 / localFloat4 : 0.0F;
      float localFloat7 = localFloat4 > 0.0F ? localFloat3 / localFloat4 : 0.0F;
      if (paramMatrix4f != null) {
         paramVertexConsumer.addVertex(paramMatrix4f, paramFloat, paramFloat2, paramFloat3).setColor(paramInt).setNormal(localFloat5, localFloat6, localFloat7);
         paramVertexConsumer.addVertex(paramMatrix4f, paramFloat4, paramFloat5, paramFloat6).setColor(paramInt).setNormal(localFloat5, localFloat6, localFloat7);
      } else {
         paramVertexConsumer.addVertex(paramFloat, paramFloat2, paramFloat3).setColor(paramInt).setNormal(localFloat5, localFloat6, localFloat7);
         paramVertexConsumer.addVertex(paramFloat4, paramFloat5, paramFloat6).setColor(paramInt).setNormal(localFloat5, localFloat6, localFloat7);
      }
   }

   public static boolean a(int paramInt, int paramInt2, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      return (float)paramInt > paramFloat && (float)paramInt < paramFloat3 && (float)paramInt2 > paramFloat2 && (float)paramInt2 < paramFloat4;
   }

   public static boolean b(int paramInt, int paramInt2, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      return (float)paramInt > paramFloat && (float)paramInt < paramFloat + paramFloat3 && (float)paramInt2 > paramFloat2 && (float)paramInt2 < paramFloat2 + paramFloat4;
   }

   public static void e(GuiGraphics paramGuiGraphics, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt) {
      c(paramGuiGraphics, paramFloat, paramFloat2, paramFloat + paramFloat3, paramFloat2 + paramFloat4, paramInt);
   }

   private static void a(Matrix4f paramMatrix4f, AABB paramAABB, VertexConsumer paramVertexConsumer) {
      b(paramVertexConsumer, paramMatrix4f, paramAABB, -1);
   }

   private static void b(Matrix4f paramMatrix4f, AABB paramAABB, VertexConsumer paramVertexConsumer) {
      a(paramVertexConsumer, paramMatrix4f, paramAABB, -1);
   }

   private static void a(Matrix4f paramMatrix4f, float[] paramFloatArray, int paramInt, VertexConsumer paramVertexConsumer) {
      a(paramVertexConsumer, paramMatrix4f, paramFloatArray, paramInt);
   }

   private static void a(Matrix4f paramMatrix4f, float paramFloat, float paramFloat2, int paramInt, float paramFloat3, float paramFloat4, float paramFloat5, VertexConsumer paramVertexConsumer) {
      paramVertexConsumer.addVertex(paramMatrix4f, paramFloat, paramFloat2, 0.0F).setColor(paramInt);
      paramVertexConsumer.addVertex(paramMatrix4f, paramFloat - paramFloat3, paramFloat2 + paramFloat4, 0.0F).setColor(paramInt);
      paramVertexConsumer.addVertex(paramMatrix4f, paramFloat, paramFloat2 + paramFloat5, 0.0F).setColor(paramInt);
      paramVertexConsumer.addVertex(paramMatrix4f, paramFloat + paramFloat3, paramFloat2 + paramFloat4, 0.0F).setColor(paramInt);
   }

   private static void a(Matrix4f paramMatrix4f, float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt, VertexConsumer paramVertexConsumer) {
      a(paramVertexConsumer, paramMatrix4f, paramFloat, paramFloat2, paramFloat3, paramFloat4, paramInt);
   }
}

