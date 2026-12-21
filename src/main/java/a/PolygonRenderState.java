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

public final class PolygonRenderState implements GuiElementRenderState {
   private final float[] a;
   private final Matrix3x2f b;
   private final int c;
   @Nullable
   private final ScreenRectangle d;
   @Nullable
   private final ScreenRectangle e;
   private final RenderPipeline f = RenderPipelines.GUI;
   private final TextureSetup g = TextureSetup.noTexture();

   public PolygonRenderState(float[] paramFloatArray, Matrix3x2f paramMatrix3x2f, int paramInt, ScreenRectangle paramScreenRectangle) {
      this.a = paramFloatArray;
      this.b = paramMatrix3x2f;
      this.c = paramInt;
      this.d = paramScreenRectangle;
      this.e = a(paramFloatArray, paramMatrix3x2f, paramScreenRectangle);
   }

   @Nullable
   private static ScreenRectangle a(float[] paramFloatArray, Matrix3x2f paramMatrix3x2f, ScreenRectangle paramScreenRectangle) {
      int localInt = paramFloatArray.length / 2;
      if (localInt < 3) {
         return null;
      } else {
         float localFloat = Float.MAX_VALUE;
         float localFloat2 = Float.MAX_VALUE;
         float localFloat3 = -Float.MAX_VALUE;
         float localFloat4 = -Float.MAX_VALUE;

         for (int index = 0; index < localInt; index++) {
            float localFloat5 = paramFloatArray[index * 2];
            float localFloat6 = paramFloatArray[index * 2 + 1];
            localFloat = Math.min(localFloat, localFloat5);
            localFloat2 = Math.min(localFloat2, localFloat6);
            localFloat3 = Math.max(localFloat3, localFloat5);
            localFloat4 = Math.max(localFloat4, localFloat6);
         }

         ScreenRectangle localScreenRectangle = new ScreenRectangle(Mth.floor(localFloat), Mth.floor(localFloat2), Mth.ceil(localFloat3 - localFloat), Mth.ceil(localFloat4 - localFloat2)).transformMaxBounds(paramMatrix3x2f);
         return paramScreenRectangle != null ? paramScreenRectangle.intersection(localScreenRectangle) : localScreenRectangle;
      }
   }

   public void buildVertices(VertexConsumer paramVertexConsumer) {
      int localInt = this.a.length / 2;
      if (localInt >= 3) {
         float localFloat = this.a[0];
         float localFloat2 = this.a[1];
         float localFloat3 = this.a[(localInt - 1) * 2];
         float localFloat4 = this.a[(localInt - 1) * 2 + 1];

         for (int index = 0; index < localInt; index++) {
            float localFloat5 = this.a[index * 2];
            float localFloat6 = this.a[index * 2 + 1];
            paramVertexConsumer.addVertexWith2DPose(this.b, localFloat, localFloat2).setColor(this.c);
            paramVertexConsumer.addVertexWith2DPose(this.b, localFloat3, localFloat4).setColor(this.c);
            paramVertexConsumer.addVertexWith2DPose(this.b, localFloat5, localFloat6).setColor(this.c);
            paramVertexConsumer.addVertexWith2DPose(this.b, localFloat, localFloat2).setColor(this.c);
            localFloat3 = localFloat5;
            localFloat4 = localFloat6;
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
