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

public final class b5 {
   public static HitResult a(float var0, cA__6341 var1) {
      HitResult var2 = null;
      Entity var3 = Minecraft.getInstance().getCameraEntity();
      if (var3 != null && Minecraft.getInstance().level != null) {
         double var4 = Minecraft.getInstance().player.blockInteractionRange();
         var2 = a(var4, var0, true, var1.d(), var1.e());
      }

      return var2;
   }

   public static HitResult a(double var0, float var2, boolean var3, cA__6341 var4) {
      HitResult var5 = null;
      Entity var6 = Minecraft.getInstance().getCameraEntity();
      if (var6 != null && Minecraft.getInstance().level != null) {
         var5 = a(var0, var2, var3, var4.d(), var4.e());
      }

      return var5;
   }

   public static Vec3 a(float var0, float var1) {
      float var2 = var0 * (float) (Math.PI / 180.0);
      float var3 = -var1 * (float) (Math.PI / 180.0);
      float var4 = Mth.cos(var3);
      float var5 = Mth.sin(var3);
      float var6 = Mth.cos(var2);
      float var7 = Mth.sin(var2);
      return new Vec3((double)(var5 * var6), (double)(-var7), (double)(var4 * var6));
   }

   public static HitResult a(double var0, float var2, boolean var3, float var4, float var5) {
      Vec3 var6 = new Vec3(Minecraft.getInstance().player.getX(), Minecraft.getInstance().player.getY() + 1.62, Minecraft.getInstance().player.getZ());
      Vec3 var7 = a(var5, var4);
      Vec3 var8 = var6.add(var7.x * var0, var7.y * var0, var7.z * var0);
      return Minecraft.getInstance()
         .player
         .level()
         .clip(new ClipContext(var6, var8, Block.OUTLINE, var3 ? Fluid.ANY : Fluid.NONE, Minecraft.getInstance().player));
   }

   public static HitResult a(Vec3 var0, Vec3 var1, boolean var2, boolean var3, boolean var4, Entity var5) {
      Block var6;
      if (var3) {
         var6 = Block.COLLIDER;
      } else {
         var6 = var4 ? Block.VISUAL : Block.OUTLINE;
      }

      Fluid var7 = var2 ? Fluid.ANY : Fluid.NONE;
      ClipContext var8 = new ClipContext(var0, var1, var6, var7, var5);
      return Minecraft.getInstance().level.clip(var8);
   }

   public static EntityHitResult a(AABB var0, Vec3 var1, Vec3 var2) {
      Optional<Vec3> var3 = var0.clip(var1, var2);
      return var3.<EntityHitResult>map(b5::a).orElse(null);
   }

   public static HitResult a(cA__6341 var0, double var1, float var3, Entity var4, Entity var5, boolean var6) {
      if (var4 != null && Minecraft.getInstance().level != null) {
         float var7 = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
         Vec3 var8 = var4.getEyePosition(var7);
         Vec3 var9 = dG__6447.c(var0);
         Vec3 var10 = var8.add(var9.x * var1, var9.y * var1, var9.z * var1);
         BlockHitResult var11 = null;
         double var12 = var1;
         if (!var6) {
            var11 = Minecraft.getInstance().level.clip(new ClipContext(var8, var10, Block.OUTLINE, Fluid.NONE, var4));
            var12 = var11.getType() == Type.BLOCK ? var8.distanceTo(var11.getLocation()) : var1;
         }

         double var14 = Math.min(var1, var12) + (double)var3;
         AABB var16 = new AABB(var8.x - var14, var8.y - var14, var8.z - var14, var8.x + var14, var8.y + var14, var8.z + var14);
         List var17 = Minecraft.getInstance().level.getEntitiesOfClass(Entity.class, var16, candidate -> b5.a(var4, var5, candidate));
         Entity var18 = null;
         Vec3 var19 = null;
         double var20 = Math.min(var1, var12);
         var20 *= var20;

         for (Entity var23 : (Iterable<Entity>)var17) {
            AABB var24 = var23.getBoundingBox().inflate((double)var3);
            Optional var25 = var24.clip(var8, var10);
            if (var25.isPresent()) {
               Vec3 var26 = (Vec3)var25.get();
               double var27 = var8.distanceToSqr(var26);
               if (var27 < var20) {
                  boolean var29 = true;
                  if (!var6) {
                     Vec3 var30 = var24.getCenter();
                     BlockHitResult var31 = Minecraft.getInstance().level.clip(new ClipContext(var8, var30, Block.OUTLINE, Fluid.NONE, var4));
                     if (var31.getType() == Type.BLOCK && var8.distanceToSqr(var31.getLocation()) <= var27) {
                        var29 = false;
                     }
                  }

                  if (var29) {
                     var20 = var27;
                     var18 = var23;
                     var19 = var26;
                  }
               }
            }
         }

         if (var18 != null) {
            return new EntityHitResult(var18, var19);
         } else {
            return !var6 && var11 != null ? var11 : Minecraft.getInstance().level.clip(new ClipContext(var8, var10, Block.OUTLINE, Fluid.NONE, var4));
         }
      } else {
         return null;
      }
   }

   private b5() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static boolean a(Entity var0, Entity var1, Entity var2) {
      return var2 != var0 && (var1 == null || var2 == var1) && EntitySelector.NO_SPECTATORS.test(var2) && var2.isPickable();
   }

   private static EntityHitResult a(Vec3 var0) {
      return new EntityHitResult(null, var0);
   }
}


