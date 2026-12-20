package a;

import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.Npc;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.scores.PlayerTeam;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Velocity",
   c = "OpenRise GrimVelocity / GrimReduceVelocity port",
   d = ModuleCategory.COMBAT
)
public class VelocityModule extends Module {
   public ck__636b m = cI__6349.a(this, "Mode").a("Grim", "Grim Reduce").a(0).a().f();
   public cl__636c o = this.a("On Swing", false, this::B);
   public cl__636c p = this.a("Target Players", true, this::A);
   public cl__636c q = this.a("Target Invisibles", false, this::z);
   public cl__636c r = this.a("Target Animals", false, this::y);
   public cl__636c s = this.a("Target Mobs", false, this::x);
   public cl__636c t = this.a("Target Teammates", true, this::w);
   public cl__636c u = this.a("Debug", false, null);
   static final Minecraft v = Minecraft.getInstance();
   private static volatile boolean w;
   private static volatile boolean x;
   private static volatile int y;
   private static volatile int z;
   private static volatile int A;
   static volatile long B = -1L;
   private static volatile Entity C;
   static volatile boolean D;
   static volatile boolean E;
   static volatile boolean F;
   static volatile boolean G;
   static volatile boolean H;
   private static volatile String I = "";
   private static final c0 J = new c0();

   @Override
   public void e() {
      s();
   }

   @Override
   public void f() {
      s();
   }

   @b
   public void a(R__52 var1) {
      if (v.player != null && v.level != null) {
         if (this.m.b("Grim")) {
            try {
               Packet var2 = var1.c();
               if (var2 instanceof ClientboundDamageEventPacket var9) {
                  if (var9.entityId() == v.player.getId()) {
                     this.d("DamageEvent");
                  }

                  return;
               }

               if (var2 instanceof ClientboundEntityEventPacket var8) {
                  if (var8.getEventId() == 2 && b(var8.getEntity(v.level))) {
                     this.d("EntityEvent 2");
                  }

                  return;
               }

               if (!(var2 instanceof ClientboundSetEntityMotionPacket var3)) {
                  return;
               }

               if (var3.getId() != v.player.getId()) {
                  return;
               }

               if (!w) {
                  return;
               }

               w = false;
               x = true;
               y++;
               if (this.u.l()) {
                  String var4 = "unknown";

                  try {
                     var4 = String.valueOf(v.player.getDeltaMovement());
                  } catch (Throwable var6) {
                  }

                  this.f("cancelled local S12 (#" + y + ", delta=" + var4 + ")");
               }

               var1.a(true);
            } catch (Throwable var7) {
               this.a(var7);
            }
         }
      }
   }

   @b
   public void a(cz__637a var1) {
      if (v.player == null || v.level == null) {
         s();
      } else if (this.m.b("Grim Reduce")) {
         s();

         try {
            v();
            this.c();
         } catch (Throwable var3) {
            this.b(var3);
         }
      } else if (!this.m.b("Grim")) {
         s();
      } else if (x) {
         try {
            this.r();
            x = false;
         } catch (Throwable var4) {
            this.c(var4);
         }
      }
   }

