package a;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import tech.naven.c.a.b;

public class el extends Screen {
   private static final Minecraft b = Minecraft.getInstance();
   public static float c = 100.0F;
   public static float d = 100.0F;
   public static float e = 400.0F;
   public static float f = 250.0F;
   ModuleCategory g = null;
   Module h = null;
   int[] i = new int[]{-1, -1};
   boolean j = false;
   bJ__624a k = new bJ__624a(100.0F);
   bJ__624a l = new bJ__624a(140.0F);
   bJ__624a m = new bJ__624a(100.0F);
   bJ__624a n = new bJ__624a(0.0F);
   bJ__624a o = new bJ__624a(0.0F);
   bJ__624a p = new bJ__624a(0.0F);
   HashMap<ModuleCategory, bJ__624a> q = new ej(this);
   HashMap<ModuleCategory, bJ__624a> r = new eg(this);
   HashMap<ModuleCategory, List<Module>> s = new ef(this);
   HashMap<Module, bJ__624a> t = new ei(this);
   HashMap<Module, bJ__624a> u = new eh(this);
   HashMap<ci__6369, bJ__624a> v = new ee(this);
   String w = "";
   float x;
   float y;
   boolean z = false;
   boolean A = false;
   boolean B = false;
   boolean C = false;
   boolean D = false;
   ModuleCategory E = null;
   Module F = null;
   Module G = null;
   bJ__624a H = new bJ__624a(0.0F);
   bJ__624a I = new bJ__624a(0.0F);
   List<Module> J;
   List<ci__6369> K;
   cl__636c L;
   cm__636d M;
   cm__636d N;
   ck__636b O;
   int P;
   String Q;
   private boolean S = false;
   private long T;
   private float U = 0.0F;
   private bJ__624a V = new bJ__624a(0.0F);
   private c_ W = new c_();
   private float X = 0.0F;
   private bJ__624a Y = new bJ__624a(0.0F);
   private c_ Z = new c_();

   public el() {
      super(Component.nullToEmpty("Zyren"));
   }

   private static boolean b(ci__6369 var0, String var1) {
      if (var0 == null) {
         return false;
      } else {
         c__63 var2 = var0.b();
         return var2 instanceof Enum && var2.name().equals(var1);
      }
   }

   public void onClose() {
      NavenClient.b().j().d();
      NavenClient.b().c().b(this);
      super.onClose();
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      if (var7 == 0) {
         this.S = true;
      }

      if (this.G == null || var7 != 3 && var7 != 4) {
         if (var7 != 2 && this.G == null) {
            if (this.F != null) {
               if (var7 == 0) {
                  this.F.g();
               } else if (var7 == 1) {
                  this.h = this.F;
                  this.K = NavenClient.b().e().a(this.F);
                  this.p.c = 0.0F;
                  this.p.a = 0.0F;
               }
            }

            if (var7 == 0) {
               if (this.j && !this.C && !this.D) {
                  this.g = null;
                  this.h = null;
                  this.K = null;
               }

               if (this.B && this.E != null) {
                  this.g = this.E;
                  this.o.a = 0.0F;
                  this.o.c = 0.0F;
                  this.H.c = 5.0F;
                  this.H.a = 255.0F;
                  this.B = false;
               }

               boolean var8 = this.g != null
                  ? dK__644b.a((int)var3, (int)var5, c, d, c + e, d + 25.0F)
                  : dK__644b.a((int)var3, (int)var5, c, d, c + 100.0F, d + 40.0F);
               if ((this.g == null || !this.j) && var8) {
                  this.a(var3, var5);
                  this.D = true;
               }

               if (dK__644b.a((int)var3, (int)var5, c + e - 10.0F, d + f - 10.0F, c + e, d + f)) {
                  this.a(var3, var5);
                  this.C = true;
               }

               if (this.L != null) {
                  this.L.b(!this.L.l());
               }

               if (this.M != null) {
                  this.N = this.M;
               }

               if (this.O != null) {
                  this.O.b(this.P);
                  bJ__624a var10 = this.v.get(this.O);
                  var10.c = 0.0F;
                  var10.a = 255.0F;
               }
            }
         } else if (var7 == 2 && this.F != null) {
            this.G = this.F;
            this.T = System.currentTimeMillis();
         }

         return true;
      } else {
         this.G.b(-var7);
         this.G = null;
         return true;
      }
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      int var2 = var1.button();
      if (var2 == 0) {
         this.S = false;
      }

      if (this.C) {
         this.C = false;
         this.a(-1, -1);
      }

      if (this.D) {
         this.D = false;
         this.a(-1, -1);
      }

      if (this.N != null) {
         this.N = null;
      }

      return true;
   }

