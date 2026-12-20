package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ModuleList",
   c = "Displays enabled modules on your screen",
   d = ModuleCategory.RENDER
)
public class ModuleListModule extends Module {
   private static final int m = new Color(0, 0, 0, 40).getRGB();
   public ck__636b o = cI__6349.a(this, "List Mode").a("IconList", "Adjust", "Zyren").a(2).a().f();
   public cl__636c p = cI__6349.a(this, "Pretty Module Name").a(var0 -> Module.c = true).a(false).a().c();
   public cl__636c q = cI__6349.a(this, "Hide Render Modules").a(var0 -> Module.c = true).a(false).a().c();
   public ck__636b r = cI__6349.a(this, "Animation Scale").a("Move", "Zoom", "Direct").a(0).a().f();
   public cl__636c s = cI__6349.a(this, "Glow Shader").a(true).a().c();
   public ck__636b t = cI__6349.a(this, "Direction").a("Right", "Left").a(0).a().f();
   public cm__636d u = cI__6349.a(this, "X Offset").a(1.0F).d(1.0F).b(-10000.0F).c(10000.0F).a().d();
   public cm__636d v = cI__6349.a(this, "Y Offset").a(1.0F).d(1.0F).b(-10000.0F).c(10000.0F).a().d();
   public cm__636d w = cI__6349.a(this, "Font Size").a(0.4F).d(0.01F).b(0.1F).c(1.0F).a().d();
   public ck__636b x = cI__6349.a(this, "Color").a(s__73.b()).a(s__73.e).a(var0 -> s__73.e = ((ck__636b)var0).n()).a().f();
   public cm__636d y = cI__6349.a(this, "Color Speed").a(1.0F).d(0.1F).b(0.1F).c(10.0F).a(var0 -> s__73.f = ((cm__636d)var0).p()).a().d();
   public cm__636d z = cI__6349.a(this, "Color Offset").a(10.0F).d(0.1F).b(1.0F).c(20.0F).a(var0 -> s__73.g = ((cm__636d)var0).p()).a().d();
   private List<Module> A;
   private final List<float[]> B = new ArrayList<>();

   public String b(Module var1) {
      String var2 = this.p.l() ? var1.i() : var1.b();
      return this.o.b("Adjust") ? var2 : var2 + (var1.k() == null ? "" : " §f" + var1.k());
   }

   @b
   public void a(dD__6444 var1) {
      if (var1.b() == n__6e.BLUR) {
         PoseStack var2 = var1.a();

         for (float[] var4 : this.B) {
            dK__644b.b(var2, var4[0], var4[1], var4[2], var4[3], var4[4], 1073741824);
         }
      }
   }

   @b
   public void a(dz__647a var1) {
      GuiGraphics var2 = var1.b();
      if (var2 != null && b.player != null) {
         this.B.clear();
         bK__624b var3 = bl__626c.a;
         if (Module.c || this.A == null) {
            ArrayList<Module> var4 = new ArrayList<>(NavenClient.b().h().c());
            if (this.q.l()) {
               var4.removeIf(var0 -> var0.l() == ModuleCategory.RENDER);
            }

            var4.removeIf(var1x -> var1x == this);
            var4.sort((var2x, var3x) -> {
               float var4x = var3.a(this.b(var2x), (double)this.c());
               float var5 = var3.a(this.b(var3x), (double)this.c());
               return Float.compare(var5, var4x);
            });
            this.A = var4;
         }

         if (this.o.b("Adjust")) {
            this.b(var2);
         } else if (this.o.b("Zyren")) {
            this.c(var2);
         } else {
            this.d(var2);
         }
      }
   }

   private void b(GuiGraphics var1) {
      bK__624b var2 = bl__626c.f;
      float var3 = 0.65F;
      float var4 = (float)var2.a(true, (double)var3);
      float var5 = 1.0F;
      float var6 = 4.0F;
      float var7 = 4.0F;

      for (Module var9 : this.A) {
         float var10 = this.c(var9);
         if (!(var10 <= 0.0F)) {
            String var11 = this.b(var9);
            float var12 = var2.a(var11, (double)var3);
            float var13 = this.r.b("Zoom") ? var3 * var10 : var3;
            float var14 = (float)var2.a(true, (double)var13);
            float var15 = this.r.b("Move") ? -var12 * (1.0F - var10) : 0.0F;
            float var16 = var7 + (var4 - var14) / 2.0F;
            var2.a(var10);
            var2.a(var1, var11, (double)(var6 + var15), (double)var16, Color.WHITE, true, (double)var13);
            var7 += this.b(var4, var5, var10);
         }
      }

      var2.a(1.0F);
   }

   private void c(GuiGraphics var1) {
      bK__624b var2 = bl__626c.a;
      float var3 = this.w.p();
      float var4 = this.A.isEmpty() ? 0.0F : var2.a(this.b(this.A.get(0)), (double)var3);
      double var5 = var2.a(true, (double)var3);
      float var7 = this.t.b("Right") ? (float)b.getWindow().getGuiScaledWidth() - var4 - 6.0F + this.u.p() : 3.0F + this.u.p();
      float var8 = this.v.p();
      float var9 = 0.0F;

      for (Module var11 : this.A) {
         float var12 = this.c(var11);
         if (!(var12 <= 0.0F)) {
            String var13 = this.b(var11);
            float var14 = this.b(var12);
            float var15 = var2.a(var13, (double)var3);
            float var16 = var3 * var14;
            float var17 = var2.a(var13, (double)var16);
            float var18 = this.t.b("Left") ? 0.0F : var4 - var17;
            float var19 = this.b(var15, var12);
            float var20 = var18 + var19;
            float var21 = this.c((float)var5, var12);
            float var22 = var17 + 3.0F * var14;
            int var23 = s__73.b(var9);
            this.b(var1, var7 + var20, var8 + var9 + 2.0F, var22, var21, var23);
            dK__644b.b(var1, var7 + var20, var8 + var9 + 2.0F, var22, var21, 0.0F, m);
            this.B.add(new float[]{var7 + var20, var8 + var9 + 2.0F, var22, var21, 0.0F});
            var2.a(var12);
            var2.a(var1, var13, (double)(var7 + var20 + 1.5F * var14), (double)(var8 + var9 + 1.0F * var14), new Color(var23), true, (double)var16);
            var9 += this.b((float)var5, 0.0F, var12);
         }
      }

      var2.a(1.0F);
   }

