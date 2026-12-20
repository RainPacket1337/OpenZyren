package a;

import com.google.common.collect.Lists;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.Holder;
import net.minecraft.util.StringUtil;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import org.joml.Vector4f;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "EffectDisplay",
   c = "Displays potion effects on the HUD",
   d = ModuleCategory.RENDER
)
public class EffectDisplayModule extends Module {
   private List<Runnable> m;
   private final Map<Holder<MobEffect>, dF__6446> o = new ConcurrentHashMap<>();
   private final Color p = new Color(150, 45, 45, 255);
   private final Color q = new Color(0, 0, 0, 50);
   private final List<Vector4f> r = new ArrayList<>();

   @b(4)
   public void a(dz__647a var1) {
      this.m.forEach(Runnable::run);
   }

   @b
   public void a(dD__6444 var1) {
      if (var1.b() == n__6e.BLUR || var1.b() == n__6e.SHADOW) {
         for (Vector4f var3 : this.r) {
            if (var3.z() > 0.0F && var3.w() > 0.0F) {
               dK__644b.b(var1.a(), var3.x(), var3.y(), var3.z(), var3.w(), 5.0F, 1073741824);
            }
         }
      }
   }

   @b
   public void b(dz__647a var1) {
      if (b.player != null) {
         GuiGraphics var2 = var1.b();

         for (MobEffectInstance var4 : b.player.getActiveEffects()) {
            dF__6446 var5;
            if (this.o.containsKey(var4.getEffect())) {
               var5 = this.o.get(var4.getEffect());
            } else {
               var5 = new dF__6446();
               this.o.put(var4.getEffect(), var5);
            }

            var5.d = Math.max(var5.d, var4.getDuration());
            var5.e = var4.getDuration();
            var5.f = var4.getAmplifier();
            var5.g = false;
         }

         int var12 = b.getWindow().getGuiScaledHeight() / 2 - this.o.size() * 16;
         this.m = Lists.newArrayListWithExpectedSize(this.o.size());
         this.r.clear();

         for (Entry var14 : this.o.entrySet()) {
            dF__6446 var6 = (dF__6446)var14.getValue();
            String var7 = this.a((Holder<MobEffect>)var14.getKey(), var6);
            if (var6.b.c == -1.0F) {
               var6.b.c = (float)var12;
            }

            bK__624b var8 = bl__626c.c;
            var6.h = 25.0F + var8.a(var7, 0.3) + 20.0F;
            float var9 = var6.a.c;
            float var10 = var6.b.c;
            var6.g = !b.player.hasEffect((Holder)var14.getKey());
            if (var6.g) {
               var6.a.a = -var6.h - 20.0F;
               if (var9 <= -var6.h - 20.0F) {
                  this.o.remove(var14.getKey());
               }
            } else {
               var6.c.a = (float)var6.e / (float)var6.d * var6.h;
               if (var6.c.c <= 0.0F) {
                  var6.c.c = var6.c.a;
               }

               var6.a.a = 10.0F;
               var6.b.a = (float)var12;
               var6.b.a(true);
            }

            var6.c.a(true);
            var6.a.a(true);
            this.r.add(new Vector4f(var9 + 2.0F, var10 + 2.0F, var6.h - 2.0F, 28.0F));
            cu__6375.a(false);
            dK__644b.b(var2, var9 + 2.0F, var10 + 2.0F, var6.h - 2.0F, 28.0F, 5.0F, -1);
            cu__6375.b(true);
            dK__644b.e(var2, var9, var10, var6.h, 30.0F, this.q.getRGB());
            dK__644b.e(var2, var9, var10, var6.c.c, 30.0F, this.q.getRGB());
            cu__6375.a();
            dK__644b.b(var2, var9 + var6.h - 10.0F, var10 + 7.0F, 5.0F, 18.0F, 2.0F, this.p.getRGB());
            var8.a(var2, var7, (double)(var9 + 27.0F), (double)(var10 + 7.0F), this.p, true, 0.3);
            String var11 = StringUtil.formatTickDuration(var6.e, b.level.tickRateManager().tickrate());
            var8.a(var2, var11, (double)(var9 + 27.0F), (double)(var10 + 17.0F), Color.WHITE, true, 0.25);
            var12 += 34;
         }
      }
   }

   public String a(Holder<MobEffect> var1, dF__6446 var2) {
      String var3 = ((MobEffect)var1.value()).getDisplayName().getString();
      String var4;
      if (var2.f == 0) {
         var4 = "";
      } else if (var2.f == 1) {
         var4 = " " + I18n.get("enchantment.level.2", new Object[0]);
      } else if (var2.f == 2) {
         var4 = " " + I18n.get("enchantment.level.3", new Object[0]);
      } else if (var2.f == 3) {
         var4 = " " + I18n.get("enchantment.level.4", new Object[0]);
      } else {
         var4 = " " + var2.f;
      }

      return var3 + var4;
   }
}
