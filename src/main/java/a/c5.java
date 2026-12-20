package a;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import net.minecraft.client.Minecraft;

public class c5 {
   private static final EnumMap<n__6e, c6> a = new EnumMap<>(n__6e.class);
   private static cx__6378 b;
   private static cx__6378 c;
   private static boolean d = false;

   public static void a(PoseStack var0, float var1, float var2, float var3, float var4, n__6e var5) {
      if (!d && var0 != null) {
         Minecraft var6 = Minecraft.getInstance();
         if (var6.level != null) {
            RenderTarget var7 = var6.getMainRenderTarget();
            int var8 = bQ__6251.i();
            if (var8 > 0 && a()) {
               int var9 = Math.max(1, var7.width);
               int var10 = Math.max(1, var7.height);
               bS__6253 var11 = bQ__6251.h();
               boolean var12 = false;

               try {
                  try {
                     bQ__6251.t();
                     bQ__6251.b(false);
                     bQ__6251.a(true, true, true, true);
                     c6 var13 = a.computeIfAbsent(var5, c5::a);
                     double var14 = a(var2);
                     boolean var16 = var13.a((int)Math.round((double)var9 * var14), (int)Math.round((double)var10 * var14));
                     boolean var17 = var16;
                     if (!var16 && var13.a.a((double)(1000.0F / Math.max(1.0F, var1)))) {
                        var17 = true;
                     }

                     if (var17) {
                        var13.a.a();
                     }

                     c9.a(var0);
                     var12 = true;
                     if (var17) {
                        var13.d.a(var0, var5);
                        int var18 = var13.d.a();
                        if (var18 <= 0) {
                           return;
                        }

                        bQ__6251.o();
                        b.a();
                        b.a("uTexture", 0);
                        b.a("uDirection", 1.0, 0.0);
                        b.a("uRadius", Math.max(1.0, (double)var2 * var14));
                        b.a("uSigma", 0.0);
                        var13.b.d();
                        var13.b.e();
                        bQ__6251.s(var18);
                        c9.b(var0);
                        b.a("uDirection", 0.0, 1.0);
                        var13.c.d();
                        var13.c.e();
                        bQ__6251.s(var13.b.c);
                        c9.b(var0);
                     }

                     bQ__6251.l(var8);
                     bQ__6251.a(0, 0, var9, var10);
                     bQ__6251.n();
                     bQ__6251.a(false);
                     bQ__6251.o();
                     GlStateManager._blendFuncSeparate(770, 1, 770, 1);
                     float var36 = (float)((double)(System.currentTimeMillis() % 6000L) / 6000.0);
                     c.a();
                     c.a("uTexture", 0);
                     c.a("uMaskTexture", 1);
                     c.a("uColor", 1.0F, 1.0F, 1.0F);
                     c.a("uRainbow", 1);
                     c.a("uHueOffset", (double)var36);
                     c.a("uRainbowSaturation", 1.0);
                     c.a("uRainbowBands", 12.0);
                     c.a("uRainbowSteps", 4.0);
                     c.a("uIntensity", (double)var3);
                     c.a("uDepth", (double)var4);
                     bQ__6251.c(var13.c.c, 0);
                     bQ__6251.c(var13.d.a(), 1);
                     c9.b(var0);
                     bQ__6251.w();
                  } catch (Throwable var34) {
                     d = true;
                  }
               } finally {
                  try {
                     bQ__6251.p();
                     bQ__6251.g();
                     if (var12) {
                        c9.c();
                     }
                  } catch (Throwable var33) {
                  }

                  try {
                     bQ__6251.a(var11);
                     bQ__6251.w();
                  } catch (Throwable var32) {
                  }
               }
            }
         }
      }
   }

   private static boolean a() {
      if (b != null) {
         return true;
      } else {
         try {
            b = new cx__6378("blur.vert", "glow_blur.frag");
            c = new cx__6378("blur.vert", "glow_apply.frag");
            c9.a();
            return true;
         } catch (Throwable var1) {
            b = null;
            d = true;
            return false;
         }
      }
   }

   private static double a(float var0) {
      float var1 = Math.max(1.0F, var0);
      double var2 = 24.0;
      double var4 = var2 / (double)var1;
      return var4 > 1.0 ? 1.0 : Math.max(var4, 0.25);
   }

   private static c6 a(n__6e var0) {
      return new c6();
   }
}
