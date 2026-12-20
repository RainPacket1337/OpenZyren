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
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "PearlPrediction",
   c = "Renders prediction and can automatically counter thrown ender pearls.",
   d = ModuleCategory.MISC
)
public class PearlPredictionModule extends Module {
   public static bh__6268 m;
   public static boolean o;
   final cm__636d p = cI__6349.a(this, "HUD Size").a(0.35F).d(0.01F).b(0.1F).c(1.0F).a().d();
   private final Map<Integer, b2> q = new HashMap<>();
   final Set<UUID> r = new HashSet<>();
   private static final long s = 800L;
   private long t = 0L;
   private Vec3 u = null;
   private long v = 0L;
   private Vec3 w = null;

   @Override
   public void e() {
      this.r();
   }

   @Override
   public void f() {
      this.q.values().forEach(value -> value.a());
      this.q.clear();
      this.r();
   }

   @b
   public void a(dD__6444 var1) {
      if (!this.q.isEmpty()) {
         n__6e var2 = var1.b();
         if (var2 == n__6e.BLUR || var2 == n__6e.SHADOW || var2 == n__6e.GLOW) {
            int var3 = new Color(0, 0, 0, 55).getRGB();

            for (b2 var5 : this.q.values()) {
               if (var5.k > 0.1F && var5.l > 0.1F) {
                  dK__644b.a(var1.a(), var5.m, var5.n, var5.m + var5.k, var5.n + var5.l, var3);
               }
            }
         }
      }
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null && b.level != null) {
         this.c();
         this.q();
      }
   }

   @b
   public void a(dz__647a var1) {
      if (b.player != null && !this.q.isEmpty()) {
         GuiGraphics var2 = var1.b();
         float var3 = b.getDeltaTracker().getGameTimeDeltaPartialTick(false);

         for (b2 var5 : this.q.values()) {
            var5.a(var3);
            if (var5.k > 0.1F && var5.l > 0.1F) {
               this.a(var2, var5);
            }
         }
      }
   }

   @b
   public void a(V__56 var1) {
      if (var1.c() == n__6e.SEND && b.player != null) {
         if (var1.e() instanceof ServerboundUseItemPacket var2) {
            InteractionHand var4 = var2.getHand();
            if (var4 != null) {
               this.a(var4);
            }
         }
      }
   }

   private void c() {
      if (b.player.getMainHandItem().is(Items.ENDER_PEARL) || b.player.getOffhandItem().is(Items.ENDER_PEARL)) {
         this.v = System.currentTimeMillis();
         this.w = b.player.position();
      }
   }

   private void a(InteractionHand var1) {
      if (b.player.getItemInHand(var1).is(Items.ENDER_PEARL)) {
         this.t = System.currentTimeMillis();
         this.u = b.player.position();
      }
   }

   private boolean a(ThrownEnderpearl var1) {
      if (Objects.equals(var1.getOwner(), b.player)) {
         return true;
      } else if (this.r.contains(var1.getUUID())) {
         return true;
      } else {
         long var2 = System.currentTimeMillis();
         if (this.t != 0L && this.u != null) {
            if (var2 - this.t > 800L) {
               this.t = 0L;
               this.u = null;
               return false;
            } else if (var1.position().distanceTo(this.u) > 4.0) {
               return false;
            } else {
               this.r.add(var1.getUUID());
               return true;
            }
         } else if (this.v != 0L && this.w != null) {
            if (var2 - this.v > 800L) {
               this.v = 0L;
               this.w = null;
               return false;
            } else if (var1.position().distanceTo(this.w) > 4.0) {
               return false;
            } else {
               this.r.add(var1.getUUID());
               return true;
            }
         } else {
            return false;
         }
      }
   }

   private void q() {
      HashSet var1 = new HashSet();

      for (Entity var3 : b.level.entitiesForRendering()) {
         if (var3 instanceof ThrownEnderpearl) {
            ThrownEnderpearl var4 = (ThrownEnderpearl)var3;
            int var5 = var4.getId();
            var1.add(var5);
            b2 var6 = this.q.get(var5);
            if (var6 == null) {
               this.a(var4);
               var6 = new b2(this, var4);
               this.q.put(var5, var6);
            } else {
               var6.a(var4);
            }
         }
      }

      ArrayList var7 = new ArrayList();

      for (Integer var10 : this.q.keySet()) {
         if (!var1.contains(var10)) {
            var7.add(var10);
         }
      }

      for (Integer var11 : (Iterable<Integer>)var7) {
         b2 var12 = this.q.remove(var11);
         if (var12 != null) {
            this.r.remove(var12.b);
         }
      }

      if (this.r.size() > 100) {
         this.r.clear();
      }
   }

   private void r() {
      m = null;
      o = false;
      this.t = 0L;
      this.u = null;
      this.v = 0L;
      this.w = null;
      if (this.r.size() > 50) {
         this.r.clear();
      }
   }

   private void a(GuiGraphics var1, b2 var2) {
      if (var2.h != null) {
         int var3 = new Color(0, 0, 0, 55).getRGB();
         dK__644b.c(var1, var2.m, var2.n, var2.m + var2.k, var2.n + var2.l, var3);
         float var4 = var2.n + 2.0F;
         float var5 = (float)bl__626c.c.a(true, (double)this.p.p());
         bl__626c.c.a(1.0F);

         for (String var7 : var2.i) {
            float var8 = (var2.k - bl__626c.c.a(var7, (double)this.p.p())) / 2.0F;
            bl__626c.c.a(var1, var7, (double)(var2.m + var8), (double)var4, Color.WHITE, true, (double)this.p.p());
            var4 += var5 * 0.875F;
         }
      }
   }

   static Minecraft s() {
      return b;
   }

   static Minecraft t() {
      return b;
   }

   static Minecraft u() {
      return b;
   }

   static Minecraft v() {
      return b;
   }

   static Minecraft w() {
      return b;
   }
}


