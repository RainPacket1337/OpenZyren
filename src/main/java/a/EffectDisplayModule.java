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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "EffectDisplay",
   description = "Displays potion effects on the HUD",
   category = ModuleCategory.RENDER
)
public class EffectDisplayModule extends Module {
   private List<Runnable> m;
   private final Map<Holder<MobEffect>, WidgetAnimationState> o = new ConcurrentHashMap<>();
   private final Color p = new Color(150, 45, 45, 255);
   private final Color q = new Color(0, 0, 0, 50);
   private final List<Vector4f> r = new ArrayList<>();

   @Subscribe(4)
   public void onRenderQueuedEffects(RenderHudEvent paramRenderHudEvent) {
      this.m.forEach(Runnable::run);
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if (paramPostProcessMaskEvent.getPhase() == EventPhase.BLUR || paramPostProcessMaskEvent.getPhase() == EventPhase.SHADOW) {
         for (Vector4f localVector4f : this.r) {
            if (localVector4f.z() > 0.0F && localVector4f.w() > 0.0F) {
               RenderUtils.b(paramPostProcessMaskEvent.getPoseStack(), localVector4f.x(), localVector4f.y(), localVector4f.z(), localVector4f.w(), 5.0F, 1073741824);
            }
         }
      }
   }

   @Subscribe
   public void onRenderEffectDisplay(RenderHudEvent paramRenderHudEvent) {
      if (minecraft.player != null) {
         GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();

         for (MobEffectInstance localMobEffectInstance : minecraft.player.getActiveEffects()) {
            WidgetAnimationState localWidgetAnimationState;
            if (this.o.containsKey(localMobEffectInstance.getEffect())) {
               localWidgetAnimationState = this.o.get(localMobEffectInstance.getEffect());
            } else {
               localWidgetAnimationState = new WidgetAnimationState();
               this.o.put(localMobEffectInstance.getEffect(), localWidgetAnimationState);
            }

            localWidgetAnimationState.d = Math.max(localWidgetAnimationState.d, localMobEffectInstance.getDuration());
            localWidgetAnimationState.e = localMobEffectInstance.getDuration();
            localWidgetAnimationState.f = localMobEffectInstance.getAmplifier();
            localWidgetAnimationState.g = false;
         }

         int localInt = minecraft.getWindow().getGuiScaledHeight() / 2 - this.o.size() * 16;
         this.m = Lists.newArrayListWithExpectedSize(this.o.size());
         this.r.clear();

         for (Entry localEntry : this.o.entrySet()) {
            WidgetAnimationState localWidgetAnimationState2 = (WidgetAnimationState)localEntry.getValue();
            String localString = this.a((Holder<MobEffect>)localEntry.getKey(), localWidgetAnimationState2);
            if (localWidgetAnimationState2.b.c == -1.0F) {
               localWidgetAnimationState2.b.c = (float)localInt;
            }

            FontRenderer localFontRenderer = FontRegistry.c;
            localWidgetAnimationState2.h = 25.0F + localFontRenderer.a(localString, 0.3) + 20.0F;
            float localFloat = localWidgetAnimationState2.a.c;
            float localFloat2 = localWidgetAnimationState2.b.c;
            localWidgetAnimationState2.g = !minecraft.player.hasEffect((Holder)localEntry.getKey());
            if (localWidgetAnimationState2.g) {
               localWidgetAnimationState2.a.a = -localWidgetAnimationState2.h - 20.0F;
               if (localFloat <= -localWidgetAnimationState2.h - 20.0F) {
                  this.o.remove(localEntry.getKey());
               }
            } else {
               localWidgetAnimationState2.c.a = (float)localWidgetAnimationState2.e / (float)localWidgetAnimationState2.d * localWidgetAnimationState2.h;
               if (localWidgetAnimationState2.c.c <= 0.0F) {
                  localWidgetAnimationState2.c.c = localWidgetAnimationState2.c.a;
               }

               localWidgetAnimationState2.a.a = 10.0F;
               localWidgetAnimationState2.b.a = (float)localInt;
               localWidgetAnimationState2.b.a(true);
            }

            localWidgetAnimationState2.c.a(true);
            localWidgetAnimationState2.a.a(true);
            this.r.add(new Vector4f(localFloat + 2.0F, localFloat2 + 2.0F, localWidgetAnimationState2.h - 2.0F, 28.0F));
            PolygonClipper.beginMask(false);
            RenderUtils.b(localGuiGraphics, localFloat + 2.0F, localFloat2 + 2.0F, localWidgetAnimationState2.h - 2.0F, 28.0F, 5.0F, -1);
            PolygonClipper.beginClip(true);
            RenderUtils.e(localGuiGraphics, localFloat, localFloat2, localWidgetAnimationState2.h, 30.0F, this.q.getRGB());
            RenderUtils.e(localGuiGraphics, localFloat, localFloat2, localWidgetAnimationState2.c.c, 30.0F, this.q.getRGB());
            PolygonClipper.reset();
            RenderUtils.b(localGuiGraphics, localFloat + localWidgetAnimationState2.h - 10.0F, localFloat2 + 7.0F, 5.0F, 18.0F, 2.0F, this.p.getRGB());
            localFontRenderer.a(localGuiGraphics, localString, (double)(localFloat + 27.0F), (double)(localFloat2 + 7.0F), this.p, true, 0.3);
            String localString2 = StringUtil.formatTickDuration(localWidgetAnimationState2.e, minecraft.level.tickRateManager().tickrate());
            localFontRenderer.a(localGuiGraphics, localString2, (double)(localFloat + 27.0F), (double)(localFloat2 + 17.0F), Color.WHITE, true, 0.25);
            localInt += 34;
         }
      }
   }

   public String a(Holder<MobEffect> paramHolder, WidgetAnimationState paramWidgetAnimationState) {
      String localString = ((MobEffect)paramHolder.value()).getDisplayName().getString();
      String localString2;
      if (paramWidgetAnimationState.f == 0) {
         localString2 = "";
      } else if (paramWidgetAnimationState.f == 1) {
         localString2 = " " + I18n.get("enchantment.level.2", new Object[0]);
      } else if (paramWidgetAnimationState.f == 2) {
         localString2 = " " + I18n.get("enchantment.level.3", new Object[0]);
      } else if (paramWidgetAnimationState.f == 3) {
         localString2 = " " + I18n.get("enchantment.level.4", new Object[0]);
      } else {
         localString2 = " " + paramWidgetAnimationState.f;
      }

      return localString + localString2;
   }
}
