package a;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Critical",
   c = "OpenRise Critical (Grim / SkipTicks / Optimize)",
   d = ModuleCategory.COMBAT
)
public class CriticalModule extends Module {
   public ck__636b m = cI__6349.a(this, "Mode").a("Grim", "SkipTicks", "Optimize", "StopSprint").a().f();
   public cm__636d o = cI__6349.a(this, "SkipTicks Range").a(3.0F).d(0.1F).b(1.0F).c(6.0F).a().d();
   public cl__636c p = cI__6349.a(this, "Auto Jump").a(false).a().c();
   public cl__636c q = cI__6349.a(this, "Debug").a(false).a().c();
   public cl__636c r = cI__6349.a(this, "Nearby Only").a(true).a().c();
   public cl__636c s = cI__6349.a(this, "Target RayCast").a(false).a().c();
   public cm__636d t = cI__6349.a(this, "RayCast Box Multiplier").a(1.5F).b(1.0F).c(3.0F).d(0.1F).a().d();
   public cl__636c u = cI__6349.a(this, "Ignore Naked").a(true).a().c();
   public cm__636d v = cI__6349.a(this, "Enemy Range").a(3.0F).b(1.0F).c(6.0F).d(0.25F).a().d();
   public cl__636c w = cI__6349.a(this, "Stop Auto Jump").a(false).a().c();
   public cm__636d x = cI__6349.a(this, "Auto Jump Range").a(3.0F).b(1.0F).c(6.0F).d(0.25F).a().d();
   public static boolean y;
   private Entity z;
   private boolean A;
   private boolean B;
   private boolean C;
   private boolean D;
   private boolean E;
   private int F;
   private static long G = -1L;

   private boolean c() {
      return this.m.b("StopSprint");
   }

   private void d(String var1) {
      if (this.q.l()) {
         bU__6255.a("[Critical] " + var1);
      }
   }

   private boolean a(Class<? extends Module> var1) {
      Module var2 = NavenClient.b().h().a(var1);
      return var2 != null && var2.m();
   }

   private boolean a(Entity var1) {
      if (var1 != null && b.player != null) {
         if (var1.getId() == b.player.getId()) {
            return false;
         } else {
            return !var1.isRemoved() && var1.isAlive() && !var1.isSpectator() ? !b.player.isAlliedTo(var1) : false;
         }
      } else {
         return false;
      }
   }

   private AABB q() {
      AABB var1 = b.player.getBoundingBox();
      double var2 = (double)this.t.p();
      double var4 = var1.getXsize() * (var2 - 1.0) * 0.5;
      double var6 = var1.getYsize() * (var2 - 1.0) * 0.5;
      double var8 = var1.getZsize() * (var2 - 1.0) * 0.5;
      return var1.inflate(var4, var6, var8);
   }

   private boolean b(Entity var1) {
      try {
         if (var1 instanceof LivingEntity && ((LivingEntity)var1).hasLineOfSight(b.player)) {
            Vec3 var2 = var1.getEyePosition();
            Vec3 var3 = var1.getLookAngle().normalize();
            double var4 = var2.distanceTo(b.player.getEyePosition());
            Vec3 var6 = var2.add(var3.scale(var4 + 1.0));
            AABB var7 = this.q();
            return var7.contains(var2) || var7.clip(var2, var6).isPresent();
         } else {
            return false;
         }
      } catch (Exception var8) {
         return false;
      }
   }

