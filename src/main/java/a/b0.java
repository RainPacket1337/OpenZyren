package a;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.stb.STBTTPackedchar.Buffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import tech.mixin.accessors.NativeImageAccessor;

public class b0 {
   private final int a;
   private final float b;
   private final float c;
   private final cw__6377[] d;
   private final int e;
   private final int f;
   private final HashMap<String, Double> g = new HashMap<>();
   private ResourceLocation h;

   public b0(ByteBuffer var1, int var2, int var3, int var4, int var5) {
      this(var1, var2, var3, var4, var5, null);
   }

   public b0(ByteBuffer var1, int var2, int var3, int var4, int var5, String var6) {
      this.a = var2;
      this.e = var3;
      this.f = var5;
      STBTTFontinfo var7 = STBTTFontinfo.create();
      STBTruetype.stbtt_InitFont(var7, var1);
      this.d = new cw__6377[var4 + 1 - var3];
      Buffer var8 = STBTTPackedchar.create(this.d.length);
      ByteBuffer var9 = BufferUtils.createByteBuffer(var5 * var5);
      STBTTPackContext var10 = STBTTPackContext.create();
      STBTruetype.stbtt_PackBegin(var10, var9, var5, var5, 0, 1);
      STBTruetype.stbtt_PackSetOversampling(var10, 2, 2);
      STBTruetype.stbtt_PackFontRange(var10, var1, 0, (float)var2, this.e, var8);
      STBTruetype.stbtt_PackEnd(var10);
      this.b = STBTruetype.stbtt_ScaleForPixelHeight(var7, (float)var2);
      MemoryStack var11 = MemoryStack.stackPush();

      try {
         IntBuffer var12 = var11.mallocInt(1);
         STBTruetype.stbtt_GetFontVMetrics(var7, var12, null, null);
         this.c = (float)var12.get(0);
      } catch (Throwable var17) {
         if (var11 != null) {
            try {
               var11.close();
            } catch (Throwable var16) {
               var17.addSuppressed(var16);
            }
         }

         throw var17;
      }

      if (var11 != null) {
         var11.close();
      }

      for (int var18 = 0; var18 < this.d.length; var18++) {
         STBTTPackedchar var13 = (STBTTPackedchar)var8.get(var18);
         float var14 = 1.0F / (float)var5;
         float var15 = 1.0F / (float)var5;
         this.d[var18] = new cw__6377(
            var13.xoff(),
            var13.yoff(),
            var13.xoff2(),
            var13.yoff2(),
            (float)var13.x0() * var14,
            (float)var13.y0() * var15,
            (float)var13.x1() * var14,
            (float)var13.y1() * var15,
            var13.xadvance()
         );
      }

      if (var6 != null) {
         this.h = this.a(var6, var9, var5);
      }
   }

   private ResourceLocation a(String var1, ByteBuffer var2, int var3) {
      NativeImage var4 = null;

      try {
         Minecraft var5 = Minecraft.getInstance();
         if (var5 != null && var5.getTextureManager() != null) {
            var4 = new NativeImage(Format.RGBA, var3, var3, false);
            long var6 = ((NativeImageAccessor)(Object)var4).getPixels();
            ByteBuffer var8 = var2.duplicate();
            var8.clear();

            for (int var9 = 0; var9 < var3 * var3; var9++) {
               int var10 = var8.get(var9) & 255;
               MemoryUtil.memPutInt(var6 + (long)var9 * 4L, var10 << 24 | 16777215);
            }

            ResourceLocation var12 = ResourceLocation.fromNamespaceAndPath("naven", "font/" + var1);
            DynamicTexture var13 = new DynamicTexture(() -> b0.b(var1), var4);
            var4 = null;
            var13.setFilter(true, false);
            var5.getTextureManager().register(var12, var13);
            return var12;
         } else {
            System.err.println("[Naven] Cannot register font atlas texture - texture manager unavailable: " + var1);
            return null;
         }
      } catch (Throwable var11) {
         if (var4 != null) {
            var4.close();
         }

         System.err.println("[Naven] Failed to register font atlas texture " + var1 + ": " + var11);
         var11.printStackTrace(System.err);
         return null;
      }
   }

