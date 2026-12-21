package a;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class ZyWall {
   private ZyWall() {
   }

   public static boolean visible(Entity paramEntity) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (paramEntity != null && localMinecraft.player != null && localMinecraft.level != null) {
         Vec3 localVec3 = localMinecraft.player.getEyePosition();
         AABB localAABB = paramEntity.getBoundingBox();
         if (localAABB.contains(localVec3)) {
            return true;
         } else {
            Vec3[] localVec3Array = new Vec3[]{
               closest(localVec3, localAABB),
               new Vec3((localAABB.minX + localAABB.maxX) * 0.5, localAABB.minY + (localAABB.maxY - localAABB.minY) * 0.8, (localAABB.minZ + localAABB.maxZ) * 0.5),
               localAABB.getCenter(),
               new Vec3((localAABB.minX + localAABB.maxX) * 0.5, localAABB.minY + (localAABB.maxY - localAABB.minY) * 0.15, (localAABB.minZ + localAABB.maxZ) * 0.5)
            };

            for (Vec3 localVec32 : localVec3Array) {
               BlockHitResult localBlockHitResult = localMinecraft.level.clip(new ClipContext(localVec3, localVec32, Block.COLLIDER, Fluid.NONE, localMinecraft.player));
               if (localBlockHitResult.getType() == Type.MISS) {
                  return true;
               }

               if (localBlockHitResult.getLocation().distanceToSqr(localVec3) >= localVec32.distanceToSqr(localVec3) - 0.05) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private static Vec3 closest(Vec3 paramVec3, AABB paramAABB) {
      return new Vec3(
         Math.max(paramAABB.minX, Math.min(paramVec3.x, paramAABB.maxX)), Math.max(paramAABB.minY, Math.min(paramVec3.y, paramAABB.maxY)), Math.max(paramAABB.minZ, Math.min(paramVec3.z, paramAABB.maxZ))
      );
   }
}