   public boolean keyPressed(KeyEvent var1) {
      if (this.G != null) {
         int var2 = var1.key();
         if (var2 == 256) {
            this.G.b(0);
            this.G = null;
            return true;
         }

         this.G.b(var2);
         this.G = null;
      }

      return super.keyPressed(var1);
   }

   protected void init() {
      NavenClient.b().c().a(this);
      this.v.forEach((var0, var1) -> {
         if (b(var0, "MODE")) {
            var1.c = 0.0F;
            var1.a = 255.0F;
         }
      });
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.G == null && dK__644b.b((int)var1, (int)var3, c + 5.0F, d + 20.0F, 100.0F, f - 5.0F)) {
         this.o.a = (float)((double)this.o.a + var7 * 15.0);
         this.W.a();
      }

      if (this.K != null && this.G == null && dK__644b.b((int)var1, (int)var3, c + 140.0F, d + 20.0F, e - 155.0F, f - 25.0F)) {
         this.p.a = (float)((double)this.p.a + var7 * 15.0);
         this.Z.a();
      }

      return true;
   }

   @b
   public void a(dz__647a var1) {
      if (b.screen == this) {
         dK__644b.b(var1.b(), c, d, this.k.c, this.l.c, 5.0F, 1073741824);
      }
   }

   @b
   public void a(dD__6444 var1) {
      if ((var1.b() == n__6e.BLUR || var1.b() == n__6e.SHADOW) && b.screen == this) {
         dK__644b.b(var1.a(), c, d, this.k.c, this.l.c, 5.0F, 1073741824);
      }
   }

   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      this.F = null;
      this.B = false;
      this.A = false;
      this.z = false;
      bK__624b var6 = bl__626c.a;
      if (this.g == null) {
         this.k.a = 100.0F;
         this.l.a = 140.0F;
      } else {
         this.k.a = e;
         this.l.a = f;
      }

      this.k.a(true);
      this.l.a(true);
      dK__644b.b(var1, c, d, this.k.c, this.l.c, 5.0F, m__6d.a(0, 0, 0, 40));

      for (ModuleCategory var10 : ModuleCategory.values()) {
         bJ__624a var12 = this.q.get(var10);
         bJ__624a var13 = this.r.get(var10);
         var13.a = this.g == null ? 255.0F : 0.0F;
         var12.a(true);
         var13.a(true);
         float var14 = (float)(var10.ordinal() * 25) * (var13.c / 255.0F);
         if (var13.a >= 4.0F) {
            var6.a(var13.c / 255.0F);
            bl__626c.d.a(var1, var10.b(), (double)(c + 8.0F + var12.c), (double)(d + 41.0F + var14), Color.WHITE, true, 0.4);
            var6.a(var1, var10.a(), (double)(c + 25.0F + var12.c), (double)(d + 40.0F + var14), Color.WHITE, true, 0.4);
            var6.a(1.0F);
         }

         boolean var11;
         float var15 = var12.a = (var11 = dK__644b.a(var2, var3, c, d + 40.0F + var14, c + 100.0F, d + 40.0F + var14 + 20.0F)) ? 5.0F : 0.0F;
         if (var13.c >= 250.0F && var11) {
            this.E = var10;
            this.B = true;
         }
      }

      this.m.a(true);
      this.n.a(true);
      if (this.m.c > 5.0F) {
         var6.a(this.m.c / 255.0F);
         var6.a(var1, this.w, (double)(c + 6.0F + this.n.c), (double)(d + 3.0F), Color.WHITE, true, 0.4);
      }

      var6.a((255.0F - this.m.c) / 255.0F);
      var6.a(var1, "Zyren", (double)(c + 50.0F - var6.a("Zyren", 0.75) / 2.0F), (double)(d + 5.0F), Color.WHITE, true, 0.75);
      var6.a(1.0F);
      this.a(var1, c, d);
      if (this.g != null) {
         this.m.a = 255.0F;
         this.w = "< " + this.g.a() + (this.h != null ? " / " + this.h.b() + " - " + this.h.j() : "");
         this.j = dK__644b.a(var2, var3, c + 8.0F, d + 5.0F, c + 5.0F + var6.a(this.w, 0.4), (float)((double)(d + 5.0F) + var6.a(true, 0.4F)));
         float var31 = this.n.a = this.j && !this.C && !this.D ? -2.0F : 0.0F;
         if (this.o.a < -this.x) {
            this.o.a = -this.x;
         }

         if (this.o.a > 0.0F) {
            this.o.a = 0.0F;
         }

         this.o.a(true);
      } else {
         this.m.a = 4.0F;
      }

      cu__6375.a(false);
      dK__644b.b(var1, c, d, this.k.c, this.l.c, 5.0F, Integer.MIN_VALUE);
      cu__6375.b(true);
      float var32 = c;
      float var33 = d + 20.0F;
      float var34 = this.k.c;
      float var35 = Math.max(0.0F, this.l.c - 20.0F);
      var1.enableScissor(
         (int)Math.floor((double)var32), (int)Math.floor((double)var33), (int)Math.ceil((double)(var32 + var34)), (int)Math.ceil((double)(var33 + var35))
      );
      List var36 = this.s.get(this.g);
      if (var36 != null) {
         this.J = var36;
         this.H.a = 255.0F;
      } else {
         this.H.a = 5.0F;
      }

      this.H.a(true);
      if (var36 == null && this.H.c < 8.0F) {
         this.J = null;
      }

      if (this.J != null) {
         float var37 = 0.0F;
         this.U = f - 25.0F;

         for (Module var48 : this.J) {
            boolean var52 = dK__644b.b(var2, var3, c + 5.0F, d + 20.0F, 120.0F, f - 25.0F)
               && dK__644b.b(var2, var3, c + 5.0F, d + 20.0F + var37 + this.o.c, 120.0F, 25.0F)
               && this.H.c > 250.0F
               && this.G == null;
            bJ__624a var16 = this.u.get(var48);
            var16.a = var48.m() ? this.H.c : 6.0F;
            var16.a(true);
            int var17 = (int)this.H.c;
            int var18 = m__6d.a(54, 98, 236, (int)var16.c);
            int var19 = m__6d.a(36, 36, 36, var17);
            dK__644b.b(var1, c + 5.0F, d + 20.0F + var37 + this.o.c, 120.0F, 25.0F, 5.0F, var19);
            dK__644b.b(var1, c + 5.0F, d + 20.0F + var37 + this.o.c, 120.0F, 25.0F, 5.0F, var18);
            Object var5 = this.t.get(var48);
            if (var52) {
               ((bJ__624a)var5).a = 150.0F;
               this.F = var48;
            } else {
               ((bJ__624a)var5).a = 5.0F;
            }

            ((bJ__624a)var5).a(true);
            int var20 = m__6d.a(255, 255, 255, (int)((bJ__624a)var5).c / 3);
            dK__644b.b(var1, c + 5.0F, d + 20.0F + var37 + this.o.c, 120.0F, 25.0F, 5.0F, var20);
            var6.a((float)var17 / 255.0F);
            var6.a(var1, var48.b(), (double)(c + 13.0F), (double)(d + 25.0F + var37 + this.o.c), Color.WHITE, true, 0.4);
            var6.a(1.0F);
            var37 += 30.0F;
         }

         this.x = var37 + 20.0F - f;
         this.U -= var37 - 5.0F;
         float var43 = this.x + f;
         if (var43 > f - 25.0F) {
            this.V.a(true);
            this.V.a = this.W.a(1000.0) ? 0.0F : 255.0F;
            float var49 = f - 25.0F;
            float var53 = (float)cc__6363.a((double)(-this.o.c / -this.U), 0.0, 1.0);
            float var57 = var49 / var43 * var49;
            float var62 = Math.max(var57, 20.0F);
            float var69 = var53 * (var49 - var62);
            dK__644b.b(var1, c + 127.0F, d + 20.0F + var69, 3.0F, var62, 1.5F, dK__644b.a(3630060, this.V.c / 255.0F));
         }
      }

      if (this.K != null) {
         boolean var44 = dK__644b.b(var2, var3, c + 140.0F, d + 20.0F, e - 155.0F, f - 25.0F);
         float var50 = this.p.c;
         if (this.p.a < -this.y) {
            this.p.a = -this.y;
         }

         if (this.p.a > 0.0F) {
            this.p.a = 0.0F;
         }

         this.p.a(true);
         float var54 = 0.0F;
         float var58 = 0.0F;
         this.X = f - 25.0F;
         this.L = null;

         for (ci__6369 var70 : this.K) {
            if (var70.g() && b(var70, "BOOLEAN")) {
               cl__636c var75 = var70.c();
               Object var29 = this.v.get(var75);
               ((bJ__624a)var29).a = var75.l() ? 255.0F : 0.0F;
               ((bJ__624a)var29).a(true);
               float var80 = 0.4F;
               bK__624b var21 = bl__626c.a;
               byte var38 = 0;
               if (cQ__6351.a(var70.i())) {
                  var21 = bl__626c.c;
                  var80 = 0.325F;
                  var38 = 2;
               }

               float var22 = var21.a(var70.i(), (double)var80) + 23.0F;
               if (var54 + var22 + 20.0F > e - 155.0F) {
                  var54 = 0.0F;
                  var58 += 20.0F;
               }

               if (var44 && dK__644b.b(var2, var3, c + 130.0F + var54, d + var58 + var50 + 20.0F, var22, 13.0F)) {
                  this.L = var75;
               }

               int var23 = dS__6453.b(var70.i(), (int)((bJ__624a)var29).c);
               dK__644b.b(var1, c + 140.0F + var54, d + var58 + var50 + 20.0F, 12.0F, 12.0F, 2.0F, m__6d.a(0, 0, 0, 150));
               dK__644b.b(var1, c + 142.0F + var54, d + var58 + var50 + 22.0F, 8.0F, 8.0F, 2.0F, var23);
               var21.a(var1, var70.i(), (double)(c + 155.0F + var54), (double)(d + var58 + var50 + 19.0F + (float)var38), Color.WHITE, true, (double)var80);
               var54 += var22;
            }
         }

         var58 += 10.0F;
         this.M = null;

         for (ci__6369 var71 : this.K) {
            if (var71.g() && b(var71, "FLOAT")) {
               cm__636d var76 = var71.d();
               bJ__624a var81 = this.v.get(var76);
               if (var44 && dK__644b.b(var2, var3, c + 140.0F, d + var58 + var50 + 39.5F, e - 155.0F, 10.0F)) {
                  this.M = var76;
               }

               var6.a(var1, var71.i(), (double)(c + 140.0F), (double)(d + var58 + var50 + 25.0F), Color.WHITE, true, 0.4);
               String var30 = (float)Math.round(var76.p() * 100.0F) / 100.0F + " / " + var76.m();
               var6.a(var1, var30, (double)(c + e - var6.a(var30, 0.4) - 15.0F), (double)(d + var58 + var50 + 25.0F), Color.WHITE, true, 0.4);
               float var85 = (var76.p() - var76.l()) / (var76.m() - var76.l());
               int var89 = dS__6453.d(var71.i(), 255);
               dK__644b.b(var1, c + 140.0F, d + var58 + var50 + 42.0F, e - 155.0F, 5.0F, 3.0F, m__6d.a(0, 0, 0, 150));
               var81.a = (e - 155.0F) * var85;
               var81.a(true);
               dK__644b.b(var1, c + 140.0F, d + var58 + var50 + 42.0F, var81.c, 5.0F, 3.0F, var89);
               dK__644b.b(var1, c + 135.0F + var81.c, d + var58 + var50 + 39.5F, 10.0F, 10.0F, 5.0F, m__6d.a(255, 255, 255, 255));
               var58 += 25.0F;
            }
         }

         this.O = null;

         for (ci__6369 var72 : this.K) {
            if (var72.g() && b(var72, "MODE")) {
               ck__636b var77 = var72.f();
               bJ__624a var82 = this.v.get(var77);
               var82.a(true);
               var6.a(var1, var72.i(), (double)(c + 140.0F), (double)(d + var58 + var50 + 25.0F), Color.WHITE, true, 0.4);
               var54 = 0.0F;
               var58 += 15.0F;

               for (int var86 = 0; var86 < var77.l().length; var86++) {
                  String var90 = var77.l()[var86];
                  float var93 = var6.a(var90, 0.4) + 20.0F;
                  if (var54 + var93 + 20.0F > e - 155.0F) {
                     var54 = 0.0F;
                     var58 += 20.0F;
                  }

                  if (var44 && dK__644b.b(var2, var3, c + 140.0F + var54, d + var58 + var50 + 25.0F, var93, 13.0F)) {
                     this.O = var77;
                     this.P = var86;
                  }

                  int var39 = m__6d.a(54, 98, 236, var77.b(var90) ? (int)var82.c : 10);
                  dK__644b.b(var1, c + 140.0F + var54, d + var58 + var50 + 27.0F, 10.0F, 10.0F, 5.0F, m__6d.a(0, 0, 0, 150));
                  dK__644b.b(var1, c + 141.0F + var54, d + var58 + var50 + 28.0F, 8.0F, 8.0F, 5.0F, var39);
                  var6.a(var1, var90, (double)(c + 152.0F + var54), (double)(d + var58 + var50 + 25.0F), Color.WHITE, true, 0.4);
                  var54 += var93;
               }

               var58 += 20.0F;
            }
         }

         this.y = var58 - f + 25.0F;
         this.X -= var58;
         float var66 = this.y + f;
         if (var66 > f - 25.0F) {
            this.Y.a(true);
            this.Y.a = this.Z.a(1000.0) ? 0.0F : 255.0F;
            float var73 = f - 25.0F;
            float var78 = (float)cc__6363.a((double)(-this.p.c / -this.X), 0.0, 1.0);
            float var83 = var73 / var66 * var73;
            float var87 = Math.max(var83, 20.0F);
            float var91 = var78 * (var73 - var87);
            dK__644b.b(var1, c + e - 8.0F, d + 20.0F + var91, 3.0F, var87, 1.5F, dK__644b.a(3630060, this.Y.c / 255.0F));
         }
      }

      if (this.N != null) {
         float var40 = ((float)var2 - c - 140.0F) / (e - 160.0F);
         float var45 = this.N.l() + (this.N.m() - this.N.l()) * var40;
         if (var45 < this.N.l()) {
            var45 = this.N.l();
         }

         if (var45 > this.N.m()) {
            var45 = this.N.m();
         }

         var45 = (float)Math.round(var45 / this.N.n()) * this.N.n();
         this.N.b(var45);
      }

      if (this.D && this.S) {
         c = c + (float)(var2 - this.i[0]);
         d = d + (float)(var3 - this.i[1]);
         this.a(var2, var3);
      }

      if (this.J != null && !this.j && this.C && this.S) {
         e = e + (float)(var2 - this.i[0]);
         f = f + (float)(var3 - this.i[1]);
         if (e < 500.0F) {
            e = 500.0F;
         }

         if (f < 300.0F) {
            f = 300.0F;
         }

         this.a(var2, var3);
      }

      var1.disableScissor();
      if (this.G != null) {
         this.I.a = 250.0F;
         this.Q = this.G.b();
      } else {
         this.I.a = 5.0F;
      }

      this.I.a(true);
      if (this.I.c > 6.0F) {
         float var41 = this.I.c / 255.0F;
         dK__644b.b(var1, 0.0F, 0.0F, (float)this.width, (float)this.height, 0.0F, m__6d.a(124, 124, 124, (int)(13.0F * var41)));
         float var47 = 400.0F;
         float var51 = 180.0F;
         float var56 = ((float)this.width - var47) / 2.0F;
         float var61 = ((float)this.height - var51) / 2.0F;

         for (int var67 = 3; var67 >= 1; var67--) {
            dK__644b.b(
               var1,
               var56 - (float)(var67 * 4),
               var61 - (float)(var67 * 4),
               var47 + (float)(var67 * 8),
               var51 + (float)(var67 * 8),
               12.0F + (float)(var67 * 2),
               m__6d.a(0, 0, 0, (int)(12.0F * var41))
            );
         }

         dK__644b.b(var1, var56, var61, var47, var51, 12.0F, m__6d.a(10, 10, 14, (int)(220.0F * var41)));
         String var68 = "KEYBIND";
         float var74 = 0.75F;
         float var79 = bl__626c.f.a(var68, (double)var74);
         this.b(var1, bl__626c.f, var68, var56 + (var47 - var79) / 2.0F, var61 + 45.0F, 16777215, var74, (int)(150.0F * var41), 3);
         String var84 = "Module: " + this.Q;
         float var88 = 0.5625F;
         float var92 = bl__626c.e.a(var84, (double)var88);
         bl__626c.e
            .a(
               var1,
               var84,
               (double)(var56 + (var47 - var92) / 2.0F),
               (double)(var61 + 75.0F),
               new Color(255, 255, 255, (int)(255.0F * var41)),
               false,
               (double)var88
            );
         String var94 = "Press any key to bind";
         float var24 = 0.5F;
         float var25 = bl__626c.e.a(var94, (double)var24);
         bl__626c.e
            .a(
               var1,
               var94,
               (double)(var56 + (var47 - var25) / 2.0F),
               (double)(var61 + 105.0F),
               new Color(204, 204, 204, (int)(255.0F * var41)),
               false,
               (double)var24
            );
         this.b(var1, var56, var61, var47, var41);
         String var26 = "Press ESC to cancel";
         float var27 = 0.4375F;
         float var28 = bl__626c.e.a(var26, (double)var27);
         bl__626c.e
            .a(
               var1,
               var26,
               (double)(var56 + (var47 - var28) / 2.0F),
               (double)(var61 + 155.0F),
               new Color(204, 204, 204, (int)(255.0F * var41)),
               false,
               (double)var27
            );
      }

      if (this.g != null) {
         bl__626c.d.a(0.5F);
         bl__626c.d.a(var1, bY__6259.a, (double)(c + this.k.c - 10.0F), (double)(d + this.l.c - 10.0F), Color.WHITE, false, 0.3);
         bl__626c.d.a(1.0F);
      }

      cu__6375.a();
   }

   public void a(double var1, double var3) {
      this.a((int)var1, (int)var3);
   }

   public void a(int var1, int var2) {
      this.i[0] = var1;
      this.i[1] = var2;
   }

   private void b(GuiGraphics var1, bK__624b var2, String var3, float var4, float var5, int var6, float var7, int var8, int var9) {
      int var10 = var6 >> 16 & 0xFF;
      int var11 = var6 >> 8 & 0xFF;
      int var12 = var6 & 0xFF;
      int var13 = Math.min(255, Math.max(0, var8) / 3);
      Color var14 = new Color(var10, var11, var12, var13);

      for (int var15 = -var9; var15 <= var9; var15 += var9) {
         for (int var16 = -var9; var16 <= var9; var16 += var9) {
            if (var15 != 0 || var16 != 0) {
               var2.a(var1, var3, (double)(var4 + (float)var15), (double)(var5 + (float)var16), var14, false, (double)var7);
            }
         }
      }

      var2.a(var1, var3, (double)var4, (double)var5, new Color(255, 255, 255, Math.max(0, var8)), true, (double)var7);
   }

   private void b(GuiGraphics var1, float var2, float var3, float var4, float var5) {
      bK__624b var6 = bl__626c.f;
      float var7 = 0.625F;
      String var8 = "•";
      float var9 = var6.a(var8, (double)var7);
      float var10 = 10.0F;
      float var11 = var9 * 3.0F + var10 * 2.0F;
      float var12 = var2 + (var4 - var11) / 2.0F;
      long var13 = (System.currentTimeMillis() - this.T) % 1400L;

      for (int var15 = 0; var15 < 3; var15++) {
         float var16 = var12 + (float)var15 * (var9 + var10);
         float var17 = 0.0F;
         long var18 = (long)var15 * 150L;
         long var20 = var18 + 300L;
         if (var13 >= var18 && var13 <= var20) {
            float var22 = (float)(var13 - var18) / 300.0F;
            var17 = (float)(Math.sin((double)(var22 * (float) Math.PI)) * 6.0);
         }

         var6.a(var1, var8, (double)var16, (double)(var3 + 125.0F - var17), new Color(255, 255, 255, (int)(255.0F * var5)), false, (double)var7);
      }
   }

   private void b(GuiGraphics var1, Module var2, float var3, float var4, float var5, boolean var6) {
      int var7 = var2.o();
      if (var7 != 0) {
         String var8 = cF__6346.a(var7);
         if (var8 != null && !var8.equalsIgnoreCase("None")) {
            boolean var9 = var2.m();
            bK__624b var10 = var9 ? bl__626c.f : bl__626c.e;
            float var11 = 0.5F;
            float var12 = var10.a(var8, (double)var11);
            float var13 = var3 + var5 - var12 - 10.0F;
            float var14 = var4 + 4.5F;
            int var15 = var9 ? 16777215 : (var6 ? 13421772 : 11184810);
            int var16 = var9 ? 150 : (var6 ? 100 : 0);
            if (var16 > 0) {
               int var17 = var15 >> 16 & 0xFF;
               int var18 = var15 >> 8 & 0xFF;
               int var19 = var15 & 0xFF;
               int var20 = Math.min(255, var16 / 3);
               Color var21 = new Color(var17, var18, var19, var20);

               for (byte var22 = -2; var22 <= 2; var22 += 2) {
                  for (byte var23 = -2; var23 <= 2; var23 += 2) {
                     if (var22 != 0 || var23 != 0) {
                        var10.a(var1, var8, (double)(var13 + (float)var22), (double)(var14 + (float)var23), var21, false, (double)var11);
                     }
                  }
               }
            }

            var10.a(var1, var8, (double)var13, (double)var14, new Color(var15), true, (double)var11);
         }
      }
   }

   private void a(GuiGraphics var1, float var2, float var3) {
      String var4 = "B站关注657568864";
      bK__624b var5 = bl__626c.c != null ? bl__626c.c : bl__626c.a;
      float var6 = 0.28F;
      float var7 = var2 + 50.0F - var5.a(var4, (double)var6) / 2.0F;
      float var8 = var3 + 29.0F;
      float var9 = (float)(System.currentTimeMillis() % 4000L) / 4000.0F;
      var5.a(1.0F);

      for (int var10 = 0; var10 < var4.length(); var10++) {
         String var11 = String.valueOf(var4.charAt(var10));
         int var12 = Color.HSBtoRGB((var9 + (float)var10 * 0.04F) % 1.0F, 0.75F, 1.0F);
         var5.a(var1, var11, (double)var7, (double)var8, new Color(var12), true, (double)var6);
         var7 += var5.a(var11, (double)var6);
      }
   }
}
