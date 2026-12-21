package a;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class RotationUtils {
   private static final Minecraft client = Minecraft.getInstance();

   public static float a(float paramFloat, float paramFloat2) {
      return ((paramFloat - paramFloat2) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public static Vec3 a() {
      return b(client.player.getYRot(), client.player.getXRot());
   }

   public static ClientVector2 a(float paramFloat, float paramFloat2, float paramFloat3, float paramFloat4) {
      float localFloat = (float)((Double)client.options.sensitivity().get() * 0.6F + 0.2F);
      float localFloat2 = localFloat * localFloat * localFloat * 1.2F;
      float localFloat3 = paramFloat - paramFloat3;
      float localFloat4 = paramFloat2 - paramFloat4;
      float localFloat5 = localFloat3 - localFloat3 % localFloat2;
      float localFloat6 = localFloat4 - localFloat4 % localFloat2;
      float localFloat7 = paramFloat3 + localFloat5;
      float localFloat8 = paramFloat4 + localFloat6;
      return new ClientVector2(localFloat7, localFloat8);
   }

   public static Vec3 b(float paramFloat, float paramFloat2) {
      float localFloat = Mth.cos(-paramFloat * (float) (Math.PI / 180.0) - (float) Math.PI);
      float localFloat2 = Mth.sin(-paramFloat * (float) (Math.PI / 180.0) - (float) Math.PI);
      float localFloat3 = -Mth.cos(-paramFloat2 * (float) (Math.PI / 180.0));
      float localFloat4 = Mth.sin(-paramFloat2 * (float) (Math.PI / 180.0));
      return new Vec3((double)(localFloat2 * localFloat3), (double)localFloat4, (double)(localFloat * localFloat3));
   }

   public static boolean a(AABB paramAABB, Vec3 paramVec3) {
      return paramVec3.x > paramAABB.minX && paramVec3.x < paramAABB.maxX && paramVec3.y > paramAABB.minY && paramVec3.y < paramAABB.maxY && paramVec3.z > paramAABB.minZ && paramVec3.z < paramAABB.maxZ;
   }

   public static Rotation a(Vec3 paramVec3, Vec3 paramVec32) {
      double localDouble = paramVec32.x - paramVec3.x;
      double localDouble2 = paramVec32.y - paramVec3.y;
      double localDouble3 = paramVec32.z - paramVec3.z;
      double localDouble4 = Math.sqrt(localDouble * localDouble + localDouble3 * localDouble3);
      float localFloat = (float)Math.toDegrees(Math.atan2(localDouble3, localDouble)) - 90.0F;
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(localDouble2, localDouble4)));
      return new Rotation(Mth.wrapDegrees(localFloat), Mth.wrapDegrees(localFloat2));
   }

   public static Rotation a(BlockPos paramBlockPos, float paramFloat) {
      Vec3 localVec3 = new Vec3(
         client.player.getX() + client.player.getDeltaMovement().x * (double)paramFloat,
         client.player.getY() + (double)client.player.getEyeHeight() + client.player.getDeltaMovement().y() * (double)paramFloat,
         client.player.getZ() + client.player.getDeltaMovement().z() * (double)paramFloat
      );
      double localDouble = (double)paramBlockPos.getX() - localVec3.x + 0.5;
      double localDouble2 = (double)paramBlockPos.getY() - localVec3.y + 0.5;
      double localDouble3 = (double)paramBlockPos.getZ() - localVec3.z + 0.5;
      return a(a(localDouble), a(localDouble2), a(localDouble3));
   }

   public static Rotation a(double paramDouble, double paramDouble2, double paramDouble3) {
      double localDouble = Math.sqrt(paramDouble * paramDouble + paramDouble3 * paramDouble3);
      float localFloat = (float)Math.toDegrees(Math.atan2(paramDouble3, paramDouble)) - 90.0F;
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(paramDouble2, localDouble)));
      return new Rotation(Mth.wrapDegrees(localFloat), Mth.wrapDegrees(localFloat2));
   }

   private static double a(double paramDouble) {
      return paramDouble + MathUtils.a(0.05, 0.08) * (MathUtils.a(0.0, 1.0) * 2.0 - 1.0);
   }

   public static double a(Entity paramEntity, ClientVector2 paramClientVector2) {
      double localDouble = Double.MAX_VALUE;
      Iterator localIterator = b().iterator();

      while (localIterator.hasNext()) {
         double localDouble2 = (double)((Float)localIterator.next()).floatValue();
         Vec3 localVec3 = new Vec3(client.player.getX(), client.player.getY(), client.player.getZ());
         Vec3 localVec32 = localVec3.add(0.0, localDouble2, 0.0);
         localDouble = Math.min(localDouble, a(paramEntity, localVec32, paramClientVector2));
      }

      return localDouble;
   }

   public static double a(Entity paramEntity, Vec3 paramVec3, ClientVector2 paramClientVector2) {
      AABB localAABB = b(paramEntity);
      HitResult localHitResult = a(localAABB, paramClientVector2, paramVec3, 6.0);
      if (localHitResult != null) {
         Vec3 localVec3 = localHitResult.getLocation();
         return localVec3.distanceTo(paramVec3);
      } else {
         return 1000.0;
      }
   }

   public static HitResult a(AABB paramAABB, ClientVector2 paramClientVector2, Vec3 paramVec3, double paramDouble) {
      Vec3 localVec3 = b(paramClientVector2.x, paramClientVector2.y);
      Vec3 localVec32 = paramVec3.add(localVec3.x * paramDouble, localVec3.y * paramDouble, localVec3.z * paramDouble);
      return ProjectileUtil.getEntityHitResult(client.player, paramVec3, localVec32, paramAABB, RotationUtils::e, paramDouble * paramDouble);
   }

   public static HitResult a(AABB paramAABB, ClientVector2 paramClientVector2, Vec3 paramVec3) {
      return a(paramAABB, paramClientVector2, paramVec3, 6.0);
   }

   public static ClientVector2 b(double paramDouble, double paramDouble2, double paramDouble3) {
      double localDouble = Math.sqrt(paramDouble * paramDouble + paramDouble3 * paramDouble3);
      float localFloat = (float)Math.toDegrees(Math.atan2(paramDouble3, paramDouble)) - 90.0F;
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(paramDouble2, localDouble)));
      return new ClientVector2(AngleUtils.a(localFloat), AngleUtils.a(localFloat2));
   }

   public static ClientVector2 a(Vec3 paramVec3) {
      Vec3 localVec3 = new Vec3(client.player.getX(), client.player.getY() + (double)client.player.getEyeHeight(), client.player.getZ());
      double localDouble = paramVec3.x - localVec3.x;
      double localDouble2 = paramVec3.y - localVec3.y;
      double localDouble3 = paramVec3.z - localVec3.z;
      return b(localDouble, localDouble2, localDouble3);
   }

   private static boolean a(Vec3 paramVec3, HitResult paramHitResult, Entity paramEntity) {
      if (paramHitResult.getType() == Type.ENTITY && ((EntityHitResult)paramHitResult).getEntity() == paramEntity) {
         Vec3 localVec3 = paramHitResult.getLocation();
         return a(b(paramEntity), paramVec3) || localVec3.distanceTo(paramVec3) <= 3.0;
      } else {
         return false;
      }
   }

   private static HitResult b(Rotation paramRotation) {
      double localDouble = client.player.blockInteractionRange();
      HitResult localHitResult = EntityRaycastUtils.a(localDouble, 1.0F, false, paramRotation);
      Vec3 localVec3 = client.player.getEyePosition(1.0F);
      boolean localBoolean = false;
      if (localDouble > 3.0) {
         localBoolean = true;
      }

      double localDouble2 = localDouble * localDouble;
      if (localHitResult != null) {
         localDouble2 = localHitResult.getLocation().distanceToSqr(localVec3);
      }

      Vec3 localVec32 = b(paramRotation.d(), paramRotation.e());
      Vec3 localVec33 = localVec3.add(localVec32.x * localDouble, localVec32.y * localDouble, localVec32.z * localDouble);
      AABB localAABB = client.player.getBoundingBox().expandTowards(localVec32.scale(localDouble)).inflate(1.0, 1.0, 1.0);
      EntityHitResult localEntityHitResult = ProjectileUtil.getEntityHitResult(client.player, localVec3, localVec33, localAABB, RotationUtils::d, localDouble2);
      if (localEntityHitResult != null) {
         Vec3 localVec34 = localEntityHitResult.getLocation();
         double localDouble3 = localVec3.distanceToSqr(localVec34);
         if (localBoolean && localDouble3 > 9.0) {
            localHitResult = BlockHitResult.miss(localVec34, Direction.getApproximateNearest(localVec32.x, localVec32.y, localVec32.z), BlockPos.containing(localVec34));
         } else if (localDouble3 < localDouble2 || localHitResult == null) {
            localHitResult = localEntityHitResult;
         }
      }

      return (HitResult)localHitResult;
   }

   public static Vec3 c(Rotation paramRotation) {
      float localFloat = (float)Math.cos((double)(-paramRotation.d() * (float) (Math.PI / 180.0) - (float) Math.PI));
      float localFloat2 = (float)Math.sin((double)(-paramRotation.d() * (float) (Math.PI / 180.0) - (float) Math.PI));
      float localFloat3 = (float)(-Math.cos((double)(-paramRotation.e() * (float) (Math.PI / 180.0))));
      float localFloat4 = (float)Math.sin((double)(-paramRotation.e() * (float) (Math.PI / 180.0)));
      return new Vec3((double)(localFloat2 * localFloat3), (double)localFloat4, (double)(localFloat * localFloat3));
   }

   public static RotationData a(Entity paramEntity) {
      Vec3 localVec3 = new Vec3(client.player.getX(), client.player.getY(), client.player.getZ());
      Vec3 localVec32 = localVec3.add(0.0, (double)client.player.getEyeHeight(), 0.0);
      AABB localAABB = b(paramEntity);
      double localDouble = localAABB.minX;
      double localDouble2 = localAABB.minY;
      double localDouble3 = localAABB.minZ;
      double localDouble4 = localAABB.maxX;
      double localDouble5 = localAABB.maxY;
      double localDouble6 = localAABB.maxZ;
      double localDouble7 = 0.1;
      LinkedHashSet localLinkedHashSet = new LinkedHashSet();
      localLinkedHashSet.add(new Vec3(localDouble + localDouble4 / 2.0, localDouble2 + localDouble5 / 2.0, localDouble3 + localDouble6 / 2.0));
      localLinkedHashSet.add(a(localVec32, localAABB));

      for (double index = localDouble; index <= localDouble4; index += localDouble7) {
         for (double index2 = localDouble2; index2 <= localDouble5; index2 += localDouble7) {
            localLinkedHashSet.add(new Vec3(index, index2, localDouble3));
            localLinkedHashSet.add(new Vec3(index, index2, localDouble6));
         }
      }

      for (double index3 = localDouble; index3 <= localDouble4; index3 += localDouble7) {
         for (double index4 = localDouble3; index4 <= localDouble6; index4 += localDouble7) {
            localLinkedHashSet.add(new Vec3(index3, localDouble2, index4));
            localLinkedHashSet.add(new Vec3(index3, localDouble5, index4));
         }
      }

      for (double index5 = localDouble2; index5 <= localDouble5; index5 += localDouble7) {
         for (double index6 = localDouble3; index6 <= localDouble6; index6 += localDouble7) {
            localLinkedHashSet.add(new Vec3(localDouble, index5, index6));
            localLinkedHashSet.add(new Vec3(localDouble4, index5, index6));
         }
      }

      for (Vec3 localVec33 : (Iterable<Vec3>)localLinkedHashSet) {
         Rotation localRotation = a(localVec32, localVec33);
         HitResult localHitResult = b(localRotation);
         if (a(localVec32, localHitResult, paramEntity)) {
            Vec3 localVec34 = localHitResult.getLocation();
            ClientVector2 localClientVector2 = RotationManager.d == null ? new ClientVector2(client.player.getYRot(), client.player.getXRot()) : RotationManager.d;
            return new RotationData(localVec32, localVec34, localVec34.distanceTo(localVec32), a(localRotation.d(), localRotation.e(), localClientVector2.x, localClientVector2.y));
         }
      }

      return new RotationData(localVec32, localVec32, 1000.0, null);
   }

   private static AABB b(Entity paramEntity) {
      return paramEntity.getBoundingBox();
   }

   public static List<Float> b() {
      return List.of(client.player.getEyeHeight());
   }

   public static Vec3 a(Vec3 paramVec3, AABB paramAABB) {
      double localDouble = Math.max(paramAABB.minX, Math.min(paramVec3.x, paramAABB.maxX));
      double localDouble2 = Math.max(paramAABB.minY, Math.min(paramVec3.y, paramAABB.maxY));
      double localDouble3 = Math.max(paramAABB.minZ, Math.min(paramVec3.z, paramAABB.maxZ));
      return new Vec3(localDouble, localDouble2, localDouble3);
   }

   public static ClientVector2 c(Entity paramEntity) {
      if (paramEntity == null) {
         return null;
      } else {
         double localDouble = paramEntity.getX() - client.player.getX();
         double localDouble2 = paramEntity.getZ() - client.player.getZ();
         double localDouble3 = paramEntity.getY() + (double)paramEntity.getEyeHeight() - (client.player.getY() + (double)client.player.getEyeHeight());
         return b(localDouble, localDouble3, localDouble2);
      }
   }

   public static float a(float paramFloat, float paramFloat2, float paramFloat3) {
      return b(paramFloat2, paramFloat3, paramFloat);
   }

   public static float b(float paramFloat, float paramFloat2, float paramFloat3) {
      float localFloat = AngleUtils.a(paramFloat2 - paramFloat);
      if (localFloat > paramFloat3) {
         localFloat = paramFloat3;
      }

      if (localFloat < -paramFloat3) {
         localFloat = -paramFloat3;
      }

      return paramFloat + localFloat;
   }

   public static boolean a(Entity paramEntity, float paramFloat) {
      ClientVector2 localClientVector2 = c(paramEntity);
      float localFloat = Math.abs(client.player.getYRot() % 360.0F - localClientVector2.x);
      float localFloat2 = Math.abs(Math.min(localFloat, 360.0F - localFloat));
      return localFloat2 <= paramFloat;
   }

   public static float c(float paramFloat, float paramFloat2) {
      float localFloat = Math.abs(paramFloat - paramFloat2) % 360.0F;
      if (localFloat > 180.0F) {
         localFloat = 0.0F;
      }

      return localFloat;
   }

   public static Vec3 c() {
      return new Vec3(client.player.getX(), client.player.getY() + (double)client.player.getEyeHeight(client.player.getPose()), client.player.getZ());
   }

   private static boolean d(Entity paramEntity) {
      return !paramEntity.isSpectator() && paramEntity.isPickable();
   }

   private static boolean e(Entity paramEntity) {
      return !paramEntity.isSpectator() && paramEntity.isPickable();
   }
}


