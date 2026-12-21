package a;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.SpectralArrow;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AntiArrow",
   description = "ZephyrAntiArrow - dodges incoming projectiles",
   category = ModuleCategory.COMBAT
)
public class AntiArrowModule extends Module {
   private static final double m = 2304.0;
   private static final int o = 40;
   private static final double p = 1.5;
   private static final double q = 1.5;
   private static final double r = 0.8;
   private static final double s = 0.01;
   public BooleanValue settingPauseNearEnemy = ValueBuilder.create(this, "Pause Near Enemy").defaultValue(false).build().asBoolean();
   public FloatValue settingEnemyRange = ValueBuilder.create(this, "Enemy Range").defaultValue(4.0F).increment(0.5F).minimum(1.0F).maximum(16.0F).build().asFloat();
   private int v = -1;
   private int w;

   @Subscribe
   public void onMoveInput(MoveInputEvent paramMoveInputEvent) {
      if (minecraft.player != null && minecraft.level != null) {
         LocalPlayer localLocalPlayer = minecraft.player;
         if (minecraft.screen == null && !localLocalPlayer.isUsingItem() && !localLocalPlayer.isSpectator() && (!this.settingPauseNearEnemy.getValue() || !this.b(localLocalPlayer))) {
            EntityHitCandidate localEntityHitCandidate = this.a(localLocalPlayer);
            if (localEntityHitCandidate == null) {
               this.c();
            } else {
               int[] localIntArray = this.b(localEntityHitCandidate, localLocalPlayer);
               if (localIntArray != null) {
                  paramMoveInputEvent.setForward((float)localIntArray[0]);
                  paramMoveInputEvent.setStrafe((float)localIntArray[1]);
               }
            }
         } else {
            this.c();
         }
      }
   }

   private void c() {
      this.v = -1;
      this.w = 0;
   }

   private boolean a(Entity paramEntity) {
      return paramEntity instanceof Arrow || paramEntity instanceof SpectralArrow || paramEntity instanceof ThrownTrident;
   }

   private static double a(double paramDouble, double paramDouble2, double paramDouble3) {
      return paramDouble * paramDouble + paramDouble2 * paramDouble2 + paramDouble3 * paramDouble3;
   }

