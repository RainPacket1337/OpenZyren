package a;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.SpectralArrow;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "AntiArrow",
   c = "ZephyrAntiArrow - dodges incoming projectiles",
   d = ModuleCategory.COMBAT
)
public class AntiArrowModule extends Module {
   private static final double m = 2304.0;
   private static final int o = 40;
   private static final double p = 1.5;
   private static final double q = 1.5;
   private static final double r = 0.8;
   private static final double s = 0.01;
   public cl__636c t = cI__6349.a(this, "Pause Near Enemy").a(false).a().c();
   public cm__636d u = cI__6349.a(this, "Enemy Range").a(4.0F).d(0.5F).b(1.0F).c(16.0F).a().d();
   private int v = -1;
   private int w;

   @b
   public void a(cz__637a var1) {
      if (b.player != null && b.level != null) {
         LocalPlayer var2 = b.player;
         if (b.screen == null && !var2.isUsingItem() && !var2.isSpectator() && (!this.t.l() || !this.b(var2))) {
            d6 var3 = this.a(var2);
            if (var3 == null) {
               this.c();
            } else {
               int[] var4 = this.b(var3, var2);
               if (var4 != null) {
                  var1.a((float)var4[0]);
                  var1.b((float)var4[1]);
               }
            }
         } else {
            this.c();
         }
      }
   }

   private void c() {
      this.v = -1;
      this.w = 0;
   }

   private boolean a(Entity var1) {
      return var1 instanceof Arrow || var1 instanceof SpectralArrow || var1 instanceof ThrownTrident;
   }

   private static double a(double var0, double var2, double var4) {
      return var0 * var0 + var2 * var2 + var4 * var4;
   }

