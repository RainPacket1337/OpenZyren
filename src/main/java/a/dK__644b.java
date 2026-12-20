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

public class dK__644b {
   private static final Minecraft a = Minecraft.getInstance();
   private static final AABB b = new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
   private static final int c = 45;

   private static int a(int var0) {
      return cc__6363.a(var0 >> 24 & 0xFF, 0, 255);
   }

   private static int b(int var0) {
      return cc__6363.a(var0 >> 16 & 0xFF, 0, 255);
   }

   private static int c(int var0) {
      return cc__6363.a(var0 >> 8 & 0xFF, 0, 255);
   }

   private static int d(int var0) {
      return cc__6363.a(var0 & 0xFF, 0, 255);
   }

   public static int a(int var0, float var1) {
      int var2 = cc__6363.a((int)(var1 * 255.0F), 0, 255);
      return ARGB.color(var2, b(var0), c(var0), d(var0));
   }

   public static int a(int var0, float var1, float var2, float var3) {
      float var4 = (float)((System.currentTimeMillis() + (long)var0) % (long)((int)var3)) / var3;
      return Color.HSBtoRGB(var4, var1, var2);
   }

   private static void a(Mode var0, RenderType var1, dL__644c var2) {
      a(var0, DefaultVertexFormat.POSITION_COLOR, var1, var2);
   }

   private static void a(Mode var0, VertexFormat var1, RenderType var2, dL__644c var3) {
      BufferBuilder var4 = Tesselator.getInstance().begin(var0, var1);
      var3.b(var4);
      MeshData var5 = var4.build();
      if (var5 != null) {
         var2.draw(var5);
      }
   }

   private static void a(Matrix4f var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = Math.min(var1, var3);
      float var7 = Math.max(var1, var3);
      float var8 = Math.min(var2, var4);
      float var9 = Math.max(var2, var4);
      a(Mode.QUADS, RenderType.debugQuads(), consumer -> a(var0, var6, var8, var7, var9, var5, consumer));
   }

   private static void a(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, int var6) {
      var0.addVertex(var1, var2, var3, 0.0F).setColor(var6);
      var0.addVertex(var1, var2, var5, 0.0F).setColor(var6);
      var0.addVertex(var1, var4, var5, 0.0F).setColor(var6);
      var0.addVertex(var1, var4, var3, 0.0F).setColor(var6);
   }

   private static void a(GuiGraphics var0, Matrix3x2f var1, float var2, float var3, float var4, float var5, int var6) {
      int var7 = Math.round(Math.min(var2, var4));
      int var8 = Math.round(Math.min(var3, var5));
      int var9 = Math.round(Math.max(var2, var4));
      int var10 = Math.round(Math.max(var3, var5));
      var0.submitGuiElementRenderState(
         new ColoredRectangleRenderState(RenderPipelines.GUI, TextureSetup.noTexture(), var1, var7, var8, var9, var10, var6, var6, var0.peekScissorStack())
      );
   }

   private static void a(GuiGraphics var0, float[] var1, int var2) {
      if (var1 != null && var1.length >= 6) {
         var0.submitGuiElementRenderState(new cd__6364(var1, new Matrix3x2f(var0.pose()), var2, var0.peekScissorStack()));
      }
   }

   private static float[] a(float var0, float var1, float var2, float var3) {
      return new float[]{var0, var3, var2, var3, var2, var1, var0, var1};
   }

   private static void b(GuiGraphics var0, float var1, float var2, float var3, float var4, int var5) {
      if (var0 != null) {
         float var6 = Math.min(var1, var3);
         float var7 = Math.max(var1, var3);
         float var8 = Math.min(var2, var4);
         float var9 = Math.max(var2, var4);
         float[] var10 = a(var6, var8, var7, var9);
         if (cu__6375.b()) {
            cu__6375.a(var10);
            if (!cu__6375.c()) {
               return;
            }
         } else if (cu__6375.d()) {
            float[] var11 = cu__6375.b(var10);
            if (var11 == null || var11.length < 6) {
               return;
            }

            if (var11 != var10) {
               a(var0, var11, var5);
               return;
            }
         }

         a(var0, new Matrix3x2f(var0.pose()), var6, var8, var7, var9, var5);
      }
   }

