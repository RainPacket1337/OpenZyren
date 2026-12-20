package a;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;

public class cT__6354 {
   private static final Logger a = LogUtils.getLogger();
   private static final c_ b = new c_();
   private static bi__6269 c;
   private static bi__6269 d;
   private static final di__6469 e = new di__6469();
   private static cx__6378 f;
   private static int g = -1;
   private static int h = -1;
   private static boolean i = false;

   public static void a(PoseStack var0, float var1) {
      if (!i && var0 != null) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.level != null) {
            RenderTarget var3 = var2.getMainRenderTarget();
            int var4 = Math.max(1, var3.width);
            int var5 = Math.max(1, var3.height);
            int var6 = bQ__6251.i();
            if (var6 > 0 && a() && e.a(var4, var5)) {
               bS__6253 var7 = bQ__6251.h();
               boolean var8 = false;

               try {
                  bQ__6251.t();
                  bQ__6251.b(false);
                  bQ__6251.a(true, true, true, true);
                  if (g != var4 || h != var5) {
                     c.a(var4, var5);
                     d.a(var4, var5);
                     g = var4;
                     h = var5;
                  }

                  boolean var9 = false;
                  if (b.a((double)(1000.0F / Math.max(1.0F, var1)))) {
                     var9 = true;
                     b.a();
                  }

                  bQ__6251.o();
                  f.a();
                  f.a("u_Size", (double)var4, (double)var5);
                  c9.a(var0);
                  var8 = true;
                  if (var9) {
                     e.a(var0, n__6e.SHADOW);
                     int var10 = e.a();
                     if (var10 <= 0) {
                        var10 = 0;
                     }

                     c.d();
                     c.e();
                     bQ__6251.s(var10);
                     f.a("u_Direction", 1.0, 0.0);
                     c9.b(var0);
                     d.d();
                     d.e();
                     bQ__6251.s(c.c);
                     f.a("u_Direction", 0.0, 1.0);
                     c9.b(var0);
                     c.d();
                     c.e();
                     bQ__6251.s(d.c);
                     f.a("u_Direction", 1.0, 0.0);
                     c9.b(var0);
                  }

                  bQ__6251.l(var6);
                  bQ__6251.a(0, 0, var4, var5);
                  bQ__6251.n();
                  bQ__6251.a(false);
                  f.a();
                  f.a("u_Size", (double)var4, (double)var5);
                  bQ__6251.s(c.c);
                  f.a("u_Direction", 0.0, 1.0);
                  c9.b(var0);
               } catch (Throwable var23) {
                  i = true;
                  a.error("HUD shadow/glow pass failed and has been disabled for this session", var23);
               } finally {
                  try {
                     bQ__6251.p();
                     if (var8) {
                        c9.c();
                     }
                  } catch (Throwable var22) {
                  }

                  try {
                     bQ__6251.a(var7);
                     bQ__6251.w();
                  } catch (Throwable var21) {
                  }
               }
            }
         }
      }
   }

   private static boolean a() {
      if (f != null) {
         return true;
      } else {
         try {
            f = new cx__6378("shadow.vert", "shadow.frag");
            c = new bi__6269();
            d = new bi__6269();
            c9.a();
            return true;
         } catch (Throwable var1) {
            f = null;
            i = true;
            a.error("Could not initialise the shadow shaders; effect disabled", var1);
            return false;
         }
      }
   }
}
