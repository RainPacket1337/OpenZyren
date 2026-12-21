package a;

import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class ProjectileRaycastUtils {
   private static final Minecraft client = Minecraft.getInstance();

   public static HitResult a(float paramFloat, ClientVector2 paramClientVector2) {
      HitResult localHitResult = null;
      Entity localEntity = client.getCameraEntity();
      if (localEntity != null && client.level != null) {
         double localDouble = client.player.blockInteractionRange();
         localHitResult = a(localDouble, paramFloat, true, paramClientVector2.getX(), paramClientVector2.getY());
      }

      return localHitResult;
   }

   public static HitResult a(double paramDouble, float paramFloat, boolean paramBoolean, ClientVector2 paramClientVector2) {
      HitResult localHitResult = null;
      Entity localEntity = client.getCameraEntity();
      if (localEntity != null && client.level != null) {
         localHitResult = a(paramDouble, paramFloat, paramBoolean, paramClientVector2.getX(), paramClientVector2.getY());
      }

      return localHitResult;
   }

   public static HitResult a(float paramFloat, Rotation paramRotation) {
      HitResult localHitResult = null;
      Entity localEntity = client.getCameraEntity();
      if (localEntity != null && client.level != null) {
         double localDouble = client.player.blockInteractionRange();
         localHitResult = a(localDouble, paramFloat, true, paramRotation.d(), paramRotation.e());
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
      Vec3 localVec3 = new Vec3(client.player.getX(), client.player.getY() + 1.62, client.player.getZ());
      Vec3 localVec32 = a(paramFloat3, paramFloat2);
      Vec3 localVec33 = localVec3.add(localVec32.x * paramDouble, localVec32.y * paramDouble, localVec32.z * paramDouble);
      return client.player.level().clip(new ClipContext(localVec3, localVec33, Block.OUTLINE, paramBoolean ? Fluid.ANY : Fluid.NONE, client.player));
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
      return client.level.clip(localClipContext);
   }

   public static EntityHitResult a(AABB paramAABB, Vec3 paramVec3, Vec3 paramVec32) {
      Optional<Vec3> localOptional = paramAABB.clip(paramVec3, paramVec32);
      return localOptional.<EntityHitResult>map(ProjectileRaycastUtils::a).orElse(null);
   }

   private static EntityHitResult a(Vec3 paramVec3) {
      return new EntityHitResult(null, paramVec3);
   }
}