   public static BlockPos a() {
      Camera var0 = a.getEntityRenderDispatcher().camera;
      return var0.getBlockPosition();
   }

   public static Vec3 b() {
      Camera var0 = a.getEntityRenderDispatcher().camera;
      return var0.getPosition();
   }

   public static bz__627a c() {
      return bz__627a.a(a());
   }

   public static void a(PoseStack var0) {
      a(var0, c());
   }

   public static void a(PoseStack var0, bz__627a var1) {
      Vec3 var2 = var1.b().subtract(b());
      var0.translate(var2.x, var2.y, var2.z);
   }

   public static void a(PoseStack var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      Matrix4f var7 = var0.last().pose();
      float var8 = var3 / var4;
      float var9 = var3 / var5;
      a(Mode.TRIANGLE_FAN, RenderType.debugTriangleFan(), consumer -> a(var7, var1, var2, var6, var8, var3, var9, consumer));
   }

   public static void a(GuiGraphics var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      if (var0 != null) {
         float var7 = var3 / var4;
         float var8 = var3 / var5;
         a(var0, new Matrix3x2f(var0.pose()), var1 - var7, var2, var1 + var7, var2 + Math.max(var3, var8), var6);
      }
   }

   public static void a(PoseStack var0, float var1, float var2, float var3, float var4, int var5) {
      a(var0.last().pose(), var1, var2, var3, var4, var5);
   }

   public static void c(GuiGraphics var0, float var1, float var2, float var3, float var4, int var5) {
      b(var0, var1, var2, var3, var4, var5);
   }

   public static void b(PoseStack var0, float var1, float var2, float var3, float var4, int var5) {
      a(var0.last().pose(), var1, var2, var1 + var3, var2 + var4, var5);
   }

   public static void d(GuiGraphics var0, float var1, float var2, float var3, float var4, int var5) {
      b(var0, var1, var2, var1 + var3, var2 + var4, var5);
   }

   private static float a(float var0, float var1, float var2) {
      float var3 = Math.max(var2, 0.0F);
      if (var3 > var0 / 2.0F) {
         var3 = var0 / 2.0F;
      }

      if (var3 > var1 / 2.0F) {
         var3 = var1 / 2.0F;
      }

      return var3;
   }

   private static float[] a(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var0 + var2;
      float var6 = var1 + var3;
      float[][] var7 = new float[][]{{var5 - var4, var6 - var4}, {var5 - var4, var1 + var4}, {var0 + var4, var1 + var4}, {var0 + var4, var6 - var4}};
      float[] var8 = new float[368];
      int var9 = 0;
      float var10 = 90.0F / (float)Math.max(1, 45);

      for (int var11 = 0; var11 < 4; var11++) {
         float var12 = var7[var11][0];
         float var13 = var7[var11][1];
         float var14 = (float)var11 * 90.0F;
         float var15 = var14 + 90.0F;

         for (float var16 = var14; var16 < var15; var16 += var10) {
            float var17 = (float)Math.toRadians((double)var16);
            var8[var9++] = var12 + (float)(Math.sin((double)var17) * (double)var4);
            var8[var9++] = var13 + (float)(Math.cos((double)var17) * (double)var4);
         }

         float var20 = (float)Math.toRadians((double)var15);
         var8[var9++] = var12 + (float)(Math.sin((double)var20) * (double)var4);
         var8[var9++] = var13 + (float)(Math.cos((double)var20) * (double)var4);
      }

      return var8;
   }

   public static void b(PoseStack var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      if (var3 != 0.0F && var4 != 0.0F) {
         if (var3 < 0.0F) {
            var1 += var3;
            var3 = -var3;
         }

         if (var4 < 0.0F) {
            var2 += var4;
            var4 = -var4;
         }

         if (var6 == 16777215) {
            var6 = -1;
         }

         float var7 = a(var3, var4, var5);
         if (var7 <= 0.0F) {
            a(var0, var1, var2, var1 + var3, var2 + var4, var6);
         } else {
            float[] var13 = a(var1, var2, var3, var4, var7);
            Matrix4f var14 = var0.last().pose();
            int color = var6;
             a(Mode.QUADS, RenderType.debugQuads(), consumer -> a(var14, var13, color, consumer));
         }
      }
   }

