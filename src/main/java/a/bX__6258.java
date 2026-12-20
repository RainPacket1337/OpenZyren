package a;

import com.mojang.blaze3d.platform.Window;
import java.awt.Color;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class bX__6258 {
   private final List<dE__6445> a = new CopyOnWriteArrayList<>();

   public void a(dE__6445 var1) {
      if (!this.a.contains(var1)) {
         this.a.add(var1);
      }
   }

   public void a(dD__6444 var1) {
      Window var2 = Minecraft.getInstance().getWindow();
      float var3 = (float)var2.getGuiScaledWidth();
      float var4 = (float)var2.getGuiScaledHeight();

      for (dE__6445 var6 : this.a) {
         float var7 = var3 - var6.g().c + 2.0F;
         float var8 = var4 - var6.h().c;
         dK__644b.b(var1.a(), var7 + 2.0F, var8 + 4.0F, var6.a(), 20.0F, 5.0F, var6.c().a());
      }
   }

   public void a(dz__647a var1) {
      GuiGraphics var2 = var1.b();
      float var3 = 5.0F;

      for (dE__6445 var5 : this.a) {
         float var6 = var5.a();
         var3 += var5.b();
         bJ__624a var7 = var5.g();
         bJ__624a var8 = var5.h();
         float var9 = (float)(System.currentTimeMillis() - var5.f());
         if (var9 > (float)var5.e()) {
            var7.a = 0.0F;
            var8.a = 0.0F;
            if (var7.b(true)) {
               this.a.remove(var5);
            }
         } else {
            var7.a = var6;
            var8.a = var3;
         }

         var7.a(true);
         var8.a(true);
         Window var10 = Minecraft.getInstance().getWindow();
         float var11 = (float)var10.getGuiScaledWidth() - var7.c + 2.0F;
         float var12 = (float)var10.getGuiScaledHeight() - var8.c;
         dK__644b.b(var2, var11 + 2.0F, var12 + 4.0F, var5.a(), 20.0F, 5.0F, var5.c().a());
         a(var2, var5.d(), var11 + 6.0F, var12 + 9.0F, 0.35F, Color.WHITE.getRGB());
      }
   }

   private static void a(GuiGraphics var0, String var1, float var2, float var3, float var4, int var5) {
      if (var0 != null && var1 != null && !var1.isEmpty() && !(var4 <= 0.0F)) {
         bl__626c.c.a(var0, var1, (double)var2, (double)var3, new Color(var5, true), true, (double)var4);
      }
   }
}