   private void c() {
      if ((!this.o.l() || v.player.swinging) && v.player.tickCount > 20) {
         if (B >= 0L) {
            long var1 = (long)v.player.tickCount - B;
            if (var1 >= 0L && var1 <= 14L && !D && !E && !F && !G && !H) {
               Entity var3 = this.q();
               if (var3 != null && v.gameMode != null) {
                  ClientPacketListener var4 = v.getConnection();
                  if (var4 != null) {
                     if (this.a(var3)) {
                        var4.send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
                        v.gameMode.attack(v.player, var3);
                        A++;
                        if (this.u.l()) {
                           bU__6255.a(false, "[Velocity/Grim Reduce] attack #" + A + ", age=" + var1 + ", target=" + var3.getName().getString());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Entity q() {
      boolean var1 = this.p.l();
      boolean var2 = this.q.l();
      boolean var3 = this.r.l();
      boolean var4 = this.s.l();
      boolean var5 = this.t.l();
      Entity var6 = v.getCameraEntity();

      for (Entity var8 : v.level.entitiesForRendering()) {
         if (var8 instanceof LivingEntity
            && var8 != var6
            && !(var8 instanceof ArmorStand)
            && !cG__6347.a(var8.getName().getString())
            && (!(var8 instanceof Player) || var1)
            && (!(var8 instanceof Enemy) && !(var8 instanceof Npc) || var4)
            && (!(var8 instanceof Animal) && !(var8 instanceof AmbientCreature) && !(var8 instanceof WaterAnimal) || var3)
            && (var2 || !var8.isInvisible())) {
            if (!var5 && var8 instanceof Player) {
               Player var9 = (Player)var8;
               PlayerTeam var10 = var9.getTeam();
               PlayerTeam var11 = v.player.getTeam();
               if (var10 != null && var11 != null && var10.getColor() == var11.getColor()) {
                  continue;
               }
            }

            if (v.player.distanceTo(var8) <= 7.0F) {
               return var8;
            }
         }
      }

      return null;
   }

   private boolean a(Entity var1) {
      try {
         if (v.hitResult instanceof EntityHitResult var3 && var3.getEntity() == var1) {
            return true;
         }

         return false;
      } catch (Throwable var4) {
         this.b(var4);
         return false;
      }
   }

   private void r() {
      ClientPacketListener var1 = v.getConnection();
      if (var1 != null) {
         HitResult var2 = v.hitResult;
         boolean var3 = false;

         try {
            var3 = var2 != null && var2.getType() == Type.BLOCK;
         } catch (Throwable var5) {
         }

         Action var4 = v.player.swinging && var3 ? Action.START_DESTROY_BLOCK : Action.STOP_DESTROY_BLOCK;
         var1.send(new ServerboundPlayerActionPacket(var4, v.player.blockPosition(), Direction.UP));
         z++;
         this.f("sent " + var4 + " (#" + z + ")");
      }
   }

   private void d(String var1) {
      w = true;
      this.f("hurt marker: " + var1);
   }

   private void f(String var1) {
      if (this.u.l()) {
         bU__6255.a(false, "[Velocity/Grim] " + var1);
      }
   }

   private void a(Throwable var1) {
      this.a("[Velocity/Grim] packet error: ", var1);
   }

   private void b(Throwable var1) {
      this.a("[Velocity/Grim Reduce] ", var1);
   }

   private void c(Throwable var1) {
      this.a("[Velocity/Grim] action error: ", var1);
   }

   private void a(String var1, Throwable var2) {
      String var3 = String.valueOf(var2);
      if (!var3.equals(I)) {
         I = var3;
         bU__6255.a(false, var1 + var3);
      }
   }

   private cl__636c a(String var1, boolean var2, Supplier<Boolean> var3) {
      cI__6349 var4 = cI__6349.a(this, var1).a(var2);
      if (var3 != null) {
         var4.a(var3);
      }

      return var4.a().c();
   }

   private static boolean b(Entity var0) {
      return v.player != null && var0 != null && var0 == v.player;
   }

   static void s() {
      w = false;
      x = false;
   }

   static void t() {
      D = false;
      E = false;
      F = false;
      G = false;
      H = false;
   }

   static void u() {
      B = -1L;
      C = v.player;
      t();
   }

   static void v() {
      if (v.player != C) {
         u();
      }
   }

   static void d(Throwable var0) {
      String var1 = String.valueOf(var0);
      if (!var1.equals(I)) {
         I = var1;
         System.err.println("[Velocity/Grim Reduce] " + var1);
      }
   }

   private Boolean w() {
      return this.m.b("Grim Reduce");
   }

   private Boolean x() {
      return this.m.b("Grim Reduce");
   }

   private Boolean y() {
      return this.m.b("Grim Reduce");
   }

   private Boolean z() {
      return this.m.b("Grim Reduce");
   }

   private Boolean A() {
      return this.m.b("Grim Reduce");
   }

   private Boolean B() {
      return this.m.b("Grim Reduce");
   }

   static {
      NavenClient var0 = NavenClient.b();
      if (var0 != null && var0.c() != null) {
         var0.c().a(J);
      }
   }
}
