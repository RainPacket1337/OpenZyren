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

   public static boolean visible(Entity var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var0 != null && var1.player != null && var1.level != null) {
         Vec3 var2 = var1.player.getEyePosition();
         AABB var3 = var0.getBoundingBox();
         if (var3.contains(var2)) {
            return true;
         } else {
            Vec3[] var4 = new Vec3[]{
               closest(var2, var3),
               new Vec3((var3.minX + var3.maxX) * 0.5, var3.minY + (var3.maxY - var3.minY) * 0.8, (var3.minZ + var3.maxZ) * 0.5),
               var3.getCenter(),
               new Vec3((var3.minX + var3.maxX) * 0.5, var3.minY + (var3.maxY - var3.minY) * 0.15, (var3.minZ + var3.maxZ) * 0.5)
            };

            for (Vec3 var8 : var4) {
               BlockHitResult var9 = var1.level.clip(new ClipContext(var2, var8, Block.COLLIDER, Fluid.NONE, var1.player));
               if (var9.getType() == Type.MISS) {
                  return true;
               }

               if (var9.getLocation().distanceToSqr(var2) >= var8.distanceToSqr(var2) - 0.05) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private static Vec3 closest(Vec3 var0, AABB var1) {
      return new Vec3(
         Math.max(var1.minX, Math.min(var0.x, var1.maxX)), Math.max(var1.minY, Math.min(var0.y, var1.maxY)), Math.max(var1.minZ, Math.min(var0.z, var1.maxZ))
      );
   }
}
