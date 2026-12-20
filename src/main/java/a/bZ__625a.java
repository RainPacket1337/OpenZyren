package a;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.IntDoubleImmutablePair;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;

public class bZ__625a {
   private static final Logger a = LogUtils.getLogger();
   private static cx__6378 b;
   private static cx__6378 c;
   private static cx__6378 d;
   private static final c_ e = new c_();
   private static final bi__6269[] f = new bi__6269[6];
   private static final di__6469 g = new di__6469();
   private static final IntDoubleImmutablePair[] h = new IntDoubleImmutablePair[]{
      IntDoubleImmutablePair.of(1, 1.25),
      IntDoubleImmutablePair.of(1, 2.25),
      IntDoubleImmutablePair.of(2, 2.0),
      IntDoubleImmutablePair.of(2, 3.0),
      IntDoubleImmutablePair.of(2, 4.25),
      IntDoubleImmutablePair.of(3, 2.5),
      IntDoubleImmutablePair.of(3, 3.25),
      IntDoubleImmutablePair.of(3, 4.25),
      IntDoubleImmutablePair.of(3, 5.5),
      IntDoubleImmutablePair.of(4, 3.25),
      IntDoubleImmutablePair.of(4, 4.0),
      IntDoubleImmutablePair.of(4, 5.0),
      IntDoubleImmutablePair.of(4, 6.0),
      IntDoubleImmutablePair.of(4, 7.25),
      IntDoubleImmutablePair.of(4, 8.25),
      IntDoubleImmutablePair.of(5, 4.5),
      IntDoubleImmutablePair.of(5, 5.25),
      IntDoubleImmutablePair.of(5, 6.25),
      IntDoubleImmutablePair.of(5, 7.25),
      IntDoubleImmutablePair.of(5, 8.5)
   };
   private static int i = -1;
   private static int j = -1;
   private static boolean k = false;

   public static void a(PoseStack var0, float var1, int var2) {
      if (!k && var0 != null) {
         Minecraft var3 = Minecraft.getInstance();
         if (var3.level != null) {
            RenderTarget var4 = var3.getMainRenderTarget();
            int var5 = Math.max(1, var4.width);
            int var6 = Math.max(1, var4.height);
            int var7 = bQ__6251.i();
            int var8 = bQ__6251.j();
            if (var7 > 0 && var8 > 0 && a() && g.a(var5, var6)) {
               IntDoubleImmutablePair var9 = h[Math.max(0, Math.min(h.length - 1, var2))];
               int var10 = var9.leftInt();
               double var11 = var9.rightDouble();
               bS__6253 var13 = bQ__6251.h();
               boolean var14 = false;

               try {
                  bQ__6251.t();
                  bQ__6251.b(false);
                  bQ__6251.a(true, true, true, true);
                  if (i != var5 || j != var6) {
                     for (int var15 = 0; var15 < f.length; var15++) {
                        f[var15].a(Math.max(1, var5 >> var15), Math.max(1, var6 >> var15));
                     }

                     i = var5;
                     j = var6;
                  }

                  c9.a(var0);
                  var14 = true;
                  if (e.a((double)(1000.0F / Math.max(1.0F, var1)))) {
                     a(var0, f[0], var8, b, var11);

                     for (int var30 = 0; var30 < var10; var30++) {
                        a(var0, f[var30 + 1], f[var30].c, b, var11);
                     }

                     for (int var31 = var10; var31 >= 1; var31--) {
                        a(var0, f[var31 - 1], f[var31].c, c, var11);
                     }

                     e.a();
                  }

                  a(var7, var5, var6);
                  bQ__6251.n();
                  bQ__6251.a(false);
                  bQ__6251.o();
                  bQ__6251.g();
                  a(var0, var7, var5, var6, n__6e.BLUR, f[0], 1.0F);
                  a(var0, var7, var5, var6, n__6e.BLUR_TARGETHUD, f[0], 1.0F);
               } catch (Throwable var28) {
                  k = true;
                  a.error("HUD backdrop blur failed and has been disabled for this session", var28);
               } finally {
                  try {
                     bQ__6251.p();
                     bQ__6251.g();
                     if (var14) {
                        c9.c();
                     }
                  } catch (Throwable var27) {
                  }

                  try {
                     bQ__6251.a(var13);
                     bQ__6251.w();
                  } catch (Throwable var26) {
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
            b = new cx__6378("blur.vert", "blur_down.frag");
            c = new cx__6378("blur.vert", "blur_up.frag");
            d = new cx__6378("blur.vert", "blur_apply.frag");

            for (int var0 = 0; var0 < f.length; var0++) {
               f[var0] = new bi__6269();
            }

            c9.a();
            return true;
         } catch (Throwable var1) {
            b = null;
            k = true;
            a.error("Could not initialise the HUD backdrop blur shaders; effect disabled", var1);
            return false;
         }
      }
   }

   private static void a(int var0, int var1, int var2) {
      bQ__6251.l(var0);
      bQ__6251.a(0, 0, var1, var2);
   }

   private static void a(PoseStack var0, int var1, int var2, int var3, n__6e var4, bi__6269 var5, float var6) {
      g.a(var0, var4);
      int var7 = g.a();
      if (var7 > 0) {
         a(var1, var2, var3);
         bQ__6251.o();
         bQ__6251.g();
         bQ__6251.n();
         bQ__6251.a(false);
         d.a();
         d.a("uTexture", 0);
         d.a("uMaskTexture", 1);
         d.a("uAlpha", (double)var6);
         bQ__6251.c(var5.c, 0);
         bQ__6251.c(var7, 1);
         c9.b(var0);
         bQ__6251.w();
      }
   }

   private static void a(PoseStack var0, bi__6269 var1, int var2, cx__6378 var3, double var4) {
      var1.d();
      var1.e();
      var3.a();
      bQ__6251.s(var2);
      var3.a("uTexture", 0);
      var3.a("uHalfTexelSize", 0.5 / (double)var1.e, 0.5 / (double)var1.f);
      var3.a("uOffset", var4);
      if (var3 == c) {
         var3.a("uAlpha", 1.0);
      }

      c9.b(var0);
   }
}
