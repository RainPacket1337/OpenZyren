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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "EffectTags",
   description = "Show the player's effect tags.",
   category = ModuleCategory.MISC
)
public class EffectTagsModule extends Module {
   private final BooleanValue settingDebug = ValueBuilder.create(this, "Debug").defaultValue(false).build().asBoolean();
   private final BooleanValue settingShared = ValueBuilder.create(this, "Shared").defaultValue(true).build().asBoolean();
   private final List<ItemTrackerTargetInfo> p = new CopyOnWriteArrayList<>();

   @Subscribe
   public void onRenderWorld(RenderWorldEvent paramRenderWorldEvent) {
      try {
         this.a(paramRenderWorldEvent.getPartialTick());
      } catch (Exception caughtException) {
      }
   }

   private static boolean a(ClientVector2 paramClientVector2) {
      if (paramClientVector2 == null) {
         return false;
      } else {
         float localFloat = paramClientVector2.getX();
         float localFloat2 = paramClientVector2.getY();
         return !Float.isNaN(localFloat)
            && !Float.isInfinite(localFloat)
            && !Float.isNaN(localFloat2)
            && !Float.isInfinite(localFloat2)
            && Math.abs(localFloat) < 1000000.0F
            && Math.abs(localFloat2) < 1000000.0F;
      }
   }

   private void a(float paramFloat) {
      this.p.clear();

      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         if (localEntity != minecraft.player && localEntity instanceof AbstractClientPlayer) {
            double localDouble = MathUtils.a(paramFloat, localEntity.xo, localEntity.getX());
            double localDouble2 = MathUtils.a(paramFloat, localEntity.yo, localEntity.getY()) + (double)localEntity.getBbHeight();
            double localDouble3 = MathUtils.a(paramFloat, localEntity.zo, localEntity.getZ());
            ClientVector2 localClientVector2 = WorldProjectionUtils.a(localDouble, localDouble2, localDouble3, paramFloat);
            if (a(localClientVector2)) {
               this.p.add(new ItemTrackerTargetInfo((AbstractClientPlayer)localEntity, localClientVector2, SharedItemTracker.a((AbstractClientPlayer)localEntity)));
            }
         }
      }

      if (this.settingShared.getValue()) {
         Map localMap = SharedItemTracker.a();

         for (SharedEspData localSharedEspData : (Iterable<SharedEspData>)localMap.values()) {
            double localDouble4 = localSharedEspData.b();
            double localDouble5 = localSharedEspData.c() + (double)minecraft.player.getBbHeight();
            double localDouble6 = localSharedEspData.d();
            ClientVector2 localClientVector22 = WorldProjectionUtils.a(localDouble4, localDouble5, localDouble6, paramFloat);
            if (a(localClientVector22)) {
               this.p.add(new ItemTrackerTargetInfo(null, localClientVector22, Set.of(localSharedEspData.i())));
            }
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();

      for (ItemTrackerTargetInfo localItemTrackerTargetInfo : this.p) {
         double localDouble = 0.0;

         for (String localString : localItemTrackerTargetInfo.c()) {
            a(localGuiGraphics, I18n.get(localString, new Object[0]), localItemTrackerTargetInfo.getScreenPosition().x + 10.0F, (float)((double)localItemTrackerTargetInfo.getScreenPosition().y + localDouble), 0.3F, Color.RED.getRGB());
            localDouble += FontRegistry.c.a(true, 0.3F);
         }

         if (this.settingDebug.getValue() && localItemTrackerTargetInfo.a() != null) {
            AbstractClientPlayer localAbstractClientPlayer = localItemTrackerTargetInfo.a();
            LinkedHashSet localLinkedHashSet = new LinkedHashSet();
            localLinkedHashSet.add("X: " + localAbstractClientPlayer.getX());
            localLinkedHashSet.add("Y: " + localAbstractClientPlayer.getY());
            localLinkedHashSet.add("Z: " + localAbstractClientPlayer.getZ());
            localLinkedHashSet.add("Ticks: " + localAbstractClientPlayer.tickCount);

            for (String localString2 : (Iterable<String>)localLinkedHashSet) {
               a(localGuiGraphics, localString2, localItemTrackerTargetInfo.getScreenPosition().x + 10.0F, (float)((double)localItemTrackerTargetInfo.getScreenPosition().y + localDouble), 0.35F, Color.RED.getRGB());
               localDouble += FontRegistry.c.a(true, 0.35F);
            }
         }
      }
   }

   private static void a(GuiGraphics paramGuiGraphics, String paramString, float paramFloat, float paramFloat2, float paramFloat3, int paramInt) {
      if (paramGuiGraphics != null && paramString != null && !paramString.isEmpty() && !(paramFloat3 <= 0.0F)) {
         FontRegistry.c.a(paramGuiGraphics, paramString, (double)paramFloat, (double)paramFloat2, new Color(paramInt, true), true, (double)paramFloat3);
      }
   }
}

