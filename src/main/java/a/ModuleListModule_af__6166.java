package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Vector4f;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "ModuleList",
   c = "Displays enabled modules on your screen",
   d = ModuleCategory.RENDER
)
public class ModuleListModule_af__6166 extends Module {
   private static final int m = new Color(0, 0, 0, 40).getRGB();
   private static final String n = "\ue903";
   private static final String o = "\ue902";
   private static final String p = "\ue901";
   private static final String q = "\ue900";
   ck__636b r = cI__6349.a(this, "List Mode").a("IconList", "Adjust", "Zyren").a(2).a().f();
   cl__636c s = cI__6349.a(this, "Pretty Module Name").a(false).a().c();
   cl__636c t = cI__6349.a(this, "Hide Render Modules").a(false).a().c();
   ck__636b u = cI__6349.a(this, "Animation Scale").a("Move", "Zoom", "Direct").a(0).a().f();
   cl__636c v = cI__6349.a(this, "Glow Shader").a(true).a().c();
   ck__636b w = cI__6349.a(this, "Direction").a("Right", "Left").a(0).a().f();
   cm__636d x = cI__6349.a(this, "X Offset").a(1.0F).d(1.0F).b(-10000.0F).c(10000.0F).a().d();
   cm__636d y = cI__6349.a(this, "Y Offset").a(1.0F).d(1.0F).b(-10000.0F).c(10000.0F).a().d();
   cm__636d z = cI__6349.a(this, "Font Size").a(0.4F).d(0.01F).b(0.1F).c(1.0F).a().d();
   private List<Module> A;
   private final List<Vector4f> B = new ArrayList<>();
   private final List<Vector4f> C = new ArrayList<>();

   @b
   public void a(dD__6444 var1) {
      if (var1.b() == n__6e.BLUR) {
         for (Vector4f var3 : this.B) {
            float var4 = this.r.b("Zyren") ? 0.0F : 3.0F;
            dK__644b.b(var1.a(), var3.x(), var3.y(), var3.z(), var3.w(), var4, -1);
         }
      }
   }

   @b
   public void a(dz__647a var1) {
      if (NavenClient.b() != null && NavenClient.b().h() != null) {
         GuiGraphics var2 = var1.b();
         if (var2 != null) {
            this.B.clear();
            this.C.clear();
            ArrayList<Module> var3 = new ArrayList<>(NavenClient.b().h().c());
            if (this.t.l()) {
               var3.removeIf(var0 -> var0.l() == ModuleCategory.RENDER);
            }

            float var4 = this.z.p();
            this.A = var3;
            this.A.sort((var2x, var3x) -> Float.compare(bl__626c.a.a(this.d(var3x), (double)var4), bl__626c.a.a(this.d(var2x), (double)var4)));
            if (this.r.b("Adjust")) {
               this.b(var2);
            } else if (this.r.b("Zyren")) {
               this.b(var2, false);
            } else {
               this.b(var2, true);
            }

            bl__626c.a.a(1.0F);
            bl__626c.d.a(1.0F);
         }
      }
   }

   private void b(GuiGraphics var1) {
      bK__624b var2 = bl__626c.c;
      float var3 = 0.65F;
      float var4 = (float)var2.a(true, (double)var3);
      float var5 = 1.0F;
      float var6 = 4.0F;
      float var7 = 4.0F;

      for (Module var9 : this.A) {
         float var10 = this.b(var9);
         if (!(var10 <= 0.0F)) {
            String var11 = this.d(var9);
            float var12 = this.u.b("Zoom") ? var3 * var10 : var3;
            float var13 = (float)var2.a(true, (double)var12);
            float var14 = this.u.b("Move") ? -var2.a(var11, (double)var3) * (1.0F - var10) : 0.0F;
            float var15 = var7 + (var4 - var13) / 2.0F;
            var2.a(var10);
            var2.a(var1, var11, (double)(var6 + var14), (double)var15, Color.WHITE, true, (double)var12);
            var7 += this.b(var4, var5, var10);
         }
      }

      var2.a(1.0F);
   }

