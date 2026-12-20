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

public class dG__6447 {
   private static final Minecraft a = Minecraft.getInstance();

   public static float a(float var0, float var1) {
      return ((var0 - var1) % 360.0F + 540.0F) % 360.0F - 180.0F;
   }

   public static Vec3 a() {
      return b(a.player.getYRot(), a.player.getXRot());
   }

   public static bh__6268 a(float var0, float var1, float var2, float var3) {
      float var4 = (float)((Double)a.options.sensitivity().get() * 0.6F + 0.2F);
      float var5 = var4 * var4 * var4 * 1.2F;
      float var6 = var0 - var2;
      float var7 = var1 - var3;
      float var8 = var6 - var6 % var5;
      float var9 = var7 - var7 % var5;
      float var10 = var2 + var8;
      float var11 = var3 + var9;
      return new bh__6268(var10, var11);
   }

   public static Vec3 b(float var0, float var1) {
      float var2 = Mth.cos(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var3 = Mth.sin(-var0 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = -Mth.cos(-var1 * (float) (Math.PI / 180.0));
      float var5 = Mth.sin(-var1 * (float) (Math.PI / 180.0));
      return new Vec3((double)(var3 * var4), (double)var5, (double)(var2 * var4));
   }

   public static boolean a(AABB var0, Vec3 var1) {
      return var1.x > var0.minX && var1.x < var0.maxX && var1.y > var0.minY && var1.y < var0.maxY && var1.z > var0.minZ && var1.z < var0.maxZ;
   }

   public static cA__6341 a(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F;
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new cA__6341(Mth.wrapDegrees(var10), Mth.wrapDegrees(var11));
   }

   public static cA__6341 a(BlockPos var0, float var1) {
      Vec3 var2 = new Vec3(
         a.player.getX() + a.player.getDeltaMovement().x * (double)var1,
         a.player.getY() + (double)a.player.getEyeHeight() + a.player.getDeltaMovement().y() * (double)var1,
         a.player.getZ() + a.player.getDeltaMovement().z() * (double)var1
      );
      double var3 = (double)var0.getX() - var2.x + 0.5;
      double var5 = (double)var0.getY() - var2.y + 0.5;
      double var7 = (double)var0.getZ() - var2.z + 0.5;
      return a(a(var3), a(var5), a(var7));
   }

   public static cA__6341 a(double var0, double var2, double var4) {
      double var6 = Math.sqrt(var0 * var0 + var4 * var4);
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var0)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var2, var6)));
      return new cA__6341(Mth.wrapDegrees(var8), Mth.wrapDegrees(var9));
   }

   private static double a(double var0) {
      return var0 + cc__6363.a(0.05, 0.08) * (cc__6363.a(0.0, 1.0) * 2.0 - 1.0);
   }

   public static double a(Entity var0, bh__6268 var1) {
      double var2 = Double.MAX_VALUE;
      Iterator var4 = b().iterator();

      while (var4.hasNext()) {
         double var5 = (double)((Float)var4.next()).floatValue();
         Vec3 var7 = new Vec3(a.player.getX(), a.player.getY(), a.player.getZ());
         Vec3 var8 = var7.add(0.0, var5, 0.0);
         var2 = Math.min(var2, a(var0, var8, var1));
      }

      return var2;
   }

   public static double a(Entity var0, Vec3 var1, bh__6268 var2) {
      AABB var3 = b(var0);
      HitResult var4 = a(var3, var2, var1, 6.0);
      if (var4 != null) {
         Vec3 var5 = var4.getLocation();
         return var5.distanceTo(var1);
      } else {
         return 1000.0;
      }
   }

   public static HitResult a(AABB var0, bh__6268 var1, Vec3 var2, double var3) {
      Vec3 var5 = b(var1.a, var1.b);
      Vec3 var6 = var2.add(var5.x * var3, var5.y * var3, var5.z * var3);
      return ProjectileUtil.getEntityHitResult(a.player, var2, var6, var0, dG__6447::e, var3 * var3);
   }

   public static HitResult a(AABB var0, bh__6268 var1, Vec3 var2) {
      return a(var0, var1, var2, 6.0);
   }

   public static bh__6268 b(double var0, double var2, double var4) {
      double var6 = Math.sqrt(var0 * var0 + var4 * var4);
      float var8 = (float)Math.toDegrees(Math.atan2(var4, var0)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var2, var6)));
      return new bh__6268(dM__644d.a(var8), dM__644d.a(var9));
   }

   public static bh__6268 a(Vec3 var0) {
      Vec3 var1 = new Vec3(a.player.getX(), a.player.getY() + (double)a.player.getEyeHeight(), a.player.getZ());
      double var2 = var0.x - var1.x;
      double var4 = var0.y - var1.y;
      double var6 = var0.z - var1.z;
      return b(var2, var4, var6);
   }

   private static boolean a(Vec3 var0, HitResult var1, Entity var2) {
      if (var1.getType() == Type.ENTITY && ((EntityHitResult)var1).getEntity() == var2) {
         Vec3 var3 = var1.getLocation();
         return a(b(var2), var0) || var3.distanceTo(var0) <= 3.0;
      } else {
         return false;
      }
   }

   private static HitResult b(cA__6341 var0) {
      double var1 = a.player.blockInteractionRange();
      HitResult var3 = b5.a(var1, 1.0F, false, var0);
      Vec3 var4 = a.player.getEyePosition(1.0F);
      boolean var5 = false;
      if (var1 > 3.0) {
         var5 = true;
      }

      double var6 = var1 * var1;
      if (var3 != null) {
         var6 = var3.getLocation().distanceToSqr(var4);
      }

      Vec3 var8 = b(var0.d(), var0.e());
      Vec3 var9 = var4.add(var8.x * var1, var8.y * var1, var8.z * var1);
      AABB var10 = a.player.getBoundingBox().expandTowards(var8.scale(var1)).inflate(1.0, 1.0, 1.0);
      EntityHitResult var11 = ProjectileUtil.getEntityHitResult(a.player, var4, var9, var10, dG__6447::d, var6);
      if (var11 != null) {
         Vec3 var12 = var11.getLocation();
         double var13 = var4.distanceToSqr(var12);
         if (var5 && var13 > 9.0) {
            var3 = BlockHitResult.miss(var12, Direction.getApproximateNearest(var8.x, var8.y, var8.z), BlockPos.containing(var12));
         } else if (var13 < var6 || var3 == null) {
            var3 = var11;
         }
      }

      return (HitResult)var3;
   }

   public static Vec3 c(cA__6341 var0) {
      float var1 = (float)Math.cos((double)(-var0.d() * (float) (Math.PI / 180.0) - (float) Math.PI));
      float var2 = (float)Math.sin((double)(-var0.d() * (float) (Math.PI / 180.0) - (float) Math.PI));
      float var3 = (float)(-Math.cos((double)(-var0.e() * (float) (Math.PI / 180.0))));
      float var4 = (float)Math.sin((double)(-var0.e() * (float) (Math.PI / 180.0)));
      return new Vec3((double)(var2 * var3), (double)var4, (double)(var1 * var3));
   }

   public static dH__6448 a(Entity var0) {
      Vec3 var1 = new Vec3(a.player.getX(), a.player.getY(), a.player.getZ());
      Vec3 var2 = var1.add(0.0, (double)a.player.getEyeHeight(), 0.0);
      AABB var3 = b(var0);
      double var4 = var3.minX;
      double var6 = var3.minY;
      double var8 = var3.minZ;
      double var10 = var3.maxX;
      double var12 = var3.maxY;
      double var14 = var3.maxZ;
      double var16 = 0.1;
      LinkedHashSet var18 = new LinkedHashSet();
      var18.add(new Vec3(var4 + var10 / 2.0, var6 + var12 / 2.0, var8 + var14 / 2.0));
      var18.add(a(var2, var3));

      for (double var19 = var4; var19 <= var10; var19 += var16) {
         for (double var21 = var6; var21 <= var12; var21 += var16) {
            var18.add(new Vec3(var19, var21, var8));
            var18.add(new Vec3(var19, var21, var14));
         }
      }

      for (double var25 = var4; var25 <= var10; var25 += var16) {
         for (double var28 = var8; var28 <= var14; var28 += var16) {
            var18.add(new Vec3(var25, var6, var28));
            var18.add(new Vec3(var25, var12, var28));
         }
      }

      for (double var26 = var6; var26 <= var12; var26 += var16) {
         for (double var29 = var8; var29 <= var14; var29 += var16) {
            var18.add(new Vec3(var4, var26, var29));
            var18.add(new Vec3(var10, var26, var29));
         }
      }

      for (Vec3 var20 : (Iterable<Vec3>)var18) {
         cA__6341 var30 = a(var2, var20);
         HitResult var22 = b(var30);
         if (a(var2, var22, var0)) {
            Vec3 var23 = var22.getLocation();
            bh__6268 var24 = cP__6350.d == null ? new bh__6268(a.player.getYRot(), a.player.getXRot()) : cP__6350.d;
            return new dH__6448(var2, var23, var23.distanceTo(var2), a(var30.d(), var30.e(), var24.a, var24.b));
         }
      }

      return new dH__6448(var2, var2, 1000.0, null);
   }

   private static AABB b(Entity var0) {
      return var0.getBoundingBox();
   }

   public static List<Float> b() {
      return List.of(a.player.getEyeHeight());
   }

   public static Vec3 a(Vec3 var0, AABB var1) {
      double var2 = Math.max(var1.minX, Math.min(var0.x, var1.maxX));
      double var4 = Math.max(var1.minY, Math.min(var0.y, var1.maxY));
      double var6 = Math.max(var1.minZ, Math.min(var0.z, var1.maxZ));
      return new Vec3(var2, var4, var6);
   }

   public static bh__6268 c(Entity var0) {
      if (var0 == null) {
         return null;
      } else {
         double var1 = var0.getX() - a.player.getX();
         double var3 = var0.getZ() - a.player.getZ();
         double var5 = var0.getY() + (double)var0.getEyeHeight() - (a.player.getY() + (double)a.player.getEyeHeight());
         return b(var1, var5, var3);
      }
   }

   public static float a(float var0, float var1, float var2) {
      return b(var1, var2, var0);
   }

   public static float b(float var0, float var1, float var2) {
      float var3 = dM__644d.a(var1 - var0);
      if (var3 > var2) {
         var3 = var2;
      }

      if (var3 < -var2) {
         var3 = -var2;
      }

      return var0 + var3;
   }

   public static boolean a(Entity var0, float var1) {
      bh__6268 var2 = c(var0);
      float var3 = Math.abs(a.player.getYRot() % 360.0F - var2.a);
      float var4 = Math.abs(Math.min(var3, 360.0F - var3));
      return var4 <= var1;
   }

   public static float c(float var0, float var1) {
      float var2 = Math.abs(var0 - var1) % 360.0F;
      if (var2 > 180.0F) {
         var2 = 0.0F;
      }

      return var2;
   }

   public static Vec3 c() {
      return new Vec3(a.player.getX(), a.player.getY() + (double)a.player.getEyeHeight(a.player.getPose()), a.player.getZ());
   }

   private static boolean d(Entity var0) {
      return !var0.isSpectator() && var0.isPickable();
   }

   private static boolean e(Entity var0) {
      return !var0.isSpectator() && var0.isPickable();
   }
}