   public static void b(GuiGraphics var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      if (var0 != null && var3 != 0.0F && var4 != 0.0F) {
         if (var3 < 0.0F) {
            var1 += var3;
            var3 = -var3;
         }

         if (var4 < 0.0F) {
            var2 += var4;
            var4 = -var4;
         }

         if (var6 == 16777215) {
            var6 = -1;
         }

         float var7 = a(var3, var4, var5);
         if (var7 <= 0.0F) {
            b(var0, var1, var2, var1 + var3, var2 + var4, var6);
         } else {
            float[] var8 = a(var1, var2, var3, var4, var7);
            if (cu__6375.b()) {
               cu__6375.a(var8);
               if (!cu__6375.c()) {
                  return;
               }
            } else if (cu__6375.d()) {
               float[] var9 = cu__6375.b(var8);
               if (var9 == null || var9.length < 6) {
                  return;
               }

               var8 = var9;
            }

            a(var0, var8, var6);
         }
      }
   }

   private static void a(VertexConsumer var0, Matrix4f var1, float[] var2, int var3) {
      int var4 = var2.length / 2;
      if (var4 >= 3) {
         float var5 = var2[0];
         float var6 = var2[1];
         float var7 = var2[(var4 - 1) * 2];
         float var8 = var2[(var4 - 1) * 2 + 1];

         for (int var9 = 0; var9 < var4; var9++) {
            float var10 = var2[var9 * 2];
            float var11 = var2[var9 * 2 + 1];
            var0.addVertex(var1, var5, var6, 0.0F).setColor(var3);
            var0.addVertex(var1, var7, var8, 0.0F).setColor(var3);
            var0.addVertex(var1, var10, var11, 0.0F).setColor(var3);
            var0.addVertex(var1, var5, var6, 0.0F).setColor(var3);
            var7 = var10;
            var8 = var11;
         }
      }
   }

   public static void b(PoseStack var0) {
      a(b, var0);
   }

   public static void a(AABB var0, PoseStack var1) {
      Matrix4f var2 = var1.last().pose();
      a(Mode.QUADS, RenderType.debugQuads(), consumer -> b(var2, var0, consumer));
   }

   public static void c(PoseStack var0) {
      b(b, var0);
   }

   public static void b(AABB var0, PoseStack var1) {
      Matrix4f var2 = var1.last().pose();
      a(Mode.DEBUG_LINES, RenderType.lines(), consumer -> a(var2, var0, consumer));
   }

   public static void a(AABB var0, BufferBuilder var1) {
      a(var1, null, var0, -1);
   }

   public static void b(AABB var0, BufferBuilder var1) {
      b(var1, null, var0, -1);
   }

   private static void a(VertexConsumer var0, Matrix4f var1, AABB var2, int var3) {
      float var4 = (float)var2.minX;
      float var5 = (float)var2.minY;
      float var6 = (float)var2.minZ;
      float var7 = (float)var2.maxX;
      float var8 = (float)var2.maxY;
      float var9 = (float)var2.maxZ;
      a(var0, var1, var4, var5, var6, var7, var5, var6, var7, var5, var9, var4, var5, var9, var3);
      a(var0, var1, var4, var8, var6, var4, var8, var9, var7, var8, var9, var7, var8, var6, var3);
      a(var0, var1, var4, var5, var6, var4, var8, var6, var7, var8, var6, var7, var5, var6, var3);
      a(var0, var1, var7, var5, var6, var7, var8, var6, var7, var8, var9, var7, var5, var9, var3);
      a(var0, var1, var4, var5, var9, var7, var5, var9, var7, var8, var9, var4, var8, var9, var3);
      a(var0, var1, var4, var5, var6, var4, var5, var9, var4, var8, var9, var4, var8, var6, var3);
   }

