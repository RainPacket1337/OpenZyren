package a;

import java.util.ArrayList;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class d2 {
   private d2() {
   }

   public static o__6f b(d3 var0) {
      return new o__6f(var0.b, var0.c);
   }

   public static d3 b(Player var0, Entity var1, float var2) {
      Vec3 var3 = var0.getEyePosition();
      AABB var4 = var1.getBoundingBox();
      ArrayList var5 = new ArrayList(4);
      Vec3 var6 = p__70.b(var3, var4);
      var5.add(var6);
      var5.add(b(var4));
      var5.add(d(var4));
      var5.add(c(var4));
      Vec3 var7 = var6;
      float var8 = Float.MAX_VALUE;
      boolean var9 = false;
      float var10 = var0.getViewYRot(var2);
      float var11 = var0.getViewXRot(var2);
      double var12 = (double)var0.distanceTo(var1) + 6.0;

      for (Vec3 var15 : (Iterable<Vec3>)var5) {
         float[] var16 = b(var3, var15);
         boolean var17 = p__70.b(var16[0], var16[1], var12, var1);
         float var18 = b(var10, var16[0]);
         float var19 = Math.abs(var11 - var16[1]);
         float var20 = var18 + var19;
         if (var17) {
            if (!var9 || var20 < var8) {
               var9 = true;
               var8 = var20;
               var7 = var15;
            }
         } else if (!var9 && var20 < var8) {
            var8 = var20;
            var7 = var15;
         }
      }

      float[] var21 = b(var3, var7);
      float var22 = b(var21[0], var10);
      float var23 = Math.abs(var21[1] - var11);
      return new d3(var21[0], var21[1], var7, var9, var22, var23);
   }

   private static Vec3 b(AABB var0) {
      double var1 = (var0.minX + var0.maxX) * 0.5;
      double var3 = (var0.minZ + var0.maxZ) * 0.5;
      double var5 = Mth.lerp(0.8, var0.minY, var0.maxY);
      return new Vec3(var1, var5, var3);
   }

   private static Vec3 c(AABB var0) {
      double var1 = (var0.minX + var0.maxX) * 0.5;
      double var3 = (var0.minZ + var0.maxZ) * 0.5;
      double var5 = Mth.lerp(0.15, var0.minY, var0.maxY);
      return new Vec3(var1, var5, var3);
   }

   private static Vec3 d(AABB var0) {
      return var0.getCenter();
   }

   private static float[] b(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      var10 = Mth.wrapDegrees(var10);
      return new float[]{var10, var11};
   }

   private static float b(float var0, float var1) {
      return Math.abs(Mth.wrapDegrees(var0 - var1));
   }
}

