package a;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class TargetRotationCalculator {
   private TargetRotationCalculator() {
   }

   public static YawPitch a(KillAuraModule paramKillAuraModule, Entity paramEntity) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (paramEntity != null && localMinecraft.player != null) {
         TargetRotationResult localTargetRotationResult = TargetPointUtils.b(localMinecraft.player, paramEntity, a());
         if (localTargetRotationResult == null) {
            return null;
         } else {
            YawPitch localYawPitch = new YawPitch(localTargetRotationResult.b, localTargetRotationResult.c);
            if (localMinecraft.options != null) {
               localYawPitch.b(((Double)localMinecraft.options.sensitivity().get()).floatValue());
            }

            return localYawPitch;
         }
      } else {
         return null;
      }
   }

   public static YawPitch b(KillAuraModule paramKillAuraModule, Entity paramEntity) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (paramEntity != null && localMinecraft.player != null) {
         TargetRotationResult localTargetRotationResult = TargetPointUtils.b(localMinecraft.player, paramEntity, a());
         if (localTargetRotationResult == null) {
            return null;
         } else {
            double localDouble = (double)paramKillAuraModule.settingRotationPrediction.getValue();
            if (paramKillAuraModule.settingTurnMatrix.getValue() && paramKillAuraModule.settingPredictionStack.getValue()) {
               localDouble = ReachRangeUtils.b(localDouble, true, true, paramKillAuraModule.settingTurnMatrixPower.getValue());
            }

            localDouble = Math.max(localDouble, 9.999999999999999E68);
            if (paramKillAuraModule.settingBiteBoost.getValue()) {
               localDouble = 1.0E150;
            }

            localDouble = RotationTurnCalculator.b(localDouble, true, paramKillAuraModule.settingBiteBoost.getValue(), paramKillAuraModule.settingHvHBiteBoost.getValue(), (double)paramKillAuraModule.settingBiteBoostMultiplier.getValue());
            AABB localAABB = paramEntity.getBoundingBox();
            Vec3 localVec3 = localAABB.getCenter();
            double localDouble2 = (paramEntity.getX() - paramEntity.xo) * 0.65 + (paramEntity.xo - paramEntity.xOld) * 0.35;
            double localDouble3 = (paramEntity.getY() - paramEntity.yo) * 0.65 + (paramEntity.yo - paramEntity.yOld) * 0.35;
            double localDouble4 = (paramEntity.getZ() - paramEntity.zo) * 0.65 + (paramEntity.zo - paramEntity.zOld) * 0.35;
            double localDouble5 = localVec3.x + localDouble2 * localDouble;
            double localDouble6 = localVec3.y + localDouble3 * localDouble;
            double localDouble7 = localVec3.z + localDouble4 * localDouble;
            if (!paramKillAuraModule.settingHvHBiteBoost.getValue() && !paramKillAuraModule.settingBiteBoost.getValue() && !paramKillAuraModule.settingBiteMax.getValue()) {
               localDouble5 = Mth.clamp(localDouble5, localAABB.minX + 0.001, localAABB.maxX - 0.001);
               localDouble6 = Mth.clamp(localDouble6, localAABB.minY + 0.001, localAABB.maxY - 0.001);
               localDouble7 = Mth.clamp(localDouble7, localAABB.minZ + 0.001, localAABB.maxZ - 0.001);
            } else {
               localDouble5 = RotationTurnCalculator.c(localDouble5, localAABB.minX + 0.001, localAABB.maxX - 0.001, paramKillAuraModule.settingBiteBoost.getValue(), paramKillAuraModule.settingHvHBiteBoost.getValue(), (double)paramKillAuraModule.settingBiteBoostMultiplier.getValue());
               localDouble6 = RotationTurnCalculator.c(localDouble6, localAABB.minY + 0.001, localAABB.maxY - 0.001, paramKillAuraModule.settingBiteBoost.getValue(), paramKillAuraModule.settingHvHBiteBoost.getValue(), (double)paramKillAuraModule.settingBiteBoostMultiplier.getValue());
               localDouble7 = RotationTurnCalculator.c(localDouble7, localAABB.minZ + 0.001, localAABB.maxZ - 0.001, paramKillAuraModule.settingBiteBoost.getValue(), paramKillAuraModule.settingHvHBiteBoost.getValue(), (double)paramKillAuraModule.settingBiteBoostMultiplier.getValue());
            }

            return a(localMinecraft.player.getEyePosition(), new Vec3(localDouble5, localDouble6, localDouble7));
         }
      } else {
         return null;
      }
   }

   private static YawPitch a(Vec3 paramVec3, Vec3 paramVec32) {
      double localDouble = paramVec32.x - paramVec3.x;
      double localDouble2 = paramVec32.y - paramVec3.y;
      double localDouble3 = paramVec32.z - paramVec3.z;
      double localDouble4 = Math.sqrt(localDouble * localDouble + localDouble3 * localDouble3);
      float localFloat = (float)(Math.toDegrees(Math.atan2(localDouble3, localDouble)) - 90.0);
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(localDouble2, localDouble4)));
      return new YawPitch(Mth.wrapDegrees(localFloat), Mth.clamp(Mth.wrapDegrees(localFloat2), -89.5F, 89.5F));
   }

   private static float a() {
      return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
   }
}
