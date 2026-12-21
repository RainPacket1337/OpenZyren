package a;

import java.util.ArrayList;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class TargetPointUtils {
   private TargetPointUtils() {
   }

   public static YawPitch b(TargetRotationResult paramTargetRotationResult) {
      return new YawPitch(paramTargetRotationResult.b, paramTargetRotationResult.c);
   }

   public static TargetRotationResult b(Player paramPlayer, Entity paramEntity, float paramFloat) {
      Vec3 localVec3 = paramPlayer.getEyePosition();
      AABB localAABB = paramEntity.getBoundingBox();
      ArrayList localArrayList = new ArrayList(4);
      Vec3 localVec32 = RotationTargetUtils.b(localVec3, localAABB);
      localArrayList.add(localVec32);
      localArrayList.add(b(localAABB));
      localArrayList.add(d(localAABB));
      localArrayList.add(c(localAABB));
      Vec3 localVec33 = localVec32;
      float localFloat = Float.MAX_VALUE;
      boolean localBoolean = false;
      float localFloat2 = paramPlayer.getViewYRot(paramFloat);
      float localFloat3 = paramPlayer.getViewXRot(paramFloat);
      double localDouble = (double)paramPlayer.distanceTo(paramEntity) + 6.0;

      for (Vec3 localVec34 : (Iterable<Vec3>)localArrayList) {
         float[] localFloatArray = b(localVec3, localVec34);
         boolean localBoolean2 = RotationTargetUtils.b(localFloatArray[0], localFloatArray[1], localDouble, paramEntity);
         float localFloat4 = b(localFloat2, localFloatArray[0]);
         float localFloat5 = Math.abs(localFloat3 - localFloatArray[1]);
         float localFloat6 = localFloat4 + localFloat5;
         if (localBoolean2) {
            if (!localBoolean || localFloat6 < localFloat) {
               localBoolean = true;
               localFloat = localFloat6;
               localVec33 = localVec34;
            }
         } else if (!localBoolean && localFloat6 < localFloat) {
            localFloat = localFloat6;
            localVec33 = localVec34;
         }
      }

      float[] localFloatArray2 = b(localVec3, localVec33);
      float localFloat7 = b(localFloatArray2[0], localFloat2);
      float localFloat8 = Math.abs(localFloatArray2[1] - localFloat3);
      return new TargetRotationResult(localFloatArray2[0], localFloatArray2[1], localVec33, localBoolean, localFloat7, localFloat8);
   }

   private static Vec3 b(AABB paramAABB) {
      double localDouble = (paramAABB.minX + paramAABB.maxX) * 0.5;
      double localDouble2 = (paramAABB.minZ + paramAABB.maxZ) * 0.5;
      double localDouble3 = Mth.lerp(0.8, paramAABB.minY, paramAABB.maxY);
      return new Vec3(localDouble, localDouble3, localDouble2);
   }

   private static Vec3 c(AABB paramAABB) {
      double localDouble = (paramAABB.minX + paramAABB.maxX) * 0.5;
      double localDouble2 = (paramAABB.minZ + paramAABB.maxZ) * 0.5;
      double localDouble3 = Mth.lerp(0.15, paramAABB.minY, paramAABB.maxY);
      return new Vec3(localDouble, localDouble3, localDouble2);
   }

   private static Vec3 d(AABB paramAABB) {
      return paramAABB.getCenter();
   }

   private static float[] b(Vec3 paramVec3, Vec3 paramVec32) {
      double localDouble = paramVec32.x - paramVec3.x;
      double localDouble2 = paramVec32.y - paramVec3.y;
      double localDouble3 = paramVec32.z - paramVec3.z;
      double localDouble4 = Math.sqrt(localDouble * localDouble + localDouble3 * localDouble3);
      float localFloat = (float)(Math.toDegrees(Math.atan2(localDouble3, localDouble)) - 90.0);
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(localDouble2, localDouble4)));
      localFloat = Mth.wrapDegrees(localFloat);
      return new float[]{localFloat, localFloat2};
   }

   private static float b(float paramFloat, float paramFloat2) {
      return Math.abs(Mth.wrapDegrees(paramFloat - paramFloat2));
   }
}