   private void b(GuiGraphics var1, boolean var2) {
      if (this.A != null && !this.A.isEmpty()) {
         float var3 = this.z.p();
         float var4 = bl__626c.a.a(this.d(this.A.get(0)), (double)var3);
         float var5 = 0.0F;
         double var6 = bl__626c.a.a(true, (double)var3);
         float var8 = var2 ? 4.0F : 0.0F;
         boolean var9 = this.w.b("Right");
         float var10 = var9 ? (float)b.getWindow().getGuiScaledWidth() - var4 - 6.0F : 3.0F;
         float var11 = 0.0F;
         float var12 = var10 + this.x.p();
         float var13 = var11 + this.y.p();

         for (Module var15 : this.A) {
            float var16 = this.b(var15);
            if (!(var16 <= 0.0F)) {
               String var17 = this.d(var15);
               float var18 = this.u.b("Zoom") ? var16 : 1.0F;
               float var19 = bl__626c.a.a(var17, (double)var3);
               float var20 = var3 * var18;
               float var21 = bl__626c.a.a(var17, (double)var20);
               float var22 = var9 ? var4 - var21 : 0.0F;
               float var23 = this.u.b("Move") ? (var9 ? var19 * (1.0F - var16) : -var19 * (1.0F - var16)) : 0.0F;
               float var24 = this.u.b("Zoom") ? (float)var6 * var16 : (float)var6;
               float var25 = var2 ? 6.0F : 3.0F;
               float var26 = var21 + var25 * var18;
               float var27 = var12 + var22 + var23;
               float var28 = var13 + var5 + 2.0F;
               int var29 = s__73.b(var5);
               int var30 = var29 & 16777215 | (int)(255.0F * var16) << 24;
               if (this.v.l()) {
                  int var31 = this.b(var29, 72 + (int)(45.0F * var16));
                  dK__644b.b(var1, var27 - 1.5F, var28 - 1.5F, var26 + 3.0F, var24 + 3.0F, var2 ? 4.5F : 1.5F, var31);
               }

               if (var2) {
                  dK__644b.b(var1, var27, var28, var26, var24, 3.0F, m);
               } else {
                  dK__644b.b(var1, var27, var28, var26, var24, 0.0F, m);
               }

               this.B.add(new Vector4f(var27, var28, var26, var24));
               this.C.add(new Vector4f(var27, var28, var26, var24));
               if (var2) {
                  float var32 = var9 ? var27 + var26 + 1.5F * var18 : var27 - var24 - 1.5F * var18;
                  dK__644b.b(var1, var32, var28, var24, var24, 3.0F, m);
                  this.B.add(new Vector4f(var32, var28, var24, var24));
                  String var33 = this.b(var15.l());
                  float var34 = var3 * 0.65F * var18;
                  float var35 = bl__626c.d.a(var33, (double)var34);
                  float var36 = (float)bl__626c.d.a(true, (double)var34);
                  float var37 = var32 + (var24 - var35) / 2.0F - 0.2F;
                  float var38 = var28 + (var24 - var36) / 2.0F;
                  bl__626c.d.a(var16);
                  bl__626c.d.a(var1, var33, (double)var37, (double)var38, new Color(var30, true), true, (double)var34);
               }

               bl__626c.a.a(var16);
               float var39 = var2 ? var27 + (var26 - var21) / 2.0F : var27 + 1.5F * var18;
               float var40 = var28 + (var24 - (float)bl__626c.a.a(true, (double)var20)) / 2.0F;
               bl__626c.a.a(var1, var17, (double)var39, (double)var40, new Color(var30, true), true, (double)var20);
               var5 += this.b((float)var6, var8, var16);
            }
         }
      }
   }

   private float b(Module var1) {
      bJ__624a var2 = var1.h();
      var2.a = var1.m() ? 1.0F : 0.0F;
      if (this.u.b("Direct")) {
         var2.c = var2.a;
      } else {
         var2.a(true);
      }

      return var2.c;
   }

   private float b(float var1, float var2, float var3) {
      if (this.u.b("Direct")) {
         return var3 > 0.0F ? var1 + var2 : 0.0F;
      } else {
         return (var1 + var2) * var3;
      }
   }

   private String d(Module var1) {
      String var2 = this.s.l() ? var1.i() : var1.b();
      String var3 = var1.k();
      return var2 + (var3 != null && !var3.isEmpty() ? " " + var3 : "");
   }

   private String b(ModuleCategory var1) {
      if (var1 == ModuleCategory.COMBAT) {
         return "\ue903";
      } else if (var1 == ModuleCategory.MOVEMENT) {
         return "\ue902";
      } else {
         return var1 == ModuleCategory.RENDER ? "\ue901" : "\ue900";
      }
   }

   private int b(int var1, int var2) {
      return Math.max(0, Math.min(255, var2)) << 24 | var1 & 16777215;
   }
}