   public ResourceLocation a() {
      return this.h;
   }

   public int b() {
      return this.f;
   }

   private int a(int var1) {
      return var1 >= 0 && var1 < this.d.length ? var1 : 0;
   }

   public double a(String var1) {
      if (this.g.containsKey(var1)) {
         return this.g.get(var1);
      } else {
         double var2 = 0.0;

         for (int var4 = 0; var4 < var1.length(); var4++) {
            int var5 = var1.charAt(var4) - this.e;
            if (var5 == 167 && var4 + 1 < var1.length()) {
               char var8 = var1.charAt(var4 + 1);
               if ((var8 == 'x' || var8 == 'X') && a(var1, var4)) {
                  var4 += 13;
               } else {
                  var4++;
               }
            } else {
               var5 = this.a(var5);
               cw__6377 var6 = this.d[var5];
               var2 += (double)var6.i;
            }
         }

         this.g.put(var1, var2);
         return var2;
      }
   }

   public double c() {
      return (double)this.a;
   }

   public double a(b1 var1, String var2, double var3, double var5, Color var7, double var8, boolean var10, float var11) {
      Color var12 = var7;
      var5 += (double)(this.c * this.b) * var8;

      for (int var13 = 0; var13 < var2.length(); var13++) {
         int var14 = var2.charAt(var13) - this.e;
         if (var14 == 167 && var13 + 1 < var2.length()) {
            char var19 = var2.charAt(var13 + 1);
            if ((var19 == 'x' || var19 == 'X') && a(var2, var13)) {
               if (!var10) {
                  int var21 = b(var2, var13);
                  if (var21 != -1) {
                     var12 = new Color(var21);
                  }
               }

               var13 += 13;
            } else {
               ChatFormatting var20 = ChatFormatting.getByCode(var19);
               if (var20 != null && !var10) {
                  if (var20 == ChatFormatting.RESET) {
                     var12 = var7;
                  } else if (var20.isColor()) {
                     var12 = new Color(var20.getColor());
                  }
               }

               var13++;
            }
         } else {
            var14 = this.a(var14);
            cw__6377 var15 = this.d[var14];
            int var16 = a(var12, var11);
            var1.a(var3 + (double)var15.a * var8, var5 + (double)var15.b * var8, (double)var15.e, (double)var15.f, var16);
            var1.a(var3 + (double)var15.a * var8, var5 + (double)var15.d * var8, (double)var15.e, (double)var15.h, var16);
            var1.a(var3 + (double)var15.c * var8, var5 + (double)var15.d * var8, (double)var15.g, (double)var15.h, var16);
            var1.a(var3 + (double)var15.c * var8, var5 + (double)var15.b * var8, (double)var15.g, (double)var15.f, var16);
            var3 += (double)var15.i * var8;
         }
      }

      return var3;
   }

   private static int a(Color var0, float var1) {
      int var2 = Math.round((float)var0.getAlpha() * var1);
      var2 = Math.max(0, Math.min(255, var2));
      return var2 << 24 | var0.getRed() << 16 | var0.getGreen() << 8 | var0.getBlue();
   }

   private static boolean a(String var0, int var1) {
      if (var1 + 13 >= var0.length()) {
         return false;
      } else if (var0.charAt(var1) != 167) {
         return false;
      } else {
         char var2 = var0.charAt(var1 + 1);
         if (var2 != 'x' && var2 != 'X') {
            return false;
         } else {
            for (int var3 = 0; var3 < 6; var3++) {
               int var4 = var1 + 2 + var3 * 2;
               if (var0.charAt(var4) != 167) {
                  return false;
               }

               char var5 = var0.charAt(var4 + 1);
               if (Character.digit(var5, 16) == -1) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private static int b(String var0, int var1) {
      if (!a(var0, var1)) {
         return -1;
      } else {
         int var2 = 0;

         for (int var3 = 0; var3 < 6; var3++) {
            char var4 = var0.charAt(var1 + 3 + var3 * 2);
            int var5 = Character.digit(var4, 16);
            var2 = var2 << 4 | var5;
         }

         return var2;
      }
   }

   private static String b(String var0) {
      return "naven-font-" + var0;
   }
}


