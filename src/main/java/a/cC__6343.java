package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.awt.Color;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2f;

public final class cC__6343 implements GuiElementRenderState {
   public static final Color a = new Color(60, 60, 60, 180);
   private static final int b = 4;
   private final RenderPipeline c;
   private final TextureSetup d;
   private final Matrix3x2f e;
   @Nullable
   private final ScreenRectangle f;
   @Nullable
   private final ScreenRectangle g;
   private final float[] h;
   private final int[] i;
   private final int j;

   private cC__6343(RenderPipeline var1, TextureSetup var2, Matrix3x2f var3, ScreenRectangle var4, float[] var5, int[] var6, int var7) {
      this.c = var1;
      this.d = var2;
      this.e = var3;
      this.f = var4;
      this.h = var5;
      this.i = var6;
      this.j = var7;
      this.g = a(var5, var7, var3, var4);
   }

   @Nullable
   public static cC__6343 a(
      b0 var0, GpuTextureView var1, GuiGraphics var2, String var3, double var4, double var6, Color var8, boolean var9, double var10, float var12
   ) {
      cD__6344 var13 = new cD__6344();
      if (var9) {
         var0.a(var13, var3, var4 + 0.5, var6 + 0.5, a, var10, true, var12);
      }

      var0.a(var13, var3, var4, var6, var8, var10, false, var12);
      return var13.c == 0
         ? null
         : new cC__6343(
            RenderPipelines.GUI_TEXTURED, TextureSetup.singleTexture(var1), new Matrix3x2f(var2.pose()), var2.peekScissorStack(), var13.a(), var13.b(), var13.c
         );
   }

   public void buildVertices(VertexConsumer var1) {
      for (int var2 = 0; var2 < this.j; var2++) {
         int var3 = var2 * 4;
         var1.addVertexWith2DPose(this.e, this.h[var3], this.h[var3 + 1]).setUv(this.h[var3 + 2], this.h[var3 + 3]).setColor(this.i[var2]);
      }
   }

   public RenderPipeline pipeline() {
      return this.c;
   }

   public TextureSetup textureSetup() {
      return this.d;
   }

   @Nullable
   public ScreenRectangle scissorArea() {
      return this.f;
   }

   @Nullable
   public ScreenRectangle bounds() {
      return this.g;
   }

   @Nullable
   private static ScreenRectangle a(float[] var0, int var1, Matrix3x2f var2, ScreenRectangle var3) {
      float var4 = Float.MAX_VALUE;
      float var5 = Float.MAX_VALUE;
      float var6 = -Float.MAX_VALUE;
      float var7 = -Float.MAX_VALUE;

      for (int var8 = 0; var8 < var1; var8++) {
         int var9 = var8 * 4;
         float var10 = var0[var9];
         float var11 = var0[var9 + 1];
         var4 = Math.min(var4, var10);
         var5 = Math.min(var5, var11);
         var6 = Math.max(var6, var10);
         var7 = Math.max(var7, var11);
      }

      ScreenRectangle var12 = new ScreenRectangle(Mth.floor(var4), Mth.floor(var5), Mth.ceil(var6) - Mth.floor(var4), Mth.ceil(var7) - Mth.floor(var5))
         .transformMaxBounds(var2);
      return var3 != null ? var3.intersection(var12) : var12;
   }
}
