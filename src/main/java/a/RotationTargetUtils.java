package a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class RotationTargetUtils {
   private static final Minecraft client = Minecraft.getInstance();
   public static YawPitch rotation;

   private RotationTargetUtils() {
   }

   public static YawPitch b() {
      if (rotation != null) {
         return rotation;
      } else {
         return client.player == null ? new YawPitch(0.0F, 0.0F) : new YawPitch(client.player.getYRot(), client.player.getXRot());
      }
   }

   public static void setRotation(YawPitch paramYawPitch) {
      rotation = paramYawPitch;
   }

   public static float b(float paramFloat) {
      paramFloat %= 360.0F;
      if (paramFloat >= 180.0F) {
         paramFloat -= 360.0F;
      }

      if (paramFloat < -180.0F) {
         paramFloat += 360.0F;
      }

      return paramFloat;
   }

   public static float b(float paramFloat, float paramFloat2) {
      return ((paramFloat - paramFloat2) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public static Vec3 b(Vec3 paramVec3, AABB paramAABB) {
      double localDouble = Mth.clamp(paramVec3.x, paramAABB.minX, paramAABB.maxX);
      double localDouble2 = Mth.clamp(paramVec3.y, paramAABB.minY, paramAABB.maxY);
      double localDouble3 = Mth.clamp(paramVec3.z, paramAABB.minZ, paramAABB.maxZ);
      return new Vec3(localDouble, localDouble2, localDouble3);
   }

   public static Vec3 c(float paramFloat, float paramFloat2) {
      float localFloat = (float)Math.toRadians((double)(-paramFloat - 180.0F));
      float localFloat2 = (float)Math.toRadians((double)(-paramFloat2));
      float localFloat3 = Mth.cos(localFloat2) * Mth.sin(localFloat);
      float localFloat4 = Mth.sin(localFloat2);
      float localFloat5 = Mth.cos(localFloat2) * Mth.cos(localFloat);
      return new Vec3((double)localFloat3, (double)localFloat4, (double)localFloat5).normalize();
   }

   public static YawPitch b(Vec3 paramVec3, Vec3 paramVec32, boolean paramBoolean) {
      Vec3 localVec3 = paramVec32.subtract(paramVec3);
      float localFloat = Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(localVec3.z, localVec3.x)) - 90.0F);
      float localFloat2 = Mth.wrapDegrees((float)(-Math.toDegrees(Math.atan2(localVec3.y, Math.sqrt(localVec3.x * localVec3.x + localVec3.z * localVec3.z)))));
      float localFloat3 = localFloat + (paramBoolean ? (float)ThreadLocalRandom.current().nextGaussian() * 5.0F : 0.0F);
      float localFloat4 = localFloat2 + (paramBoolean ? (float)ThreadLocalRandom.current().nextGaussian() * 2.0F : 0.0F);
      return new YawPitch(localFloat3, localFloat4);
   }

   public static YawPitch b(Vec3 paramVec3, Vec3 paramVec32) {
      Vec3 localVec3 = paramVec32.subtract(paramVec3);
      double localDouble = Math.sqrt(localVec3.x * localVec3.x + localVec3.z * localVec3.z);
      float localFloat = (float)(Math.toDegrees(Math.atan2(localVec3.z, localVec3.x)) - 90.0);
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(localVec3.y, localDouble)));
      return new YawPitch(b(localFloat), Mth.clamp(localFloat2, -90.0F, 90.0F));
   }

   public static YawPitch b(Entity paramEntity, double paramDouble, double paramDouble2, float paramFloat, float paramFloat2) {
      if (client.player != null && paramEntity != null) {
         Vec3 localVec3 = client.player.getEyePosition();
         Vec3 localVec32 = paramEntity.getEyePosition();
         AABB localAABB = paramEntity.getBoundingBox();
         YawPitch localYawPitch = b(localVec3, new Vec3(localVec32.x, Mth.clamp(localVec3.y, localAABB.minY, localAABB.maxY), localVec32.z), false);
         return b(localYawPitch.b, localYawPitch.c, paramDouble, paramEntity) ? localYawPitch : c(paramEntity, paramDouble, paramDouble2, paramFloat, paramFloat2);
      } else {
         return null;
      }
   }

   public static YawPitch c(Entity paramEntity, double paramDouble, double paramDouble2, float paramFloat, float paramFloat2) {
      AABB localAABB = paramEntity.getBoundingBox();
      if (paramFloat != 0.0F) {
         localAABB = localAABB.move((paramEntity.getX() - paramEntity.xo) * (double)paramFloat, (paramEntity.getY() - paramEntity.yo) * (double)paramFloat, (paramEntity.getZ() - paramEntity.zo) * (double)paramFloat);
      }

      if (client.player == null) {
         return null;
      } else {
         Vec3 localVec3 = client.player.getEyePosition();
         Vec3 localVec32 = new Vec3(Mth.clamp(localVec3.x, localAABB.minX, localAABB.maxX), Mth.clamp(localVec3.y, localAABB.minY, localAABB.maxY), Mth.clamp(localVec3.z, localAABB.minZ, localAABB.maxZ));
         YawPitch localYawPitch = b(localVec3, localVec32, false);
         if (localVec32.subtract(localVec3).lengthSqr() <= paramDouble2 * paramDouble2) {
            return localYawPitch;
         } else {
            double localDouble = Math.max(paramDouble2, paramDouble);
            return b(localYawPitch.b, localYawPitch.c, localDouble, paramEntity) ? localYawPitch : null;
         }
      }
   }

   public static YawPitch b(Entity paramEntity, double paramDouble) {
      return b(client.player, paramEntity, paramDouble);
   }

   public static YawPitch b(Entity paramEntity, Entity paramEntity2, double paramDouble) {
      if (client.level != null && paramEntity != null && paramEntity2 != null) {
         Vec3 localVec3 = paramEntity.getEyePosition();
         AABB localAABB = paramEntity2.getBoundingBox();
         List localList = b(localAABB);
         YawPitch localYawPitch = null;
         double localDouble = Double.MAX_VALUE;

         for (Vec3 localVec32 : (Iterable<Vec3>)localList) {
            if (!(localVec3.distanceTo(localVec32) > paramDouble) && c(localVec3, localVec32)) {
               double localDouble2 = localVec3.distanceTo(localVec32);
               if (localDouble2 < localDouble) {
                  localDouble = localDouble2;
                  localYawPitch = YawPitch.b(localVec3, localVec32);
               }
            }
         }

         return localYawPitch;
      } else {
         return null;
      }
   }

   private static List<Vec3> b(AABB paramAABB) {
      ArrayList localArrayList = new ArrayList();
      Vec3 localVec3 = paramAABB.getCenter();
      localArrayList.add(localVec3);
      localArrayList.add(new Vec3(localVec3.x, paramAABB.maxY, localVec3.z));
      localArrayList.add(new Vec3(localVec3.x, paramAABB.minY, localVec3.z));

      for (double localDouble : new double[]{paramAABB.minX, paramAABB.maxX}) {
         for (double localDouble2 : new double[]{paramAABB.minY, paramAABB.maxY}) {
            for (double localDouble3 : new double[]{paramAABB.minZ, paramAABB.maxZ}) {
               localArrayList.add(new Vec3(localDouble, localDouble2, localDouble3));
            }
         }
      }

      for (int index = 0; index < 10; index++) {
         double localDouble4 = paramAABB.minX + Math.random() * (paramAABB.maxX - paramAABB.minX);
         double localDouble5 = paramAABB.minY + Math.random() * (paramAABB.maxY - paramAABB.minY);
         double localDouble6 = paramAABB.minZ + Math.random() * (paramAABB.maxZ - paramAABB.minZ);
         localArrayList.add(new Vec3(localDouble4, localDouble5, localDouble6));
      }

      return localArrayList;
   }

   public static boolean c(Vec3 paramVec3, Vec3 paramVec32) {
      if (client.level != null && client.player != null) {
         BlockHitResult localBlockHitResult = client.level.clip(new ClipContext(paramVec3, paramVec32, Block.COLLIDER, Fluid.NONE, client.player));
         return localBlockHitResult.getType() == Type.MISS || localBlockHitResult.getLocation().distanceToSqr(paramVec3) >= paramVec3.distanceToSqr(paramVec32) - 0.01;
      } else {
         return false;
      }
   }

   public static boolean b(float paramFloat, float paramFloat2, double paramDouble, Entity paramEntity) {
      if (paramEntity != null && client.player != null && client.level != null) {
         Vec3 localVec3 = client.player.getEyePosition();
         Vec3 localVec32 = Vec3.directionFromRotation(paramFloat2, paramFloat);
         if (localVec32.lengthSqr() < 1.0E-12) {
            return false;
         } else {
            Vec3 localVec33 = localVec3.add(localVec32.scale(paramDouble));
            EntityHitResult localEntityHitResult = ProjectileUtil.getEntityHitResult(
               client.player, localVec3, localVec33, paramEntity.getBoundingBox(), paramEntity2 -> !paramEntity2.isSpectator() && paramEntity2.isPickable(), paramDouble * paramDouble
            );
            if (localEntityHitResult != null && localEntityHitResult.getEntity() == paramEntity) {
               Vec3 localVec34 = localEntityHitResult.getLocation();
               BlockHitResult localBlockHitResult = client.level.clip(new ClipContext(localVec3, localVec34, Block.COLLIDER, Fluid.NONE, client.player));
               return localBlockHitResult.getType() == Type.MISS || localBlockHitResult.getLocation().distanceToSqr(localVec3) >= localVec34.distanceToSqr(localVec3) - 1.0E-4;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public static double c(AABB paramAABB) {
      if (client.player == null) {
         return Double.MAX_VALUE;
      } else {
         Vec3 localVec3 = client.player.getEyePosition();
         Vec3 localVec32 = null;

         for (double index = 0.0; index <= 1.0; index += 0.05) {
            for (double index2 = 0.0; index2 < 1.0; index2 += 0.05) {
               for (double index3 = 0.0; index3 <= 1.0; index3 += 0.05) {
                  Vec3 localVec33 = new Vec3(
                     paramAABB.minX + (paramAABB.maxX - paramAABB.minX) * index, paramAABB.minY + (paramAABB.maxY - paramAABB.minY) * index2, paramAABB.minZ + (paramAABB.maxZ - paramAABB.minZ) * index3
                  );
                  if (localVec32 == null || localVec3.distanceToSqr(localVec33) < localVec3.distanceToSqr(localVec32)) {
                     localVec32 = localVec33;
                  }
               }
            }
         }

         return localVec32 == null ? Double.MAX_VALUE : localVec32.distanceTo(localVec3);
      }
   }
}

