package a;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class aa__6161 {
   private aa__6161() {
   }

   public static o__6f a(KillAuraModule var0, Entity var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var1 != null && var2.player != null) {
         d3 var3 = d2.b(var2.player, var1, a());
         if (var3 == null) {
            return null;
         } else {
            o__6f var4 = new o__6f(var3.b, var3.c);
            if (var2.options != null) {
               var4.b(((Double)var2.options.sensitivity().get()).floatValue());
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   public static o__6f b(KillAuraModule var0, Entity var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var1 != null && var2.player != null) {
         d3 var3 = d2.b(var2.player, var1, a());
         if (var3 == null) {
            return null;
         } else {
            double var4 = (double)var0.ah.p();
            if (var0.V.l() && var0.Y.l()) {
               var4 = r__72.b(var4, true, true, var0.ab.p());
            }

            var4 = Math.max(var4, 9.999999999999999E68);
            if (var0.S.l()) {
               var4 = 1.0E150;
            }

            var4 = dS__6453.b(var4, true, var0.S.l(), var0.T.l(), (double)var0.U.p());
            AABB var6 = var1.getBoundingBox();
            Vec3 var7 = var6.getCenter();
            double var8 = (var1.getX() - var1.xo) * 0.65 + (var1.xo - var1.xOld) * 0.35;
            double var10 = (var1.getY() - var1.yo) * 0.65 + (var1.yo - var1.yOld) * 0.35;
            double var12 = (var1.getZ() - var1.zo) * 0.65 + (var1.zo - var1.zOld) * 0.35;
            double var14 = var7.x + var8 * var4;
            double var16 = var7.y + var10 * var4;
            double var18 = var7.z + var12 * var4;
            if (!var0.T.l() && !var0.S.l() && !var0.R.l()) {
               var14 = Mth.clamp(var14, var6.minX + 0.001, var6.maxX - 0.001);
               var16 = Mth.clamp(var16, var6.minY + 0.001, var6.maxY - 0.001);
               var18 = Mth.clamp(var18, var6.minZ + 0.001, var6.maxZ - 0.001);
            } else {
               var14 = dS__6453.c(var14, var6.minX + 0.001, var6.maxX - 0.001, var0.S.l(), var0.T.l(), (double)var0.U.p());
               var16 = dS__6453.c(var16, var6.minY + 0.001, var6.maxY - 0.001, var0.S.l(), var0.T.l(), (double)var0.U.p());
               var18 = dS__6453.c(var18, var6.minZ + 0.001, var6.maxZ - 0.001, var0.S.l(), var0.T.l(), (double)var0.U.p());
            }

            return a(var2.player.getEyePosition(), new Vec3(var14, var16, var18));
         }
      } else {
         return null;
      }
   }

   private static o__6f a(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
      float var11 = (float)(-Math.toDegrees(Math.atan2(var4, var8)));
      return new o__6f(Mth.wrapDegrees(var10), Mth.clamp(Mth.wrapDegrees(var11), -89.5F, 89.5F));
   }

   private static float a() {
      return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
   }
}
