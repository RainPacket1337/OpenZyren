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

public class ce__6365 {
   public static final double a = 1.5;
   public static final double b = 0.03;
   public static final double c = 0.99;

   private ce__6365() {
   }

   public static Object[] a(ThrownEnderpearl var0, ClientLevel var1) {
      double var2 = var0.getX();
      double var4 = var0.getY();
      double var6 = var0.getZ();
      double var8 = var0.getDeltaMovement().x;
      double var10 = var0.getDeltaMovement().y;
      double var12 = var0.getDeltaMovement().z;
      List var14 = var1.getEntities(var0, var0.getBoundingBox().inflate(128.0), candidate -> ce__6365.a(var0, candidate));
      int var15 = 0;

      for (int var16 = 0; var16 < 1000; var16++) {
         Vec3 var17 = new Vec3(var2, var4, var6);
         Vec3 var18 = new Vec3(var2 + var8, var4 + var10, var6 + var12);
         var15++;
         HitResult var19 = dA__6441.a(var17, var18, false, false, false, var0);
         if (var19.getType() != Type.MISS) {
            return new Object[]{var19.getLocation(), var15};
         }

         for (Entity var21 : (Iterable<Entity>)var14) {
            EntityHitResult var22 = dA__6441.a(var21.getBoundingBox(), var17, var18);
            if (var22 != null) {
               return new Object[]{var22.getLocation(), var15};
            }
         }

         var2 += var8;
         var4 += var10;
         var6 += var12;
         var8 *= 0.99;
         var10 *= 0.99;
         var12 *= 0.99;
         var10 -= 0.03;
      }

      return new Object[]{null, var15};
   }

   public static bh__6268 a(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      float var8 = (float)(Math.toDegrees(Math.atan2(var6, var2)) - 90.0);
      double var9 = Math.sqrt(var2 * var2 + var6 * var6);
      if (var9 == 0.0) {
         return new bh__6268(var8, var4 > 0.0 ? -90.0F : 90.0F);
      } else {
         double var11 = 1.5;
         double var13 = 0.03;
         double var15 = var11 * var11 * var11 * var11 - var13 * (var13 * var9 * var9 + 2.0 * var4 * var11 * var11);
         if (var15 < 0.0) {
            return null;
         } else {
            float var17 = (float)(-Math.toDegrees(Math.atan((var11 * var11 - Math.sqrt(var15)) / (var13 * var9))));
            return new bh__6268(var8, var17);
         }
      }
   }

   public static boolean a(ClientLevel var0, Player var1, Vec3 var2) {
      bh__6268 var3 = a(var1.getEyePosition(), var2);
      if (var3 == null) {
         return false;
      } else {
         Vec3 var4 = var1.getEyePosition();
         double var5 = var4.x;
         double var7 = var4.y;
         double var9 = var4.z;
         float var11 = (float)Math.toRadians((double)(var3.a + 90.0F));
         float var12 = (float)Math.toRadians((double)(-var3.b));
         double var13 = Math.cos((double)var11) * Math.cos((double)var12) * 1.5;
         double var15 = Math.sin((double)var12) * 1.5;
         double var17 = Math.sin((double)var11) * Math.cos((double)var12) * 1.5;

         for (int var19 = 0; var19 < 300; var19++) {
            Vec3 var20 = new Vec3(var5, var7, var9);
            Vec3 var21 = new Vec3(var5 + var13, var7 + var15, var9 + var17);
            if (var20.distanceToSqr(var4) > var2.distanceToSqr(var4)) {
               break;
            }

            if (dA__6441.a(var20, var21, false, false, false, var1).getType() != Type.MISS) {
               return false;
            }

            for (Entity var23 : var0.entitiesForRendering()) {
               if (!var23.equals(var1)
                  && var23.isPickable()
                  && var23 instanceof LivingEntity
                  && var23.getBoundingBox().inflate(0.3).clip(var20, var21).isPresent()) {
                  return false;
               }
            }

            var5 += var13;
            var7 += var15;
            var9 += var17;
            var13 *= 0.99;
            var15 *= 0.99;
            var17 *= 0.99;
            var15 -= 0.03;
         }

         return true;
      }
   }

   private static boolean a(ThrownEnderpearl var0, Entity var1) {
      return var1 instanceof LivingEntity && !(var1 instanceof EnderMan) && var1 != var0.getOwner();
   }
}