   private d6 a(Entity var1, Player var2) {
      if (!(var1.distanceToSqr(var2) > 2304.0) && !var1.noPhysics) {
         Entity var3 = var1 instanceof Projectile var4 ? var4.getOwner() : null;
         if (var3 != null && var3.getId() == var2.getId()) {
            return null;
         } else {
            Vec3 var17 = var1.getDeltaMovement();
            if (a(var17.x, var17.y, var17.z) < 0.01) {
               return null;
            } else {
               Vec3 var5 = new Vec3(var2.getX() - var1.getX(), var2.getEyeY() - var1.getY(), var2.getZ() - var1.getZ());
               if (var17.dot(var5) <= 0.0) {
                  return null;
               } else {
                  Vec3 var6 = var1.position();
                  Vec3 var7 = var2.getDeltaMovement();
                  AABB var8 = var2.getBoundingBox().inflate(1.5);

                  for (int var9 = 0; var9 < 40; var9++) {
                     Vec3 var10 = var6.add(var17);
                     int var11 = Math.min(var9 + 1, 2);
                     AABB var12 = var8.move(var7.x * (double)var11, 0.0, var7.z * (double)var11);
                     Vec3 var13 = (Vec3)var12.clip(var6, var10).orElse(null);
                     Vec3 var14 = this.a(var1, var6, var10);
                     if (var13 != null && (var14 == null || var6.distanceToSqr(var13) < var6.distanceToSqr(var14))) {
                        return new d6(var1, var6, var17, var9);
                     }

                     if (var14 != null) {
                        return null;
                     }

                     var6 = var10;
                     double var15 = var1.isInWater() ? 0.6 : 0.99;
                     var17 = var17.scale(var15);
                     if (!var1.isNoGravity()) {
                        var17 = var17.add(0.0, -0.05, 0.0);
                     }
                  }

                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   private Vec3 a(Entity var1, Vec3 var2, Vec3 var3) {
      BlockHitResult var4 = b.level.clip(new ClipContext(var2, var3, Block.COLLIDER, Fluid.NONE, var1));
      return var4.getType() == Type.MISS ? null : var4.getLocation();
   }

   private d6 a(Player var1) {
      d6 var2 = null;

      for (Entity var4 : b.level.entitiesForRendering()) {
         if (this.a(var4)) {
            d6 var5 = this.a(var4, var1);
            if (var5 != null && (var2 == null || var5.g < var2.g)) {
               var2 = var5;
            }
         }
      }

      return var2;
   }

   private boolean b(Player var1) {
      double var2 = (double)this.u.p();
      double var4 = var2 * var2;

      for (Player var7 : b.level.players()) {
         if (var7 != var1 && var7.isAlive() && !var7.isSpectator() && var1.distanceToSqr(var7) <= var4) {
            return true;
         }
      }

      return false;
   }

   private int a(d6 var1, Player var2) {
      if (var1.d.getId() == this.v && this.w != 0) {
         return this.w;
      } else {
         Vec3 var3 = var1.f;
         double var4 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
         if (var4 < 0.001) {
            return 0;
         } else {
            double var6 = -var3.z / var4;
            double var8 = var3.x / var4;
            Vec3 var10 = var2.getDeltaMovement();
            double var11 = var2.getX() + var10.x * 2.0;
            double var13 = var2.getZ() + var10.z * 2.0;
            double var15 = (var11 - var1.e.x) * var6 + (var13 - var1.e.z) * var8;
            if (Math.abs(var15) < 0.05) {
               var15 = var10.x * var6 + var10.z * var8;
            }

            this.v = var1.d.getId();
            this.w = var15 < 0.0 ? -1 : 1;
            return this.w;
         }
      }
   }

   private int[] a(double var1, double var3, float var5) {
      double var6 = Math.toRadians((double)var5);
      double var8 = -Math.sin(var6) * var1 + Math.cos(var6) * var3;
      double var10 = Math.cos(var6) * var1 + Math.sin(var6) * var3;
      int var12 = Math.abs(var8) < 0.382683 ? 0 : (var8 > 0.0 ? 1 : -1);
      int var13 = Math.abs(var10) < 0.382683 ? 0 : (var10 > 0.0 ? 1 : -1);
      return new int[]{var12, var13};
   }

   private Vec3 a(int var1, int var2, float var3) {
      double var4 = Math.toRadians((double)var3);
      double var6 = -Math.sin(var4) * (double)var1 + Math.cos(var4) * (double)var2;
      double var8 = Math.cos(var4) * (double)var1 + Math.sin(var4) * (double)var2;
      double var10 = Math.sqrt(var6 * var6 + var8 * var8);
      return new Vec3(var6 / var10, 0.0, var8 / var10);
   }

   private boolean a(Player var1, int var2, int var3) {
      if (var2 == 0 && var3 == 0) {
         return false;
      } else {
         Vec3 var4 = this.a(var2, var3, var1.getYRot());
         AABB var5 = var1.getBoundingBox().move(var4.x * 0.8, 0.0, var4.z * 0.8);
         return b.level.noCollision(var1, var5);
      }
   }

   private int[] b(d6 var1, Player var2) {
      Vec3 var3 = var1.f;
      double var4 = var3.x * var3.x + var3.z * var3.z;
      double var6 = Math.sqrt(var4);
      if (var6 < 0.001) {
         return null;
      } else {
         double var8 = var2.getX() - var1.e.x;
         double var10 = var2.getZ() - var1.e.z;
         double var12 = (var8 * var3.x + var10 * var3.z) / var4;
         double var14 = var1.e.x + var3.x * var12;
         double var16 = var1.e.z + var3.z * var12;
         double var18 = Math.sqrt(Math.pow(var2.getX() - var14, 2.0) + Math.pow(var2.getZ() - var16, 2.0));
         if (var18 > 1.5) {
            return null;
         } else {
            int var20 = this.a(var1, var2);
            if (var20 == 0) {
               return null;
            } else {
               double var21 = -var3.z / var6;
               double var23 = var3.x / var6;
               int[] var25 = this.a(var21 * (double)var20, var23 * (double)var20, var2.getYRot());
               if (this.a(var2, var25[0], var25[1])) {
                  return var25;
               } else {
                  int[] var26 = this.a(-var21 * (double)var20, -var23 * (double)var20, var2.getYRot());
                  return this.a(var2, var26[0], var26[1]) ? var26 : null;
               }
            }
         }
      }
   }
}
