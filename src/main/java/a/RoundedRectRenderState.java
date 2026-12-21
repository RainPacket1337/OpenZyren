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

public final class RoundedRectRenderState implements GuiElementRenderState {
   public static final Color color = new Color(60, 60, 60, 180);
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

   private RoundedRectRenderState(RenderPipeline paramRenderPipeline, TextureSetup paramTextureSetup, Matrix3x2f paramMatrix3x2f, ScreenRectangle paramScreenRectangle, float[] paramFloatArray, int[] paramIntArray, int paramInt) {
      this.c = paramRenderPipeline;
      this.d = paramTextureSetup;
      this.e = paramMatrix3x2f;
      this.f = paramScreenRectangle;
      this.h = paramFloatArray;
      this.i = paramIntArray;
      this.j = paramInt;
      this.g = a(paramFloatArray, paramInt, paramMatrix3x2f, paramScreenRectangle);
   }

   @Nullable
   public static RoundedRectRenderState a(
      FontAtlas paramFontAtlas, GpuTextureView paramGpuTextureView, GuiGraphics paramGuiGraphics, String paramString, double paramDouble, double paramDouble2, Color paramColor, boolean paramBoolean, double paramDouble3, float paramFloat
   ) {
      RectangleBatch localRectangleBatch = new RectangleBatch();
      if (paramBoolean) {
         paramFontAtlas.a(localRectangleBatch, paramString, paramDouble + 0.5, paramDouble2 + 0.5, color, paramDouble3, true, paramFloat);
      }

      paramFontAtlas.a(localRectangleBatch, paramString, paramDouble, paramDouble2, paramColor, paramDouble3, false, paramFloat);
      return localRectangleBatch.c == 0
         ? null
         : new RoundedRectRenderState(
            RenderPipelines.GUI_TEXTURED, TextureSetup.singleTexture(paramGpuTextureView), new Matrix3x2f(paramGuiGraphics.pose()), paramGuiGraphics.peekScissorStack(), localRectangleBatch.a(), localRectangleBatch.b(), localRectangleBatch.c
         );
   }

   public void buildVertices(VertexConsumer paramVertexConsumer) {
      for (int index = 0; index < this.j; index++) {
         int localInt = index * 4;
         paramVertexConsumer.addVertexWith2DPose(this.e, this.h[localInt], this.h[localInt + 1]).setUv(this.h[localInt + 2], this.h[localInt + 3]).setColor(this.i[index]);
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
   private static ScreenRectangle a(float[] paramFloatArray, int paramInt, Matrix3x2f paramMatrix3x2f, ScreenRectangle paramScreenRectangle) {
      float localFloat = Float.MAX_VALUE;
      float localFloat2 = Float.MAX_VALUE;
      float localFloat3 = -Float.MAX_VALUE;
      float localFloat4 = -Float.MAX_VALUE;

      for (int index = 0; index < paramInt; index++) {
         int localInt = index * 4;
         float localFloat5 = paramFloatArray[localInt];
         float localFloat6 = paramFloatArray[localInt + 1];
         localFloat = Math.min(localFloat, localFloat5);
         localFloat2 = Math.min(localFloat2, localFloat6);
         localFloat3 = Math.max(localFloat3, localFloat5);
         localFloat4 = Math.max(localFloat4, localFloat6);
      }

      ScreenRectangle localScreenRectangle = new ScreenRectangle(Mth.floor(localFloat), Mth.floor(localFloat2), Mth.ceil(localFloat3) - Mth.floor(localFloat), Mth.ceil(localFloat4) - Mth.floor(localFloat2))
         .transformMaxBounds(paramMatrix3x2f);
      return paramScreenRectangle != null ? paramScreenRectangle.intersection(localScreenRectangle) : localScreenRectangle;
   }
}