   private EntityHitCandidate a(Entity paramEntity, Player paramPlayer) {
      if (!(paramEntity.distanceToSqr(paramPlayer) > 2304.0) && !paramEntity.noPhysics) {
         Entity localEntity = paramEntity instanceof Projectile localProjectile ? localProjectile.getOwner() : null;
         if (localEntity != null && localEntity.getId() == paramPlayer.getId()) {
            return null;
         } else {
            Vec3 localVec3 = paramEntity.getDeltaMovement();
            if (a(localVec3.x, localVec3.y, localVec3.z) < 0.01) {
               return null;
            } else {
               Vec3 localVec32 = new Vec3(paramPlayer.getX() - paramEntity.getX(), paramPlayer.getEyeY() - paramEntity.getY(), paramPlayer.getZ() - paramEntity.getZ());
               if (localVec3.dot(localVec32) <= 0.0) {
                  return null;
               } else {
                  Vec3 localVec33 = paramEntity.position();
                  Vec3 localVec34 = paramPlayer.getDeltaMovement();
                  AABB localAABB = paramPlayer.getBoundingBox().inflate(1.5);

                  for (int index = 0; index < 40; index++) {
                     Vec3 localVec35 = localVec33.add(localVec3);
                     int localInt = Math.min(index + 1, 2);
                     AABB localAABB2 = localAABB.move(localVec34.x * (double)localInt, 0.0, localVec34.z * (double)localInt);
                     Vec3 localVec36 = (Vec3)localAABB2.clip(localVec33, localVec35).orElse(null);
                     Vec3 localVec37 = this.a(paramEntity, localVec33, localVec35);
                     if (localVec36 != null && (localVec37 == null || localVec33.distanceToSqr(localVec36) < localVec33.distanceToSqr(localVec37))) {
                        return new EntityHitCandidate(paramEntity, localVec33, localVec3, index);
                     }

                     if (localVec37 != null) {
                        return null;
                     }

                     localVec33 = localVec35;
                     double localDouble = paramEntity.isInWater() ? 0.6 : 0.99;
                     localVec3 = localVec3.scale(localDouble);
                     if (!paramEntity.isNoGravity()) {
                        localVec3 = localVec3.add(0.0, -0.05, 0.0);
                     }
                  }

                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   private Vec3 a(Entity paramEntity, Vec3 paramVec3, Vec3 paramVec32) {
      BlockHitResult localBlockHitResult = minecraft.level.clip(new ClipContext(paramVec3, paramVec32, Block.COLLIDER, Fluid.NONE, paramEntity));
      return localBlockHitResult.getType() == Type.MISS ? null : localBlockHitResult.getLocation();
   }

   private EntityHitCandidate a(Player paramPlayer) {
      EntityHitCandidate localEntityHitCandidate = null;

      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         if (this.a(localEntity)) {
            EntityHitCandidate localEntityHitCandidate2 = this.a(localEntity, paramPlayer);
            if (localEntityHitCandidate2 != null && (localEntityHitCandidate == null || localEntityHitCandidate2.g < localEntityHitCandidate.g)) {
               localEntityHitCandidate = localEntityHitCandidate2;
            }
         }
      }

      return localEntityHitCandidate;
   }

   private boolean b(Player paramPlayer) {
      double localDouble = (double)this.settingEnemyRange.getValue();
      double localDouble2 = localDouble * localDouble;

      for (Player localPlayer : minecraft.level.players()) {
         if (localPlayer != paramPlayer && localPlayer.isAlive() && !localPlayer.isSpectator() && paramPlayer.distanceToSqr(localPlayer) <= localDouble2) {
            return true;
         }
      }

      return false;
   }

   private int a(EntityHitCandidate paramEntityHitCandidate, Player paramPlayer) {
      if (paramEntityHitCandidate.d.getId() == this.v && this.w != 0) {
         return this.w;
      } else {
         Vec3 localVec3 = paramEntityHitCandidate.f;
         double localDouble = Math.sqrt(localVec3.x * localVec3.x + localVec3.z * localVec3.z);
         if (localDouble < 0.001) {
            return 0;
         } else {
            double localDouble2 = -localVec3.z / localDouble;
            double localDouble3 = localVec3.x / localDouble;
            Vec3 localVec32 = paramPlayer.getDeltaMovement();
            double localDouble4 = paramPlayer.getX() + localVec32.x * 2.0;
            double localDouble5 = paramPlayer.getZ() + localVec32.z * 2.0;
            double localDouble6 = (localDouble4 - paramEntityHitCandidate.e.x) * localDouble2 + (localDouble5 - paramEntityHitCandidate.e.z) * localDouble3;
            if (Math.abs(localDouble6) < 0.05) {
               localDouble6 = localVec32.x * localDouble2 + localVec32.z * localDouble3;
            }

            this.v = paramEntityHitCandidate.d.getId();
            this.w = localDouble6 < 0.0 ? -1 : 1;
            return this.w;
         }
      }
   }

   private int[] a(double paramDouble, double paramDouble2, float paramFloat) {
      double localDouble = Math.toRadians((double)paramFloat);
      double localDouble2 = -Math.sin(localDouble) * paramDouble + Math.cos(localDouble) * paramDouble2;
      double localDouble3 = Math.cos(localDouble) * paramDouble + Math.sin(localDouble) * paramDouble2;
      int localInt = Math.abs(localDouble2) < 0.382683 ? 0 : (localDouble2 > 0.0 ? 1 : -1);
      int localInt2 = Math.abs(localDouble3) < 0.382683 ? 0 : (localDouble3 > 0.0 ? 1 : -1);
      return new int[]{localInt, localInt2};
   }

   private Vec3 a(int paramInt, int paramInt2, float paramFloat) {
      double localDouble = Math.toRadians((double)paramFloat);
      double localDouble2 = -Math.sin(localDouble) * (double)paramInt + Math.cos(localDouble) * (double)paramInt2;
      double localDouble3 = Math.cos(localDouble) * (double)paramInt + Math.sin(localDouble) * (double)paramInt2;
      double localDouble4 = Math.sqrt(localDouble2 * localDouble2 + localDouble3 * localDouble3);
      return new Vec3(localDouble2 / localDouble4, 0.0, localDouble3 / localDouble4);
   }

   private boolean a(Player paramPlayer, int paramInt, int paramInt2) {
      if (paramInt == 0 && paramInt2 == 0) {
         return false;
      } else {
         Vec3 localVec3 = this.a(paramInt, paramInt2, paramPlayer.getYRot());
         AABB localAABB = paramPlayer.getBoundingBox().move(localVec3.x * 0.8, 0.0, localVec3.z * 0.8);
         return minecraft.level.noCollision(paramPlayer, localAABB);
      }
   }

   private int[] b(EntityHitCandidate paramEntityHitCandidate, Player paramPlayer) {
      Vec3 localVec3 = paramEntityHitCandidate.f;
      double localDouble = localVec3.x * localVec3.x + localVec3.z * localVec3.z;
      double localDouble2 = Math.sqrt(localDouble);
      if (localDouble2 < 0.001) {
         return null;
      } else {
         double localDouble3 = paramPlayer.getX() - paramEntityHitCandidate.e.x;
         double localDouble4 = paramPlayer.getZ() - paramEntityHitCandidate.e.z;
         double localDouble5 = (localDouble3 * localVec3.x + localDouble4 * localVec3.z) / localDouble;
         double localDouble6 = paramEntityHitCandidate.e.x + localVec3.x * localDouble5;
         double localDouble7 = paramEntityHitCandidate.e.z + localVec3.z * localDouble5;
         double localDouble8 = Math.sqrt(Math.pow(paramPlayer.getX() - localDouble6, 2.0) + Math.pow(paramPlayer.getZ() - localDouble7, 2.0));
         if (localDouble8 > 1.5) {
            return null;
         } else {
            int localInt = this.a(paramEntityHitCandidate, paramPlayer);
            if (localInt == 0) {
               return null;
            } else {
               double localDouble9 = -localVec3.z / localDouble2;
               double localDouble10 = localVec3.x / localDouble2;
               int[] localIntArray = this.a(localDouble9 * (double)localInt, localDouble10 * (double)localInt, paramPlayer.getYRot());
               if (this.a(paramPlayer, localIntArray[0], localIntArray[1])) {
                  return localIntArray;
               } else {
                  int[] localIntArray2 = this.a(-localDouble9 * (double)localInt, -localDouble10 * (double)localInt, paramPlayer.getYRot());
                  return this.a(paramPlayer, localIntArray2[0], localIntArray2[1]) ? localIntArray2 : null;
               }
            }
         }
      }
   }
}
