package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import javax.annotation.Nullable;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2f;

public final class cd__6364 implements GuiElementRenderState {
   private final float[] a;
   private final Matrix3x2f b;
   private final int c;
   @Nullable
   private final ScreenRectangle d;
   @Nullable
   private final ScreenRectangle e;
   private final RenderPipeline f = RenderPipelines.GUI;
   private final TextureSetup g = TextureSetup.noTexture();

   public cd__6364(float[] var1, Matrix3x2f var2, int var3, ScreenRectangle var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = a(var1, var2, var4);
   }

   @Nullable
   private static ScreenRectangle a(float[] var0, Matrix3x2f var1, ScreenRectangle var2) {
      int var3 = var0.length / 2;
      if (var3 < 3) {
         return null;
      } else {
         float var4 = Float.MAX_VALUE;
         float var5 = Float.MAX_VALUE;
         float var6 = -Float.MAX_VALUE;
         float var7 = -Float.MAX_VALUE;

         for (int var8 = 0; var8 < var3; var8++) {
            float var9 = var0[var8 * 2];
            float var10 = var0[var8 * 2 + 1];
            var4 = Math.min(var4, var9);
            var5 = Math.min(var5, var10);
            var6 = Math.max(var6, var9);
            var7 = Math.max(var7, var10);
         }

         ScreenRectangle var11 = new ScreenRectangle(Mth.floor(var4), Mth.floor(var5), Mth.ceil(var6 - var4), Mth.ceil(var7 - var5)).transformMaxBounds(var1);
         return var2 != null ? var2.intersection(var11) : var11;
      }
   }

   public void buildVertices(VertexConsumer var1) {
      int var2 = this.a.length / 2;
      if (var2 >= 3) {
         float var3 = this.a[0];
         float var4 = this.a[1];
         float var5 = this.a[(var2 - 1) * 2];
         float var6 = this.a[(var2 - 1) * 2 + 1];

         for (int var7 = 0; var7 < var2; var7++) {
            float var8 = this.a[var7 * 2];
            float var9 = this.a[var7 * 2 + 1];
            var1.addVertexWith2DPose(this.b, var3, var4).setColor(this.c);
            var1.addVertexWith2DPose(this.b, var5, var6).setColor(this.c);
            var1.addVertexWith2DPose(this.b, var8, var9).setColor(this.c);
            var1.addVertexWith2DPose(this.b, var3, var4).setColor(this.c);
            var5 = var8;
            var6 = var9;
         }
      }
   }

   public RenderPipeline pipeline() {
      return this.f;
   }

   public TextureSetup textureSetup() {
      return this.g;
   }

   @Nullable
   public ScreenRectangle scissorArea() {
      return this.d;
   }

   @Nullable
   public ScreenRectangle bounds() {
      return this.e;
   }
}