   private static void b(VertexConsumer var0, Matrix4f var1, AABB var2, int var3) {
      float var4 = (float)var2.minX;
      float var5 = (float)var2.minY;
      float var6 = (float)var2.minZ;
      float var7 = (float)var2.maxX;
      float var8 = (float)var2.maxY;
      float var9 = (float)var2.maxZ;
      a(var0, var1, var4, var5, var6, var7, var5, var6, var3);
      a(var0, var1, var7, var5, var6, var7, var5, var9, var3);
      a(var0, var1, var7, var5, var9, var4, var5, var9, var3);
      a(var0, var1, var4, var5, var9, var4, var5, var6, var3);
      a(var0, var1, var4, var5, var6, var4, var8, var6, var3);
      a(var0, var1, var7, var5, var6, var7, var8, var6, var3);
      a(var0, var1, var7, var5, var9, var7, var8, var9, var3);
      a(var0, var1, var4, var5, var9, var4, var8, var9, var3);
      a(var0, var1, var4, var8, var6, var7, var8, var6, var3);
      a(var0, var1, var7, var8, var6, var7, var8, var9, var3);
      a(var0, var1, var7, var8, var9, var4, var8, var9, var3);
      a(var0, var1, var4, var8, var9, var4, var8, var6, var3);
   }

   private static void a(
      VertexConsumer var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      int var14
   ) {
      if (var1 != null) {
         var0.addVertex(var1, var2, var3, var4).setColor(var14);
         var0.addVertex(var1, var5, var6, var7).setColor(var14);
         var0.addVertex(var1, var8, var9, var10).setColor(var14);
         var0.addVertex(var1, var11, var12, var13).setColor(var14);
      } else {
         var0.addVertex(var2, var3, var4).setColor(var14);
         var0.addVertex(var5, var6, var7).setColor(var14);
         var0.addVertex(var8, var9, var10).setColor(var14);
         var0.addVertex(var11, var12, var13).setColor(var14);
      }
   }

   private static void a(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      float var9 = var5 - var2;
      float var10 = var6 - var3;
      float var11 = var7 - var4;
      float var12 = (float)Math.sqrt((double)(var9 * var9 + var10 * var10 + var11 * var11));
      float var13 = var12 > 0.0F ? var9 / var12 : 1.0F;
      float var14 = var12 > 0.0F ? var10 / var12 : 0.0F;
      float var15 = var12 > 0.0F ? var11 / var12 : 0.0F;
      if (var1 != null) {
         var0.addVertex(var1, var2, var3, var4).setColor(var8).setNormal(var13, var14, var15);
         var0.addVertex(var1, var5, var6, var7).setColor(var8).setNormal(var13, var14, var15);
      } else {
         var0.addVertex(var2, var3, var4).setColor(var8).setNormal(var13, var14, var15);
         var0.addVertex(var5, var6, var7).setColor(var8).setNormal(var13, var14, var15);
      }
   }

   public static boolean a(int var0, int var1, float var2, float var3, float var4, float var5) {
      return (float)var0 > var2 && (float)var0 < var4 && (float)var1 > var3 && (float)var1 < var5;
   }

   public static boolean b(int var0, int var1, float var2, float var3, float var4, float var5) {
      return (float)var0 > var2 && (float)var0 < var2 + var4 && (float)var1 > var3 && (float)var1 < var3 + var5;
   }

   public static void e(GuiGraphics var0, float var1, float var2, float var3, float var4, int var5) {
      c(var0, var1, var2, var1 + var3, var2 + var4, var5);
   }

   private static void a(Matrix4f var0, AABB var1, VertexConsumer var2) {
      b(var2, var0, var1, -1);
   }

   private static void b(Matrix4f var0, AABB var1, VertexConsumer var2) {
      a(var2, var0, var1, -1);
   }

   private static void a(Matrix4f var0, float[] var1, int var2, VertexConsumer var3) {
      a(var3, var0, var1, var2);
   }

   private static void a(Matrix4f var0, float var1, float var2, int var3, float var4, float var5, float var6, VertexConsumer var7) {
      var7.addVertex(var0, var1, var2, 0.0F).setColor(var3);
      var7.addVertex(var0, var1 - var4, var2 + var5, 0.0F).setColor(var3);
      var7.addVertex(var0, var1, var2 + var6, 0.0F).setColor(var3);
      var7.addVertex(var0, var1 + var4, var2 + var5, 0.0F).setColor(var3);
   }

   private static void a(Matrix4f var0, float var1, float var2, float var3, float var4, int var5, VertexConsumer var6) {
      a(var6, var0, var1, var2, var3, var4, var5);
   }
}

