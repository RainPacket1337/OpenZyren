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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Critical",
   description = "OpenRise Critical (Grim / SkipTicks / Optimize)",
   category = ModuleCategory.COMBAT
)
public class CriticalModule extends Module {
   public ModeValue settingMode = ValueBuilder.create(this, "Mode").modes("Grim", "SkipTicks", "Optimize", "StopSprint").build().asMode();
   public FloatValue settingSkipTicksRange = ValueBuilder.create(this, "SkipTicks Range").defaultValue(3.0F).increment(0.1F).minimum(1.0F).maximum(6.0F).build().asFloat();
   public BooleanValue settingAutoJump = ValueBuilder.create(this, "Auto Jump").defaultValue(false).build().asBoolean();
   public BooleanValue settingDebug = ValueBuilder.create(this, "Debug").defaultValue(false).build().asBoolean();
   public BooleanValue settingNearbyOnly = ValueBuilder.create(this, "Nearby Only").defaultValue(true).build().asBoolean();
   public BooleanValue settingTargetRayCast = ValueBuilder.create(this, "Target RayCast").defaultValue(false).build().asBoolean();
   public FloatValue settingRayCastBoxMultiplier = ValueBuilder.create(this, "RayCast Box Multiplier").defaultValue(1.5F).minimum(1.0F).maximum(3.0F).increment(0.1F).build().asFloat();
   public BooleanValue settingIgnoreNaked = ValueBuilder.create(this, "Ignore Naked").defaultValue(true).build().asBoolean();
   public FloatValue settingEnemyRange = ValueBuilder.create(this, "Enemy Range").defaultValue(3.0F).minimum(1.0F).maximum(6.0F).increment(0.25F).build().asFloat();
   public BooleanValue settingStopAutoJump = ValueBuilder.create(this, "Stop Auto Jump").defaultValue(false).build().asBoolean();
   public FloatValue settingAutoJumpRange = ValueBuilder.create(this, "Auto Jump Range").defaultValue(3.0F).minimum(1.0F).maximum(6.0F).increment(0.25F).build().asFloat();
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
      return this.settingMode.isMode("StopSprint");
   }

   private void d(String paramString) {
      if (this.settingDebug.getValue()) {
         ChatMessages.a("[Critical] " + paramString);
      }
   }

   private boolean a(Class<? extends Module> paramClass) {
      Module localModule = NavenClient.getInstance().getModuleManager().getModule(paramClass);
      return localModule != null && localModule.isEnabled();
   }

   private boolean a(Entity paramEntity) {
      if (paramEntity != null && minecraft.player != null) {
         if (paramEntity.getId() == minecraft.player.getId()) {
            return false;
         } else {
            return !paramEntity.isRemoved() && paramEntity.isAlive() && !paramEntity.isSpectator() ? !minecraft.player.isAlliedTo(paramEntity) : false;
         }
      } else {
         return false;
      }
   }

   private AABB q() {
      AABB localAABB = minecraft.player.getBoundingBox();
      double localDouble = (double)this.settingRayCastBoxMultiplier.getValue();
      double localDouble2 = localAABB.getXsize() * (localDouble - 1.0) * 0.5;
      double localDouble3 = localAABB.getYsize() * (localDouble - 1.0) * 0.5;
      double localDouble4 = localAABB.getZsize() * (localDouble - 1.0) * 0.5;
      return localAABB.inflate(localDouble2, localDouble3, localDouble4);
   }

   private boolean b(Entity paramEntity) {
      try {
         if (paramEntity instanceof LivingEntity && ((LivingEntity)paramEntity).hasLineOfSight(minecraft.player)) {
            Vec3 localVec3 = paramEntity.getEyePosition();
            Vec3 localVec32 = paramEntity.getLookAngle().normalize();
            double localDouble = localVec3.distanceTo(minecraft.player.getEyePosition());
            Vec3 localVec33 = localVec3.add(localVec32.scale(localDouble + 1.0));
            AABB localAABB = this.q();
            return localAABB.contains(localVec3) || localAABB.clip(localVec3, localVec33).isPresent();
         } else {
            return false;
         }
      } catch (Exception caughtException) {
         return false;
      }
   }

   private boolean c(Entity paramEntity) {
      if (!(paramEntity instanceof LivingEntity localLivingEntity)) {
         return false;
      } else {
         for (EquipmentSlot localEquipmentSlot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack localItemStack = localLivingEntity.getItemBySlot(localEquipmentSlot);
            if (localItemStack != null && !localItemStack.isEmpty()) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean d(Entity paramEntity) {
      if (!(paramEntity instanceof LivingEntity)) {
         return false;
      } else {
         ItemStack localItemStack = ((LivingEntity)paramEntity).getMainHandItem();
         if (localItemStack != null && !localItemStack.isEmpty()) {
            String localString = localItemStack.getItem().getDescriptionId().toLowerCase();
            return localString.contains("sword") || localString.contains("axe");
         } else {
            return false;
         }
      }
   }

   private boolean e(Entity paramEntity) {
      return this.settingTargetRayCast.getValue() && !this.b(paramEntity) ? false : !this.settingIgnoreNaked.getValue() || this.c(paramEntity) || this.d(paramEntity);
   }

   private boolean a(double paramDouble) {
      if (minecraft.level != null && minecraft.player != null) {
         double localDouble = paramDouble * paramDouble;

         for (AbstractClientPlayer localAbstractClientPlayer : minecraft.level.players()) {
            if (this.a(localAbstractClientPlayer) && !(minecraft.player.distanceToSqr(localAbstractClientPlayer) > localDouble) && this.e(localAbstractClientPlayer)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean r() {
      if (minecraft.player == null) {
         return false;
      } else if (minecraft.player.onGround()) {
         return false;
      } else if (minecraft.player.fallDistance <= 0.0) {
         return false;
      } else if (minecraft.player.onClimbable()) {
         return false;
      } else if (minecraft.player.isInWater()) {
         return false;
      } else if (minecraft.player.isInLava()) {
         return false;
      } else {
         return minecraft.player.isPassenger() ? false : !minecraft.player.hasEffect(MobEffects.BLINDNESS);
      }
   }

   private boolean f(Entity paramEntity) {
      if (!this.r()) {
         return false;
      } else if (!this.a(paramEntity)) {
         return false;
      } else {
         double localDouble = (double)this.settingEnemyRange.getValue();
         return minecraft.player.distanceToSqr(paramEntity) > localDouble * localDouble ? false : this.e(paramEntity);
      }
   }

   private void s() {
      if (!y) {
         y = true;
         this.d("sprint suppressed");
      }

      minecraft.options.keySprint.setDown(false);
   }

   private void t() {
      if (y) {
         y = false;
         this.d("sprint restored");
      }
   }

   private void u() {
      if (minecraft.player != null && minecraft.level != null && !this.a(StuckModule.class) && !this.a(ScaffoldModule.class)) {
         double localDouble = (double)this.settingEnemyRange.getValue();
         boolean localBoolean = !this.settingNearbyOnly.getValue() || this.a(localDouble);
         if (localBoolean && this.r()) {
            this.s();
         } else {
            this.t();
         }
      } else {
         this.t();
      }
   }

   @Subscribe
   public void onAttackEntity(AttackEntityEvent paramAttackEntityEvent) {
      if (paramAttackEntityEvent.getPhase() == EventPhase.PRE && minecraft.player != null) {
         if (this.c()) {
            Entity localEntity = paramAttackEntityEvent.getEntity();
            if (localEntity != null && this.f(localEntity)) {
               this.s();
            }
         } else if (this.settingMode.isMode("Optimize") && this.E) {
            paramAttackEntityEvent.setCancelled(true);
         } else if (!this.settingMode.isMode("SkipTicks")) {
            Entity localEntity2 = paramAttackEntityEvent.getEntity();
            if (localEntity2 != null && localEntity2 instanceof LivingEntity) {
               if (minecraft.player.isSprinting()) {
                  this.z = localEntity2;
                  this.A = true;
               }

               if (minecraft.player.fallDistance > 0.0 && !minecraft.player.isSprinting() && this.A && this.B) {
                  this.A = false;
                  this.B = false;
                  if (this.settingMode.isMode("Optimize")) {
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

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null && minecraft.level != null) {
         if (!this.isEnabled()) {
            this.B();
         } else if (this.c()) {
            this.u();
         } else {
            this.t();
            if (minecraft.player.onGround()) {
               this.E = false;
            }

            if (this.settingMode.isMode("SkipTicks")) {
               this.v();
               if (this.F > 0) {
                  this.F--;
                  NavenClient.s++;
               }
            } else if (this.settingMode.isMode("Optimize")) {
               this.w();
            }
         }
      }
   }

   @Subscribe
   public void onMonitoredPacket(MonitoredPacketEvent paramMonitoredPacketEvent) {
      if (paramMonitoredPacketEvent.getPhase() == EventPhase.SEND && minecraft.player != null && this.isEnabled()) {
         if (!this.c()) {
            if (paramMonitoredPacketEvent.getPacket() instanceof ServerboundMovePlayerPacket) {
               if (this.z != null) {
                  if (this.settingMode.isMode("Grim")) {
                     if (this.h(this.z) >= 2 && !(this.z.distanceTo(minecraft.player) > 4.0F)) {
                        if (this.A && !minecraft.player.onGround() && minecraft.player.fallDistance > 0.0) {
                           this.A();
                           this.B = true;
                        }
                     } else {
                        this.z = null;
                        this.A = false;
                     }
                  } else if (this.settingMode.isMode("Optimize")) {
                     if (this.h(this.z) >= 2 && !(this.z.distanceTo(minecraft.player) > 4.0F)) {
                        double localDouble = minecraft.player.getDeltaMovement().y;
                        boolean localBoolean = this.E = !minecraft.player.onGround() && localDouble > 0.0 && localDouble < 0.16;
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

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      if (this.isEnabled() && minecraft.player != null) {
         if (this.c()) {
            if (this.settingStopAutoJump.getValue() && minecraft.player.onGround() && this.a((double)this.settingAutoJumpRange.getValue())) {
               paramMoveInputEvent.setJumping(true);
            }
         } else if (this.settingAutoJump.getValue()) {
            if (minecraft.player.onGround() && minecraft.player.isSprinting() && this.A) {
               paramMoveInputEvent.setJumping(true);
            }
         }
      }
   }

   private void v() {
      Entity localEntity = KillAuraModule.r;
      if (localEntity != null) {
         if (this.g(localEntity)) {
            this.F = 0;
         } else {
            if (minecraft.player.getDeltaMovement().y < 0.0 && !minecraft.player.onGround() && minecraft.player.distanceTo(localEntity) <= this.settingSkipTicksRange.getValue() && this.F <= 0) {
               this.F = 1;
            }
         }
      }
   }

   private void w() {
      if (this.A && this.D && this.z() && !minecraft.player.isSprinting()) {
         this.C = false;
         this.E = false;
         Entity localEntity = this.z;
         if (localEntity != null && this.a(localEntity, 4.0F) && this.x()) {
            minecraft.gameMode.attack(minecraft.player, localEntity);
            minecraft.player.resetAttackStrengthTicker();
            minecraft.player.swing(InteractionHand.MAIN_HAND);
         } else if (localEntity != null) {
            this.C = true;
         }

         if (!this.C) {
            this.B = true;
            this.D = false;
         }
      }
   }

   private boolean x() {
      long localLong = minecraft.level != null ? minecraft.level.getGameTime() : (long)(minecraft.player != null ? minecraft.player.tickCount : 0);
      if (G == localLong) {
         return false;
      } else {
         G = localLong;
         return true;
      }
   }

   private boolean a(Entity paramEntity, float paramFloat) {
      if (paramEntity != null && minecraft.player != null) {
         HitResult localHitResult = minecraft.player.pick((double)paramFloat, 1.0F, false);
         EntityHitResult localEntityHitResult;
         return localHitResult instanceof EntityHitResult && (localEntityHitResult = (EntityHitResult)localHitResult).getEntity() == paramEntity;
      } else {
         return false;
      }
   }

   private boolean y() {
      return !minecraft.player.onGround()
         && !minecraft.player.onClimbable()
         && !minecraft.player.isInWater()
         && !minecraft.player.isInLava()
         && !minecraft.player.isPassenger()
         && !minecraft.player.getAbilities().flying;
   }

   private boolean z() {
      return this.y() && minecraft.player.fallDistance > 0.0;
   }

   private boolean g(Entity paramEntity) {
      if (minecraft.player.onClimbable()) {
         return true;
      } else if (minecraft.player.isInWater()) {
         return true;
      } else if (minecraft.player.isInLava()) {
         return true;
      } else if (minecraft.player.isPassenger()) {
         return true;
      } else if (!(paramEntity instanceof LivingEntity localLivingEntity)) {
         return true;
      } else {
         return localLivingEntity.hurtTime > 10 ? true : localLivingEntity.getHealth() <= 0.0F;
      }
   }

   private int h(Entity paramEntity) {
      int localInt;
      if (paramEntity instanceof LivingEntity localLivingEntity) {
         localInt = localLivingEntity.hurtTime;
      } else {
         localInt = 0;
      }

      return localInt;
   }

   private void A() {
      minecraft.player.setSprinting(false);
      minecraft.options.keyShift.setDown(false);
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
   public void onEnable() {
      this.B();
   }

   @Override
   public void onDisable() {
      this.B();
      y = false;
   }
}
