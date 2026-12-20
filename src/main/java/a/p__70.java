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

public final class p__70 {
   private static final Minecraft b = Minecraft.getInstance();
   public static o__6f c;

   private p__70() {
   }

   public static o__6f b() {
      if (c != null) {
         return c;
      } else {
         return b.player == null ? new o__6f(0.0F, 0.0F) : new o__6f(b.player.getYRot(), b.player.getXRot());
      }
   }

   public static void b(o__6f var0) {
      c = var0;
   }

   public static float b(float var0) {
      var0 %= 360.0F;
      if (var0 >= 180.0F) {
         var0 -= 360.0F;
      }

      if (var0 < -180.0F) {
         var0 += 360.0F;
      }

      return var0;
   }

   public static float b(float var0, float var1) {
      return ((var0 - var1) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public static Vec3 b(Vec3 var0, AABB var1) {
      double var2 = Mth.clamp(var0.x, var1.minX, var1.maxX);
      double var4 = Mth.clamp(var0.y, var1.minY, var1.maxY);
      double var6 = Mth.clamp(var0.z, var1.minZ, var1.maxZ);
      return new Vec3(var2, var4, var6);
   }

   public static Vec3 c(float var0, float var1) {
      float var2 = (float)Math.toRadians((double)(-var0 - 180.0F));
      float var3 = (float)Math.toRadians((double)(-var1));
      float var4 = Mth.cos(var3) * Mth.sin(var2);
      float var5 = Mth.sin(var3);
      float var6 = Mth.cos(var3) * Mth.cos(var2);
      return new Vec3((double)var4, (double)var5, (double)var6).normalize();
   }

   public static o__6f b(Vec3 var0, Vec3 var1, boolean var2) {
      Vec3 var3 = var1.subtract(var0);
      float var4 = Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var3.z, var3.x)) - 90.0F);
      float var5 = Mth.wrapDegrees((float)(-Math.toDegrees(Math.atan2(var3.y, Math.sqrt(var3.x * var3.x + var3.z * var3.z)))));
      float var6 = var4 + (var2 ? (float)ThreadLocalRandom.current().nextGaussian() * 5.0F : 0.0F);
      float var7 = var5 + (var2 ? (float)ThreadLocalRandom.current().nextGaussian() * 2.0F : 0.0F);
      return new o__6f(var6, var7);
   }

   public static o__6f b(Vec3 var0, Vec3 var1) {
      Vec3 var2 = var1.subtract(var0);
      double var3 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      float var5 = (float)(Math.toDegrees(Math.atan2(var2.z, var2.x)) - 90.0);
      float var6 = (float)(-Math.toDegrees(Math.atan2(var2.y, var3)));
      return new o__6f(b(var5), Mth.clamp(var6, -90.0F, 90.0F));
   }

   public static o__6f b(Entity var0, double var1, double var3, float var5, float var6) {
      if (b.player != null && var0 != null) {
         Vec3 var7 = b.player.getEyePosition();
         Vec3 var8 = var0.getEyePosition();
         AABB var9 = var0.getBoundingBox();
         o__6f var10 = b(var7, new Vec3(var8.x, Mth.clamp(var7.y, var9.minY, var9.maxY), var8.z), false);
         return b(var10.b, var10.c, var1, var0) ? var10 : c(var0, var1, var3, var5, var6);
      } else {
         return null;
      }
   }

   public static o__6f c(Entity var0, double var1, double var3, float var5, float var6) {
      AABB var7 = var0.getBoundingBox();
      if (var5 != 0.0F) {
         var7 = var7.move((var0.getX() - var0.xo) * (double)var5, (var0.getY() - var0.yo) * (double)var5, (var0.getZ() - var0.zo) * (double)var5);
      }

      if (b.player == null) {
         return null;
      } else {
         Vec3 var8 = b.player.getEyePosition();
         Vec3 var9 = new Vec3(Mth.clamp(var8.x, var7.minX, var7.maxX), Mth.clamp(var8.y, var7.minY, var7.maxY), Mth.clamp(var8.z, var7.minZ, var7.maxZ));
         o__6f var10 = b(var8, var9, false);
         if (var9.subtract(var8).lengthSqr() <= var3 * var3) {
            return var10;
         } else {
            double var11 = Math.max(var3, var1);
            return b(var10.b, var10.c, var11, var0) ? var10 : null;
         }
      }
   }

   public static o__6f b(Entity var0, double var1) {
      return b(b.player, var0, var1);
   }

   public static o__6f b(Entity var0, Entity var1, double var2) {
      if (b.level != null && var0 != null && var1 != null) {
         Vec3 var4 = var0.getEyePosition();
         AABB var5 = var1.getBoundingBox();
         List var6 = b(var5);
         o__6f var7 = null;
         double var8 = Double.MAX_VALUE;

         for (Vec3 var11 : (Iterable<Vec3>)var6) {
            if (!(var4.distanceTo(var11) > var2) && c(var4, var11)) {
               double var12 = var4.distanceTo(var11);
               if (var12 < var8) {
                  var8 = var12;
                  var7 = o__6f.b(var4, var11);
               }
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   private static List<Vec3> b(AABB var0) {
      ArrayList var1 = new ArrayList();
      Vec3 var2 = var0.getCenter();
      var1.add(var2);
      var1.add(new Vec3(var2.x, var0.maxY, var2.z));
      var1.add(new Vec3(var2.x, var0.minY, var2.z));

      for (double var6 : new double[]{var0.minX, var0.maxX}) {
         for (double var11 : new double[]{var0.minY, var0.maxY}) {
            for (double var16 : new double[]{var0.minZ, var0.maxZ}) {
               var1.add(new Vec3(var6, var11, var16));
            }
         }
      }

      for (int var18 = 0; var18 < 10; var18++) {
         double var19 = var0.minX + Math.random() * (var0.maxX - var0.minX);
         double var20 = var0.minY + Math.random() * (var0.maxY - var0.minY);
         double var21 = var0.minZ + Math.random() * (var0.maxZ - var0.minZ);
         var1.add(new Vec3(var19, var20, var21));
      }

      return var1;
   }

   public static boolean c(Vec3 var0, Vec3 var1) {
      if (b.level != null && b.player != null) {
         BlockHitResult var2 = b.level.clip(new ClipContext(var0, var1, Block.COLLIDER, Fluid.NONE, b.player));
         return var2.getType() == Type.MISS || var2.getLocation().distanceToSqr(var0) >= var0.distanceToSqr(var1) - 0.01;
      } else {
         return false;
      }
   }

   public static boolean b(float var0, float var1, double var2, Entity var4) {
      if (var4 != null && b.player != null && b.level != null) {
         Vec3 var5 = b.player.getEyePosition();
         Vec3 var6 = Vec3.directionFromRotation(var1, var0);
         if (var6.lengthSqr() < 1.0E-12) {
            return false;
         } else {
            Vec3 var7 = var5.add(var6.scale(var2));
            EntityHitResult var8 = ProjectileUtil.getEntityHitResult(
               b.player, var5, var7, var4.getBoundingBox(), var0x -> !var0x.isSpectator() && var0x.isPickable(), var2 * var2
            );
            if (var8 != null && var8.getEntity() == var4) {
               Vec3 var9 = var8.getLocation();
               BlockHitResult var10 = b.level.clip(new ClipContext(var5, var9, Block.COLLIDER, Fluid.NONE, b.player));
               return var10.getType() == Type.MISS || var10.getLocation().distanceToSqr(var5) >= var9.distanceToSqr(var5) - 1.0E-4;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public static double c(AABB var0) {
      if (b.player == null) {
         return Double.MAX_VALUE;
      } else {
         Vec3 var1 = b.player.getEyePosition();
         Vec3 var2 = null;

         for (double var3 = 0.0; var3 <= 1.0; var3 += 0.05) {
            for (double var5 = 0.0; var5 < 1.0; var5 += 0.05) {
               for (double var7 = 0.0; var7 <= 1.0; var7 += 0.05) {
                  Vec3 var9 = new Vec3(
                     var0.minX + (var0.maxX - var0.minX) * var3, var0.minY + (var0.maxY - var0.minY) * var5, var0.minZ + (var0.maxZ - var0.minZ) * var7
                  );
                  if (var2 == null || var1.distanceToSqr(var9) < var1.distanceToSqr(var2)) {
                     var2 = var9;
                  }
               }
            }
         }

         return var2 == null ? Double.MAX_VALUE : var2.distanceTo(var1);
      }
   }
}