   private boolean c(Entity var1) {
      if (!(var1 instanceof LivingEntity var2)) {
         return false;
      } else {
         for (EquipmentSlot var6 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack var7 = var2.getItemBySlot(var6);
            if (var7 != null && !var7.isEmpty()) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean d(Entity var1) {
      if (!(var1 instanceof LivingEntity)) {
         return false;
      } else {
         ItemStack var2 = ((LivingEntity)var1).getMainHandItem();
         if (var2 != null && !var2.isEmpty()) {
            String var3 = var2.getItem().getDescriptionId().toLowerCase();
            return var3.contains("sword") || var3.contains("axe");
         } else {
            return false;
         }
      }
   }

   private boolean e(Entity var1) {
      return this.s.l() && !this.b(var1) ? false : !this.u.l() || this.c(var1) || this.d(var1);
   }

   private boolean a(double var1) {
      if (b.level != null && b.player != null) {
         double var3 = var1 * var1;

         for (AbstractClientPlayer var6 : b.level.players()) {
            if (this.a(var6) && !(b.player.distanceToSqr(var6) > var3) && this.e(var6)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean r() {
      if (b.player == null) {
         return false;
      } else if (b.player.onGround()) {
         return false;
      } else if (b.player.fallDistance <= 0.0) {
         return false;
      } else if (b.player.onClimbable()) {
         return false;
      } else if (b.player.isInWater()) {
         return false;
      } else if (b.player.isInLava()) {
         return false;
      } else {
         return b.player.isPassenger() ? false : !b.player.hasEffect(MobEffects.BLINDNESS);
      }
   }

   private boolean f(Entity var1) {
      if (!this.r()) {
         return false;
      } else if (!this.a(var1)) {
         return false;
      } else {
         double var2 = (double)this.v.p();
         return b.player.distanceToSqr(var1) > var2 * var2 ? false : this.e(var1);
      }
   }

   private void s() {
      if (!y) {
         y = true;
         this.d("sprint suppressed");
      }

      b.options.keySprint.setDown(false);
   }

   private void t() {
      if (y) {
         y = false;
         this.d("sprint restored");
      }
   }

   private void u() {
      if (b.player != null && b.level != null && !this.a(StuckModule.class) && !this.a(ScaffoldModule.class)) {
         double var1 = (double)this.v.p();
         boolean var3 = !this.r.l() || this.a(var1);
         if (var3 && this.r()) {
            this.s();
         } else {
            this.t();
         }
      } else {
         this.t();
      }
   }

   @b
   public void a(W__57 var1) {
      if (var1.e() == n__6e.PRE && b.player != null) {
         if (this.c()) {
            Entity var3 = var1.c();
            if (var3 != null && this.f(var3)) {
               this.s();
            }
         } else if (this.m.b("Optimize") && this.E) {
            var1.a(true);
         } else if (!this.m.b("SkipTicks")) {
            Entity var2 = var1.c();
            if (var2 != null && var2 instanceof LivingEntity) {
               if (b.player.isSprinting()) {
                  this.z = var2;
                  this.A = true;
               }

               if (b.player.fallDistance > 0.0 && !b.player.isSprinting() && this.A && this.B) {
                  this.A = false;
                  this.B = false;
                  if (this.m.b("Optimize")) {
                     this.E = false;
                  }
               }
            } else {
               this.z = null;
               this.A = false;
               this.B = false;
            }
         }
      }
   }

   @b
   public void a(dQ__6451 var1) {
      if (var1.a() == n__6e.PRE && b.player != null && b.level != null) {
         if (!this.m()) {
            this.B();
         } else if (this.c()) {
            this.u();
         } else {
            this.t();
            if (b.player.onGround()) {
               this.E = false;
            }

            if (this.m.b("SkipTicks")) {
               this.v();
               if (this.F > 0) {
                  this.F--;
                  NavenClient.s++;
               }
            } else if (this.m.b("Optimize")) {
               this.w();
            }
         }
      }
   }

   @b
   public void a(V__56 var1) {
      if (var1.c() == n__6e.SEND && b.player != null && this.m()) {
         if (!this.c()) {
            if (var1.e() instanceof ServerboundMovePlayerPacket) {
               if (this.z != null) {
                  if (this.m.b("Grim")) {
                     if (this.h(this.z) >= 2 && !(this.z.distanceTo(b.player) > 4.0F)) {
                        if (this.A && !b.player.onGround() && b.player.fallDistance > 0.0) {
                           this.A();
                           this.B = true;
                        }
                     } else {
                        this.z = null;
                        this.A = false;
                     }
                  } else if (this.m.b("Optimize")) {
                     if (this.h(this.z) >= 2 && !(this.z.distanceTo(b.player) > 4.0F)) {
                        double var2 = b.player.getDeltaMovement().y;
                        boolean var4 = this.E = !b.player.onGround() && var2 > 0.0 && var2 < 0.16;
                        if (this.A && this.z()) {
                           this.A();
                           this.D = true;
                        }
                     } else {
                        this.z = null;
                        this.A = false;
                        this.E = false;
                     }
                  }
               }
            }
         }
      }
   }

   @b
   public void a(cz__637a var1) {
      if (this.m() && b.player != null) {
         if (this.c()) {
            if (this.w.l() && b.player.onGround() && this.a((double)this.x.p())) {
               var1.a(true);
            }
         } else if (this.p.l()) {
            if (b.player.onGround() && b.player.isSprinting() && this.A) {
               var1.a(true);
            }
         }
      }
   }

   private void v() {
      Entity var1 = KillAuraModule.r;
      if (var1 != null) {
         if (this.g(var1)) {
            this.F = 0;
         } else {
            if (b.player.getDeltaMovement().y < 0.0 && !b.player.onGround() && b.player.distanceTo(var1) <= this.o.p() && this.F <= 0) {
               this.F = 1;
            }
         }
      }
   }

   private void w() {
      if (this.A && this.D && this.z() && !b.player.isSprinting()) {
         this.C = false;
         this.E = false;
         Entity var1 = this.z;
         if (var1 != null && this.a(var1, 4.0F) && this.x()) {
            b.gameMode.attack(b.player, var1);
            b.player.resetAttackStrengthTicker();
            b.player.swing(InteractionHand.MAIN_HAND);
         } else if (var1 != null) {
            this.C = true;
         }

         if (!this.C) {
            this.B = true;
            this.D = false;
         }
      }
   }

   private boolean x() {
      long var3 = b.level != null ? b.level.getGameTime() : (long)(b.player != null ? b.player.tickCount : 0);
      if (G == var3) {
         return false;
      } else {
         G = var3;
         return true;
      }
   }

   private boolean a(Entity var1, float var2) {
      if (var1 != null && b.player != null) {
         HitResult var4 = b.player.pick((double)var2, 1.0F, false);
         EntityHitResult var3;
         return var4 instanceof EntityHitResult && (var3 = (EntityHitResult)var4).getEntity() == var1;
      } else {
         return false;
      }
   }

   private boolean y() {
      return !b.player.onGround()
         && !b.player.onClimbable()
         && !b.player.isInWater()
         && !b.player.isInLava()
         && !b.player.isPassenger()
         && !b.player.getAbilities().flying;
   }

   private boolean z() {
      return this.y() && b.player.fallDistance > 0.0;
   }

   private boolean g(Entity var1) {
      if (b.player.onClimbable()) {
         return true;
      } else if (b.player.isInWater()) {
         return true;
      } else if (b.player.isInLava()) {
         return true;
      } else if (b.player.isPassenger()) {
         return true;
      } else if (!(var1 instanceof LivingEntity var2)) {
         return true;
      } else {
         return var2.hurtTime > 10 ? true : var2.getHealth() <= 0.0F;
      }
   }

   private int h(Entity var1) {
      int var2;
      if (var1 instanceof LivingEntity var3) {
         var2 = var3.hurtTime;
      } else {
         var2 = 0;
      }

      return var2;
   }

   private void A() {
      b.player.setSprinting(false);
      b.options.keyShift.setDown(false);
   }

   private void B() {
      this.z = null;
      this.A = false;
      this.B = false;
      this.C = false;
      this.D = false;
      this.F = 0;
      this.E = false;
      this.t();
   }

   @Override
   public void e() {
      this.B();
   }

   @Override
   public void f() {
      this.B();
      y = false;
   }
}
