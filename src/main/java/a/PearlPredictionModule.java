package a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "PearlPrediction",
   description = "Renders prediction and can automatically counter thrown ender pearls.",
   category = ModuleCategory.MISC
)
public class PearlPredictionModule extends Module {
   public static ClientVector2 screenPosition;
   public static boolean o;
   final FloatValue settingHUDSize = ValueBuilder.create(this, "HUD Size").defaultValue(0.35F).increment(0.01F).minimum(0.1F).maximum(1.0F).build().asFloat();
   private final Map<Integer, PearlLandingPrediction> q = new HashMap<>();
   final Set<UUID> r = new HashSet<>();
   private static final long s = 800L;
   private long t = 0L;
   private Vec3 u = null;
   private long v = 0L;
   private Vec3 w = null;

   @Override
   public void onEnable() {
      this.r();
   }

   @Override
   public void onDisable() {
      this.q.values().forEach(value -> value.a());
      this.q.clear();
      this.r();
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if (!this.q.isEmpty()) {
         EventPhase localEventPhase = paramPostProcessMaskEvent.getPhase();
         if (localEventPhase == EventPhase.BLUR || localEventPhase == EventPhase.SHADOW || localEventPhase == EventPhase.GLOW) {
            int localInt = new Color(0, 0, 0, 55).getRGB();

            for (PearlLandingPrediction localPearlLandingPrediction : this.q.values()) {
               if (localPearlLandingPrediction.k > 0.1F && localPearlLandingPrediction.l > 0.1F) {
                  RenderUtils.a(paramPostProcessMaskEvent.getPoseStack(), localPearlLandingPrediction.m, localPearlLandingPrediction.n, localPearlLandingPrediction.m + localPearlLandingPrediction.k, localPearlLandingPrediction.n + localPearlLandingPrediction.l, localInt);
               }
            }
         }
      }
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null && minecraft.level != null) {
         this.c();
         this.q();
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      if (minecraft.player != null && !this.q.isEmpty()) {
         GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
         float localFloat = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);

         for (PearlLandingPrediction localPearlLandingPrediction : this.q.values()) {
            localPearlLandingPrediction.a(localFloat);
            if (localPearlLandingPrediction.k > 0.1F && localPearlLandingPrediction.l > 0.1F) {
               this.a(localGuiGraphics, localPearlLandingPrediction);
            }
         }
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.SEND && minecraft.player != null) {
         if (paramMonitoredPacketEvent.getPacket() instanceof ServerboundUseItemPacket localServerboundUseItemPacket) {
            InteractionHand localInteractionHand = localServerboundUseItemPacket.getHand();
            if (localInteractionHand != null) {
               this.a(localInteractionHand);
            }
         }
      }
   }

   private void c() {
      if (minecraft.player.getMainHandItem().is(Items.ENDER_PEARL) || minecraft.player.getOffhandItem().is(Items.ENDER_PEARL)) {
         this.v = System.currentTimeMillis();
         this.w = minecraft.player.position();
      }
   }

   private void a(InteractionHand paramInteractionHand) {
      if (minecraft.player.getItemInHand(paramInteractionHand).is(Items.ENDER_PEARL)) {
         this.t = System.currentTimeMillis();
         this.u = minecraft.player.position();
      }
   }

   private boolean a(ThrownEnderpearl paramThrownEnderpearl) {
      if (Objects.equals(paramThrownEnderpearl.getOwner(), minecraft.player)) {
         return true;
      } else if (this.r.contains(paramThrownEnderpearl.getUUID())) {
         return true;
      } else {
         long localLong = System.currentTimeMillis();
         if (this.t != 0L && this.u != null) {
            if (localLong - this.t > 800L) {
               this.t = 0L;
               this.u = null;
               return false;
            } else if (paramThrownEnderpearl.position().distanceTo(this.u) > 4.0) {
               return false;
            } else {
               this.r.add(paramThrownEnderpearl.getUUID());
               return true;
            }
         } else if (this.v != 0L && this.w != null) {
            if (localLong - this.v > 800L) {
               this.v = 0L;
               this.w = null;
               return false;
            } else if (paramThrownEnderpearl.position().distanceTo(this.w) > 4.0) {
               return false;
            } else {
               this.r.add(paramThrownEnderpearl.getUUID());
               return true;
            }
         } else {
            return false;
         }
      }
   }

   private void q() {
      HashSet localHashSet = new HashSet();

      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         if (localEntity instanceof ThrownEnderpearl) {
            ThrownEnderpearl localThrownEnderpearl = (ThrownEnderpearl)localEntity;
            int localInt = localThrownEnderpearl.getId();
            localHashSet.add(localInt);
            PearlLandingPrediction localPearlLandingPrediction = this.q.get(localInt);
            if (localPearlLandingPrediction == null) {
               this.a(localThrownEnderpearl);
               localPearlLandingPrediction = new PearlLandingPrediction(this, localThrownEnderpearl);
               this.q.put(localInt, localPearlLandingPrediction);
            } else {
               localPearlLandingPrediction.a(localThrownEnderpearl);
            }
         }
      }

      ArrayList localArrayList = new ArrayList();

      for (Integer localInteger : this.q.keySet()) {
         if (!localHashSet.contains(localInteger)) {
            localArrayList.add(localInteger);
         }
      }

      for (Integer localInteger2 : (Iterable<Integer>)localArrayList) {
         PearlLandingPrediction localPearlLandingPrediction2 = this.q.remove(localInteger2);
         if (localPearlLandingPrediction2 != null) {
            this.r.remove(localPearlLandingPrediction2.uuid);
         }
      }

      if (this.r.size() > 100) {
         this.r.clear();
      }
   }

   private void r() {
      screenPosition = null;
      o = false;
      this.t = 0L;
      this.u = null;
      this.v = 0L;
      this.w = null;
      if (this.r.size() > 50) {
         this.r.clear();
      }
   }

   private void a(GuiGraphics paramGuiGraphics, PearlLandingPrediction paramPearlLandingPrediction) {
      if (paramPearlLandingPrediction.screenPosition != null) {
         int localInt = new Color(0, 0, 0, 55).getRGB();
         RenderUtils.c(paramGuiGraphics, paramPearlLandingPrediction.m, paramPearlLandingPrediction.n, paramPearlLandingPrediction.m + paramPearlLandingPrediction.k, paramPearlLandingPrediction.n + paramPearlLandingPrediction.l, localInt);
         float localFloat = paramPearlLandingPrediction.n + 2.0F;
         float localFloat2 = (float)FontRegistry.c.a(true, (double)this.settingHUDSize.getValue());
         FontRegistry.c.a(1.0F);

         for (String localString : paramPearlLandingPrediction.i) {
            float localFloat3 = (paramPearlLandingPrediction.k - FontRegistry.c.a(localString, (double)this.settingHUDSize.getValue())) / 2.0F;
            FontRegistry.c.a(paramGuiGraphics, localString, (double)(paramPearlLandingPrediction.m + localFloat3), (double)localFloat, Color.WHITE, true, (double)this.settingHUDSize.getValue());
            localFloat += localFloat2 * 0.875F;
         }
      }
   }

   static Minecraft s() {
      return minecraft;
   }

   static Minecraft t() {
      return minecraft;
   }

   static Minecraft u() {
      return minecraft;
   }

   static Minecraft v() {
      return minecraft;
   }

   static Minecraft w() {
      return minecraft;
   }
}


