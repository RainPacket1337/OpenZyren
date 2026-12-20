package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

public class d0 implements dV__6456 {
   private final List<d1> b = new ArrayList<>();
   private static final long c = 1500L;

   @Override
   public int b() {
      return 50;
   }

   @Override
   public boolean c() {
      this.a();
      return !this.b.isEmpty();
   }

   public void b(Module var1) {
      long var2 = System.currentTimeMillis();
      boolean var4 = var1.m();
      d1 var5 = null;

      for (d1 var7 : this.b) {
         if (var7.b == var1) {
            var5 = var7;
            break;
         }
      }

      if (var5 != null) {
         var5.b(var4, var2);
      } else {
         this.b.add(0, new d1(var1, var2, var4));
      }
   }

   private void a() {
      long var1 = System.currentTimeMillis();
      this.b.removeIf(var2 -> var1 - var2.c >= 1500L);
   }

   @Override
   public void b(GuiGraphics var1, float var2, float var3) {
      this.a();
      if (!this.b.isEmpty()) {
         int var4 = s__73.d();
         float var5 = var3 + 6.0F;

         for (d1 var7 : this.b) {
            var7.b();
            float var8 = var7.e.c;
            float var9 = var7.g.c;
            float var10 = var2 + 6.0F;
            dK__644b.b(var1, var10, var5, 35.0F, 35.0F, 5.0F, new Color(40, 40, 40, 200).getRGB());
            float var12 = var10 + 3.5F;
            float var13 = var5 + 10.5F;
            dK__644b.b(var1, var12, var13, 28.0F, 14.0F, 7.0F, new Color(30, 30, 30, 255).getRGB());
            float var14 = 10.0F;
            float var15 = var13 + (14.0F - var14) / 2.0F;
            float var16 = var12 + 2.0F;
            float var17 = var12 + 28.0F - var14 - 2.0F;
            float var18 = var16 + (var17 - var16) * var8;
            dK__644b.b(var1, var18 + 0.5F, var15 + 0.5F, var14, var14, var14 / 2.0F, new Color(0, 0, 0, 80).getRGB());
            float var19 = var7.d ? var9 : 1.0F - var9;
            Color var20 = new Color(150, 150, 150, 255);
            Color var21 = new Color(var4);
            int var22 = (int)((float)var20.getRed() + (float)(var21.getRed() - var20.getRed()) * var19);
            int var23 = (int)((float)var20.getGreen() + (float)(var21.getGreen() - var20.getGreen()) * var19);
            int var24 = (int)((float)var20.getBlue() + (float)(var21.getBlue() - var20.getBlue()) * var19);
            dK__644b.b(var1, var18, var15, var14, var14, var14 / 2.0F, new Color(var22, var23, var24, 255).getRGB());
            float var25 = var10 + 40.0F;
            Color var26 = var7.d ? new Color(var4) : new Color(200, 200, 200, 255);
            bl__626c.a.a(var1, "Module Toggled", (double)var25, (double)var5, var26, true, 0.4);
            String var27 = var7.b.b() + " has been " + (var7.d ? "Enabled" : "Disabled") + "!";
            float var28 = (float)bl__626c.a.a(true, 0.4);
            bl__626c.a.a(var1, var27, (double)var25, (double)(var5 + var28 + 4.0F), new Color(-1), true, 0.3);
            float var29 = var28 + 4.0F + (float)bl__626c.a.a(true, 0.3);
            float var30 = var5 + var29 + 8.0F;
            float var31 = this.b(var7) - 12.0F;
            dK__644b.b(var1, var2 + 6.0F, var30, var31, 6.0F, 3.0F, new Color(30, 30, 30, 200).getRGB());
            float var32 = var7.f.c;
            if (var32 > 0.0F) {
               int var33 = (int)(255.0F * var32);
               Color var34;
               if (var7.d) {
                  float var35 = 0.7F + 0.3F * var9;
                  var34 = new Color(
                     (int)((float)(var4 >> 16 & 0xFF) * var35), (int)((float)(var4 >> 8 & 0xFF) * var35), (int)((float)(var4 & 0xFF) * var35), var33
                  );
               } else {
                  var34 = new Color(255, 100, 100, var33);
               }

               dK__644b.b(var1, var2 + 6.0F, var30, var31 * var32, 6.0F, 3.0F, var34.getRGB());
            }

            var5 += this.g() + 4.0F;
         }
      }
   }

   private float b(d1 var1) {
      float var2 = bl__626c.a.a("Module Toggled", 0.4);
      String var3 = var1.b.b() + " has been " + (var1.d ? "Enabled" : "Disabled") + "!";
      float var4 = bl__626c.a.a(var3, 0.3);
      return 46.0F + Math.max(var2, var4) + 6.0F;
   }

   private float g() {
      return 6.0F + (float)bl__626c.a.a(true, 0.4) + 12.0F + (float)bl__626c.a.a(true, 0.3) + 6.0F + 6.0F;
   }

   @Override
   public float d() {
      this.a();
      if (this.b.isEmpty()) {
         return 200.0F;
      } else {
         float var1 = 0.0F;

         for (d1 var3 : this.b) {
            var1 = Math.max(var1, this.b(var3));
         }

         return var1;
      }
   }

   @Override
   public float e() {
      this.a();
      if (this.b.isEmpty()) {
         return 40.0F;
      } else {
         float var1 = 0.0F;

         for (int var2 = 0; var2 < this.b.size(); var2++) {
            var1 += this.g();
            if (var2 < this.b.size() - 1) {
               var1 += 4.0F;
            }
         }

         return var1;
      }
   }
}
