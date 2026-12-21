package a;

import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class EnderPearlPhysics {
   public static final double a = 1.5;
   public static final double b = 0.03;
   public static final double c = 0.99;

   private EnderPearlPhysics() {
   }

   public static Object[] a(ThrownEnderpearl paramThrownEnderpearl, ClientLevel paramClientLevel) {
      double localDouble = paramThrownEnderpearl.getX();
      double localDouble2 = paramThrownEnderpearl.getY();
      double localDouble3 = paramThrownEnderpearl.getZ();
      double localDouble4 = paramThrownEnderpearl.getDeltaMovement().x;
      double localDouble5 = paramThrownEnderpearl.getDeltaMovement().y;
      double localDouble6 = paramThrownEnderpearl.getDeltaMovement().z;
      List localList = paramClientLevel.getEntities(paramThrownEnderpearl, paramThrownEnderpearl.getBoundingBox().inflate(128.0), candidate -> EnderPearlPhysics.a(paramThrownEnderpearl, candidate));
      int localInt = 0;

      for (int index = 0; index < 1000; index++) {
         Vec3 localVec3 = new Vec3(localDouble, localDouble2, localDouble3);
         Vec3 localVec32 = new Vec3(localDouble + localDouble4, localDouble2 + localDouble5, localDouble3 + localDouble6);
         localInt++;
         HitResult localHitResult = ProjectileRaycastUtils.a(localVec3, localVec32, false, false, false, paramThrownEnderpearl);
         if (localHitResult.getType() != Type.MISS) {
            return new Object[]{localHitResult.getLocation(), localInt};
         }

         for (Entity localEntity : (Iterable<Entity>)localList) {
            EntityHitResult localEntityHitResult = ProjectileRaycastUtils.a(localEntity.getBoundingBox(), localVec3, localVec32);
            if (localEntityHitResult != null) {
               return new Object[]{localEntityHitResult.getLocation(), localInt};
            }
         }

         localDouble += localDouble4;
         localDouble2 += localDouble5;
         localDouble3 += localDouble6;
         localDouble4 *= 0.99;
         localDouble5 *= 0.99;
         localDouble6 *= 0.99;
         localDouble5 -= 0.03;
      }

      return new Object[]{null, localInt};
   }

   public static ClientVector2 a(Vec3 paramVec3, Vec3 paramVec32) {
      double localDouble = paramVec32.x - paramVec3.x;
      double localDouble2 = paramVec32.y - paramVec3.y;
      double localDouble3 = paramVec32.z - paramVec3.z;
      float localFloat = (float)(Math.toDegrees(Math.atan2(localDouble3, localDouble)) - 90.0);
      double localDouble4 = Math.sqrt(localDouble * localDouble + localDouble3 * localDouble3);
      if (localDouble4 == 0.0) {
         return new ClientVector2(localFloat, localDouble2 > 0.0 ? -90.0F : 90.0F);
      } else {
         double localDouble5 = 1.5;
         double localDouble6 = 0.03;
         double localDouble7 = localDouble5 * localDouble5 * localDouble5 * localDouble5 - localDouble6 * (localDouble6 * localDouble4 * localDouble4 + 2.0 * localDouble2 * localDouble5 * localDouble5);
         if (localDouble7 < 0.0) {
            return null;
         } else {
            float localFloat2 = (float)(-Math.toDegrees(Math.atan((localDouble5 * localDouble5 - Math.sqrt(localDouble7)) / (localDouble6 * localDouble4))));
            return new ClientVector2(localFloat, localFloat2);
         }
      }
   }

   public static boolean a(ClientLevel paramClientLevel, Player paramPlayer, Vec3 paramVec3) {
      ClientVector2 localClientVector2 = a(paramPlayer.getEyePosition(), paramVec3);
      if (localClientVector2 == null) {
         return false;
      } else {
         Vec3 localVec3 = paramPlayer.getEyePosition();
         double localDouble = localVec3.x;
         double localDouble2 = localVec3.y;
         double localDouble3 = localVec3.z;
         float localFloat = (float)Math.toRadians((double)(localClientVector2.x + 90.0F));
         float localFloat2 = (float)Math.toRadians((double)(-localClientVector2.y));
         double localDouble4 = Math.cos((double)localFloat) * Math.cos((double)localFloat2) * 1.5;
         double localDouble5 = Math.sin((double)localFloat2) * 1.5;
         double localDouble6 = Math.sin((double)localFloat) * Math.cos((double)localFloat2) * 1.5;

         for (int index = 0; index < 300; index++) {
            Vec3 localVec32 = new Vec3(localDouble, localDouble2, localDouble3);
            Vec3 localVec33 = new Vec3(localDouble + localDouble4, localDouble2 + localDouble5, localDouble3 + localDouble6);
            if (localVec32.distanceToSqr(localVec3) > paramVec3.distanceToSqr(localVec3)) {
               break;
            }

            if (ProjectileRaycastUtils.a(localVec32, localVec33, false, false, false, paramPlayer).getType() != Type.MISS) {
               return false;
            }

            for (Entity localEntity : paramClientLevel.entitiesForRendering()) {
               if (!localEntity.equals(paramPlayer)
                  && localEntity.isPickable()
                  && localEntity instanceof LivingEntity
                  && localEntity.getBoundingBox().inflate(0.3).clip(localVec32, localVec33).isPresent()) {
                  return false;
               }
            }

            localDouble += localDouble4;
            localDouble2 += localDouble5;
            localDouble3 += localDouble6;
            localDouble4 *= 0.99;
            localDouble5 *= 0.99;
            localDouble6 *= 0.99;
            localDouble5 -= 0.03;
         }

         return true;
      }
   }

   private static boolean a(ThrownEnderpearl paramThrownEnderpearl, Entity paramEntity) {
      return paramEntity instanceof LivingEntity && !(paramEntity instanceof EnderMan) && paramEntity != paramThrownEnderpearl.getOwner();
   }
}


