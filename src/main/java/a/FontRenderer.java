package a;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import org.apache.commons.io.output.ByteArrayOutputStream;
import org.lwjgl.BufferUtils;

public class FontRenderer {
   private final FontAtlas a;
   private float b = 1.0F;

   public FontRenderer(String paramString, int paramInt, int paramInt2, int paramInt3, int paramInt4) {
      InputStream localInputStream = this.getClass().getResourceAsStream("/assets/heypixel/VcX6svVqmeT8/fonts/" + paramString + ".ttf");
      if (localInputStream == null) {
         throw new RuntimeException("Font not found: " + paramString);
      } else {
         byte[] localByteArray;
         try {
            ByteArrayOutputStream localByteArrayOutputStream = new ByteArrayOutputStream();
            byte[] localByteArray2 = new byte[1024];

            int localInt;
            while ((localInt = localInputStream.read(localByteArray2)) != -1) {
               localByteArrayOutputStream.write(localByteArray2, 0, localInt);
            }

            localByteArray = localByteArrayOutputStream.toByteArray();
         } catch (IOException caughtIOException) {
            throw new RuntimeException("Failed to read font: " + paramString, caughtIOException);
         }

         ByteBuffer localByteBuffer = BufferUtils.createByteBuffer(localByteArray.length).put(localByteArray);
         ((Buffer)localByteBuffer).flip();
         this.a = new FontAtlas(localByteBuffer, paramInt, paramInt2, paramInt3, paramInt4, paramString);
      }
   }

   public void a(float paramFloat) {
      this.b = paramFloat;
   }

   public float a(String paramString, double paramDouble) {
      return (float)this.a(paramString, false, paramDouble);
   }

   public double a(String paramString, boolean paramBoolean, double paramDouble) {
      return paramString != null && !paramString.isEmpty() ? (this.a.a(paramString) + (double)(paramBoolean ? 0.5F : 0.0F)) * paramDouble : 0.0;
   }

   public double a(boolean paramBoolean, double paramDouble) {
      return (this.a.c() + (double)(paramBoolean ? 0.5F : 0.0F)) * paramDouble;
   }

   public double a(GuiGraphics paramGuiGraphics, String paramString, double paramDouble, double paramDouble2, Color paramColor, boolean paramBoolean, double paramDouble3) {
      double localDouble = this.a(paramString, paramBoolean, paramDouble3);
      ResourceLocation localResourceLocation = this.a.a();
      if (paramGuiGraphics != null && paramString != null && !paramString.isEmpty() && localResourceLocation != null && paramDouble3 != 0.0) {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft != null && localMinecraft.getTextureManager() != null) {
            AbstractTexture localAbstractTexture = localMinecraft.getTextureManager().getTexture(localResourceLocation);
            RoundedRectRenderState localRoundedRectRenderState = RoundedRectRenderState.a(this.a, localAbstractTexture.getTextureView(), paramGuiGraphics, paramString, paramDouble, paramDouble2, paramColor, paramBoolean, paramDouble3, this.b);
            if (localRoundedRectRenderState == null) {
               return localDouble;
            } else {
               paramGuiGraphics.submitGuiElementRenderState(localRoundedRectRenderState);
               return paramDouble + this.a.a(paramString) * paramDouble3;
            }
         } else {
            return localDouble;
         }
      } else {
         return localDouble;
      }
   }
}
