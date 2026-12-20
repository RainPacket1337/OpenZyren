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

public class bK__624b {
   private final b0 a;
   private float b = 1.0F;

   public bK__624b(String var1, int var2, int var3, int var4, int var5) {
      InputStream var6 = this.getClass().getResourceAsStream("/assets/heypixel/VcX6svVqmeT8/fonts/" + var1 + ".ttf");
      if (var6 == null) {
         throw new RuntimeException("Font not found: " + var1);
      } else {
         byte[] var7;
         try {
            ByteArrayOutputStream var8 = new ByteArrayOutputStream();
            byte[] var9 = new byte[1024];

            int var10;
            while ((var10 = var6.read(var9)) != -1) {
               var8.write(var9, 0, var10);
            }

            var7 = var8.toByteArray();
         } catch (IOException var11) {
            throw new RuntimeException("Failed to read font: " + var1, var11);
         }

         ByteBuffer var12 = BufferUtils.createByteBuffer(var7.length).put(var7);
         ((Buffer)var12).flip();
         this.a = new b0(var12, var2, var3, var4, var5, var1);
      }
   }

   public void a(float var1) {
      this.b = var1;
   }

   public float a(String var1, double var2) {
      return (float)this.a(var1, false, var2);
   }

   public double a(String var1, boolean var2, double var3) {
      return var1 != null && !var1.isEmpty() ? (this.a.a(var1) + (double)(var2 ? 0.5F : 0.0F)) * var3 : 0.0;
   }

   public double a(boolean var1, double var2) {
      return (this.a.c() + (double)(var1 ? 0.5F : 0.0F)) * var2;
   }

   public double a(GuiGraphics var1, String var2, double var3, double var5, Color var7, boolean var8, double var9) {
      double var11 = this.a(var2, var8, var9);
      ResourceLocation var13 = this.a.a();
      if (var1 != null && var2 != null && !var2.isEmpty() && var13 != null && var9 != 0.0) {
         Minecraft var14 = Minecraft.getInstance();
         if (var14 != null && var14.getTextureManager() != null) {
            AbstractTexture var15 = var14.getTextureManager().getTexture(var13);
            cC__6343 var16 = cC__6343.a(this.a, var15.getTextureView(), var1, var2, var3, var5, var7, var8, var9, this.b);
            if (var16 == null) {
               return var11;
            } else {
               var1.submitGuiElementRenderState(var16);
               return var3 + this.a.a(var2) * var9;
            }
         } else {
            return var11;
         }
      } else {
         return var11;
      }
   }
}
