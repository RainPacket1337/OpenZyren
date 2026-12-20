package a;

import java.awt.Color;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.world.entity.Entity;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "EffectTags",
   c = "Show the player's effect tags.",
   d = ModuleCategory.MISC
)
public class EffectTagsModule extends Module {
   private final cl__636c m = cI__6349.a(this, "Debug").a(false).a().c();
   private final cl__636c o = cI__6349.a(this, "Shared").a(true).a().c();
   private final List<cN__634e> p = new CopyOnWriteArrayList<>();

   @b
   public void a(bv__6276 var1) {
      try {
         this.a(var1.a());
      } catch (Exception var3) {
      }
   }

   private static boolean a(bh__6268 var0) {
      if (var0 == null) {
         return false;
      } else {
         float var1 = var0.c();
         float var2 = var0.d();
         return !Float.isNaN(var1)
            && !Float.isInfinite(var1)
            && !Float.isNaN(var2)
            && !Float.isInfinite(var2)
            && Math.abs(var1) < 1000000.0F
            && Math.abs(var2) < 1000000.0F;
      }
   }

   private void a(float var1) {
      this.p.clear();

      for (Entity var3 : b.level.entitiesForRendering()) {
         if (var3 != b.player && var3 instanceof AbstractClientPlayer) {
            double var4 = cc__6363.a(var1, var3.xo, var3.getX());
            double var6 = cc__6363.a(var1, var3.yo, var3.getY()) + (double)var3.getBbHeight();
            double var8 = cc__6363.a(var1, var3.zo, var3.getZ());
            bh__6268 var10 = dw__6477.a(var4, var6, var8, var1);
            if (a(var10)) {
               this.p.add(new cN__634e((AbstractClientPlayer)var3, var10, de__6465.a((AbstractClientPlayer)var3)));
            }
         }
      }

      if (this.o.l()) {
         Map var12 = de__6465.a();

         for (cR__6352 var14 : (Iterable<cR__6352>)var12.values()) {
            double var5 = var14.b();
            double var7 = var14.c() + (double)b.player.getBbHeight();
            double var9 = var14.d();
            bh__6268 var11 = dw__6477.a(var5, var7, var9, var1);
            if (a(var11)) {
               this.p.add(new cN__634e(null, var11, Set.of(var14.i())));
            }
         }
      }
   }

   @b
   public void a(dz__647a var1) {
      GuiGraphics var2 = var1.b();

      for (cN__634e var4 : this.p) {
         double var5 = 0.0;

         for (String var8 : var4.c()) {
            a(var2, I18n.get(var8, new Object[0]), var4.b().a + 10.0F, (float)((double)var4.b().b + var5), 0.3F, Color.RED.getRGB());
            var5 += bl__626c.c.a(true, 0.3F);
         }

         if (this.m.l() && var4.a() != null) {
            AbstractClientPlayer var11 = var4.a();
            LinkedHashSet var12 = new LinkedHashSet();
            var12.add("X: " + var11.getX());
            var12.add("Y: " + var11.getY());
            var12.add("Z: " + var11.getZ());
            var12.add("Ticks: " + var11.tickCount);

            for (String var10 : (Iterable<String>)var12) {
               a(var2, var10, var4.b().a + 10.0F, (float)((double)var4.b().b + var5), 0.35F, Color.RED.getRGB());
               var5 += bl__626c.c.a(true, 0.35F);
            }
         }
      }
   }

   private static void a(GuiGraphics var0, String var1, float var2, float var3, float var4, int var5) {
      if (var0 != null && var1 != null && !var1.isEmpty() && !(var4 <= 0.0F)) {
         bl__626c.c.a(var0, var1, (double)var2, (double)var3, new Color(var5, true), true, (double)var4);
      }
   }
}