   private void d(GuiGraphics var1) {
      bK__624b var2 = bl__626c.a;
      bK__624b var3 = bl__626c.d;
      float var4 = this.w.p();
      float var5 = this.A.isEmpty() ? 0.0F : var2.a(this.b(this.A.get(0)), (double)var4);
      double var6 = var2.a(true, (double)var4);
      float var8 = 4.0F;
      float var9 = this.t.b("Right") ? (float)b.getWindow().getGuiScaledWidth() - var5 - 6.0F + this.u.p() : 3.0F + this.u.p();
      float var10 = this.v.p();
      float var11 = 0.0F;

      for (Module var13 : this.A) {
         float var14 = this.c(var13);
         if (!(var14 <= 0.0F)) {
            String var15 = this.b(var13);
            float var16 = this.b(var14);
            float var17 = var2.a(var15, (double)var4);
            float var18 = var4 * var16;
            float var19 = var2.a(var15, (double)var18);
            float var20 = this.t.b("Left") ? 0.0F : var5 - var19;
            float var21 = this.b(var17, var14);
            float var22 = var20 + var21;
            float var23 = this.c((float)var6, var14);
            float var24 = var19 + 6.0F * var16;
            int var25 = s__73.b(var11);
            this.b(var1, var9 + var22, var10 + var11 + 2.0F, var24, var23, var25);
            dK__644b.b(var1, var9 + var22, var10 + var11 + 2.0F, var24, var23, 3.0F, m);
            this.B.add(new float[]{var9 + var22, var10 + var11 + 2.0F, var24, var23, 3.0F});
            float var26 = this.t.b("Right") ? var9 + var22 + var24 + 1.5F * var16 : var9 + var22 - var23 - 1.5F * var16;
            float var27 = var10 + var11 + 2.0F;
            this.b(var1, var26, var27, var23, var23, var25);
            dK__644b.b(var1, var26, var27, var23, var23, 3.0F, m);
            this.B.add(new float[]{var26, var27, var23, var23, 3.0F});
            String var28 = var13.l() != null ? var13.l().b() : "?";
            float var29 = var4 * 0.65F * var16;
            float var30 = var3.a(var28, (double)var29);
            float var31 = (float)var2.a(true, (double)var29);
            var3.a(var14);
            var3.a(
               var1, var28, (double)(var26 + (var23 - var30) / 2.0F - 0.2F), (double)(var27 + (var23 - var31) / 2.0F), new Color(var25), true, (double)var29
            );
            var2.a(var14);
            float var32 = var9 + var22 + (var24 - var19) / 2.0F;
            float var33 = var10 + var11 + 2.0F + (var23 - (float)var2.a(true, (double)var18)) / 2.0F;
            var2.a(var1, var15, (double)var32, (double)var33, new Color(var25), true, (double)var18);
            var11 += this.b((float)var6, var8, var14);
         }
      }

      var2.a(1.0F);
      var3.a(1.0F);
   }

   private void b(GuiGraphics var1, float var2, float var3, float var4, float var5, int var6) {
      if (this.s.l() && !this.o.b("Adjust") && !(var4 <= 0.0F) && !(var5 <= 0.0F)) {
         int var7 = var6 >> 16 & 0xFF;
         int var8 = var6 >> 8 & 0xFF;
         int var9 = var6 & 0xFF;
         float[][] var10 = new float[][]{{6.0F, 0.06F}, {4.0F, 0.1F}, {2.0F, 0.16F}};

         for (float[] var14 : var10) {
            float var15 = var14[0];
            int var16 = (int)(var14[1] * 255.0F);
            dK__644b.b(var1, var2 - var15, var3 - var15, var4 + 2.0F * var15, var5 + 2.0F * var15, 3.0F + var15, new Color(var7, var8, var9, var16).getRGB());
         }
      }
   }

   private float c() {
      return this.o.b("Adjust") ? 0.65F : this.w.p();
   }

   private float c(Module var1) {
      bJ__624a var2 = var1.h();
      boolean var3 = var1.m();
      var2.a = var3 ? 100.0F : 0.0F;
      if (this.r.b("Direct")) {
         var2.c = var2.a;
      } else {
         var2.a(true);
      }

      return var2.c / 100.0F;
   }

   private float b(float var1, float var2) {
      if (!this.r.b("Move")) {
         return 0.0F;
      } else {
         float var3 = var1 * (1.0F - var2);
         return this.t.b("Right") ? var3 : -var3;
      }
   }

   private float c(float var1, float var2) {
      return this.r.b("Zoom") ? var1 * var2 : var1;
   }

   private float b(float var1) {
      return this.r.b("Zoom") ? var1 : 1.0F;
   }

   private float b(float var1, float var2, float var3) {
      if (this.r.b("Direct")) {
         return var3 > 0.0F ? var1 + var2 : 0.0F;
      } else {
         return (var1 + var2) * var3;
      }
   }
}

