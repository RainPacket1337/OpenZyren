package a;

import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class EntityRaycastUtils {
   public static HitResult a(float paramFloat, Rotation paramRotation) {
      HitResult localHitResult = null;
      Entity localEntity = Minecraft.getInstance().getCameraEntity();
      if (localEntity != null && Minecraft.getInstance().level != null) {
         double localDouble = Minecraft.getInstance().player.blockInteractionRange();
         localHitResult = a(localDouble, paramFloat, true, paramRotation.d(), paramRotation.e());
      }

      return localHitResult;
   }

   public static HitResult a(double paramDouble, float paramFloat, boolean paramBoolean, Rotation paramRotation) {
      HitResult localHitResult = null;
      Entity localEntity = Minecraft.getInstance().getCameraEntity();
      if (localEntity != null && Minecraft.getInstance().level != null) {
         localHitResult = a(paramDouble, paramFloat, paramBoolean, paramRotation.d(), paramRotation.e());
      }

      return localHitResult;
   }

   public static Vec3 a(float paramFloat, float paramFloat2) {
      float localFloat = paramFloat * (float) (Math.PI / 180.0);
      float localFloat2 = -paramFloat2 * (float) (Math.PI / 180.0);
      float localFloat3 = Mth.cos(localFloat2);
      float localFloat4 = Mth.sin(localFloat2);
      float localFloat5 = Mth.cos(localFloat);
      float localFloat6 = Mth.sin(localFloat);
      return new Vec3((double)(localFloat4 * localFloat5), (double)(-localFloat6), (double)(localFloat3 * localFloat5));
   }

   public static HitResult a(double paramDouble, float paramFloat, boolean paramBoolean, float paramFloat2, float paramFloat3) {
      Vec3 localVec3 = new Vec3(Minecraft.getInstance().player.getX(), Minecraft.getInstance().player.getY() + 1.62, Minecraft.getInstance().player.getZ());
      Vec3 localVec32 = a(paramFloat3, paramFloat2);
      Vec3 localVec33 = localVec3.add(localVec32.x * paramDouble, localVec32.y * paramDouble, localVec32.z * paramDouble);
      return Minecraft.getInstance()
         .player
         .level()
         .clip(new ClipContext(localVec3, localVec33, Block.OUTLINE, paramBoolean ? Fluid.ANY : Fluid.NONE, Minecraft.getInstance().player));
   }

   public static HitResult a(Vec3 paramVec3, Vec3 paramVec32, boolean paramBoolean, boolean paramBoolean2, boolean paramBoolean3, Entity paramEntity) {
      Block localBlock;
      if (paramBoolean2) {
         localBlock = Block.COLLIDER;
      } else {
         localBlock = paramBoolean3 ? Block.VISUAL : Block.OUTLINE;
      }

      Fluid localFluid = paramBoolean ? Fluid.ANY : Fluid.NONE;
      ClipContext localClipContext = new ClipContext(paramVec3, paramVec32, localBlock, localFluid, paramEntity);
      return Minecraft.getInstance().level.clip(localClipContext);
   }

   public static EntityHitResult a(AABB paramAABB, Vec3 paramVec3, Vec3 paramVec32) {
      Optional<Vec3> localOptional = paramAABB.clip(paramVec3, paramVec32);
      return localOptional.<EntityHitResult>map(EntityRaycastUtils::a).orElse(null);
   }

   public static HitResult a(Rotation paramRotation, double paramDouble, float paramFloat, Entity paramEntity, Entity paramEntity2, boolean paramBoolean) {
      if (paramEntity != null && Minecraft.getInstance().level != null) {
         float localFloat = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
         Vec3 localVec3 = paramEntity.getEyePosition(localFloat);
         Vec3 localVec32 = RotationUtils.c(paramRotation);
         Vec3 localVec33 = localVec3.add(localVec32.x * paramDouble, localVec32.y * paramDouble, localVec32.z * paramDouble);
         BlockHitResult localBlockHitResult = null;
         double localDouble = paramDouble;
         if (!paramBoolean) {
            localBlockHitResult = Minecraft.getInstance().level.clip(new ClipContext(localVec3, localVec33, Block.OUTLINE, Fluid.NONE, paramEntity));
            localDouble = localBlockHitResult.getType() == Type.BLOCK ? localVec3.distanceTo(localBlockHitResult.getLocation()) : paramDouble;
         }

         double localDouble2 = Math.min(paramDouble, localDouble) + (double)paramFloat;
         AABB localAABB = new AABB(localVec3.x - localDouble2, localVec3.y - localDouble2, localVec3.z - localDouble2, localVec3.x + localDouble2, localVec3.y + localDouble2, localVec3.z + localDouble2);
         List localList = Minecraft.getInstance().level.getEntitiesOfClass(Entity.class, localAABB, candidate -> EntityRaycastUtils.a(paramEntity, paramEntity2, candidate));
         Entity localEntity = null;
         Vec3 localVec34 = null;
         double localDouble3 = Math.min(paramDouble, localDouble);
         localDouble3 *= localDouble3;

         for (Entity localEntity2 : (Iterable<Entity>)localList) {
            AABB localAABB2 = localEntity2.getBoundingBox().inflate((double)paramFloat);
            Optional localOptional = localAABB2.clip(localVec3, localVec33);
            if (localOptional.isPresent()) {
               Vec3 localVec35 = (Vec3)localOptional.get();
               double localDouble4 = localVec3.distanceToSqr(localVec35);
               if (localDouble4 < localDouble3) {
                  boolean localBoolean = true;
                  if (!paramBoolean) {
                     Vec3 localVec36 = localAABB2.getCenter();
                     BlockHitResult localBlockHitResult2 = Minecraft.getInstance().level.clip(new ClipContext(localVec3, localVec36, Block.OUTLINE, Fluid.NONE, paramEntity));
                     if (localBlockHitResult2.getType() == Type.BLOCK && localVec3.distanceToSqr(localBlockHitResult2.getLocation()) <= localDouble4) {
                        localBoolean = false;
                     }
                  }

                  if (localBoolean) {
                     localDouble3 = localDouble4;
                     localEntity = localEntity2;
                     localVec34 = localVec35;
                  }
               }
            }
         }

         if (localEntity != null) {
            return new EntityHitResult(localEntity, localVec34);
         } else {
            return !paramBoolean && localBlockHitResult != null ? localBlockHitResult : Minecraft.getInstance().level.clip(new ClipContext(localVec3, localVec33, Block.OUTLINE, Fluid.NONE, paramEntity));
         }
      } else {
         return null;
      }
   }

   private EntityRaycastUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static boolean a(Entity paramEntity, Entity paramEntity2, Entity paramEntity3) {
      return paramEntity3 != paramEntity && (paramEntity2 == null || paramEntity3 == paramEntity2) && EntitySelector.NO_SPECTATORS.test(paramEntity3) && paramEntity3.isPickable();
   }

   private static EntityHitResult a(Vec3 paramVec3) {
      return new EntityHitResult(null, paramVec3);
   }
}


