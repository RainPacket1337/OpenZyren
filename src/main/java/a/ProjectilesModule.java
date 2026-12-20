package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.entity.projectile.ThrownEgg;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import tech.naven.c.a.b;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   b = "Projectiles",
   c = "Renders projectiles",
   d = ModuleCategory.RENDER
)
public class ProjectilesModule extends Module {
   private final A m = new A();
   private final B__42 o = new B__42();
   private final z__7a p = new z__7a(Collections.singleton(ThrownEnderpearl.class), new Color(173, 12, 255));
   private final z__7a q = new z__7a(Collections.singleton(ThrownEgg.class), new Color(255, 238, 154));
   private final z__7a r = new z__7a(Collections.singleton(Snowball.class), new Color(255, 255, 255));
   public cl__636c s = cI__6349.a(this, "Show Arrows").a(true).a().c();
   public cl__636c t = cI__6349.a(this, "Show Pearls").a(true).a().c();
   public cl__636c u = cI__6349.a(this, "Show Potions").a(false).a().c();
   public cl__636c v = cI__6349.a(this, "Show Eggs").a(false).a().c();
   public cl__636c w = cI__6349.a(this, "Show Snowballs").a(false).a().c();

   @b
   public void a(bv__6276 var1) {
      for (Entity var3 : b.level.entitiesForRendering()) {
         if (var3 instanceof Projectile) {
            dt__6474 var4 = this.a(var3);
            if (var4 != null) {
               PoseStack var5 = var1.b();
               var5.pushPose();
               Color var6 = var4.a((Object)var3);
               this.a(var5, var3, var4, var6);
               var5.popPose();
            }
         }
      }
   }

   @b
   private void b(bv__6276 var1) {
      dN__644e var2 = this.a(var1.a());
      if (var2 != null) {
         List var3 = var2.a();
         if (var3.size() >= 2) {
            PoseStack var4 = var1.b();
            var4.pushPose();
            Vec3 var5 = (Vec3)var3.get(0);
            this.a(var4, var3, var5);
            Vec3 var6 = (Vec3)var3.get(var3.size() - 1);
            this.a(var4, var6, var5, var2.b, var1.a());
            var4.popPose();
         }
      }
   }

   private void a(PoseStack var1, List<Vec3> var2, Vec3 var3) {
      F__46.a(var1, var2, var3, 1.0F, 1.0F, 1.0F, 1.0F, 2.0);
   }

   private void a(PoseStack var1, Vec3 var2, Vec3 var3, HitResult var4, float var5) {
      AABB var6 = new AABB(0.15, 0.15, 0.15, 0.35, 0.35, 0.35);
      float[] var7 = new float[]{1.0F, 1.0F, 1.0F};
      if (var4 != null) {
         if (var4.getType() == Type.BLOCK) {
            BlockHitResult var8 = (BlockHitResult)var4;
            Direction var9 = var8.getDirection();
            if (var9 == Direction.SOUTH) {
               var6 = new AABB(0.0, 0.0, 0.0, 0.5, 0.5, 0.1);
            } else if (var9 == Direction.NORTH) {
               var6 = new AABB(0.0, 0.0, 0.4, 0.5, 0.5, 0.5);
            } else if (var9 == Direction.EAST) {
               var6 = new AABB(0.0, 0.0, 0.0, 0.1, 0.5, 0.5);
            } else if (var9 == Direction.WEST) {
               var6 = new AABB(0.4, 0.0, 0.0, 0.5, 0.5, 0.5);
            } else if (var9 == Direction.UP) {
               var7 = new float[]{0.0F, 1.0F, 0.0F};
               var6 = new AABB(0.0, 0.0, 0.0, 0.5, 0.1, 0.5);
            } else if (var9 == Direction.DOWN) {
               var6 = new AABB(0.0, 0.4, 0.0, 0.5, 0.5, 0.5);
            }
         } else if (var4.getType() == Type.ENTITY) {
            EntityHitResult var18 = (EntityHitResult)var4;
            var7 = new float[]{1.0F, 0.0F, 0.0F};
            Entity var20 = var18.getEntity();
            double var10 = var20.getX() - var20.xo;
            double var12 = var20.getY() - var20.yo;
            double var14 = var20.getZ() - var20.zo;
            Vec3 var16 = dK__644b.b();
            AABB var17 = var20.getBoundingBox()
               .move(-var16.x, -var16.y, -var16.z)
               .move(-var10, -var12, -var14)
               .move((double)var5 * var10, (double)var5 * var12, (double)var5 * var14)
               .inflate(0.1);
            F__46.a(var1, var17, var7[0], var7[1], var7[2], 0.5F);
         }
      }

      double var19 = var2.x - var3.x;
      double var21 = var2.y - var3.y;
      double var22 = var2.z - var3.z;
      var1.pushPose();
      var1.translate(var19 - 0.25, var21 - 0.25, var22 - 0.25);
      F__46.a(var1, var6, var7[0], var7[1], var7[2], 0.25F);
      F__46.b(var1, var6, var7[0], var7[1], var7[2], 0.75F);
      var1.popPose();
   }

   private dN__644e a(float var1) {
      LocalPlayer var2 = b.player;
      ArrayList var3 = new ArrayList();
      ItemStack var4 = var2.getMainHandItem();
      Item var5 = var4.getItem();
      if (!var4.isEmpty() && this.b(var5)) {
         double var6 = var2.xOld + (var2.getX() - var2.xOld) * (double)var1;
         double var8 = var2.yOld + (var2.getY() - var2.yOld) * (double)var1 + (double)var2.getEyeHeight() - 0.1;
         double var10 = var2.zOld + (var2.getZ() - var2.zOld) * (double)var1;
         double var12 = var5 instanceof ProjectileWeaponItem ? 1.0 : 0.4;
         double var14;
         double var16;
         if (cP__6350.g) {
            if (cP__6350.f == null || cP__6350.e == null) {
               return new dN__644e(var3, null);
            }

            var14 = Math.toRadians((double)Mth.lerp(var1, cP__6350.f.a, cP__6350.e.a));
            var16 = Math.toRadians((double)Mth.lerp(var1, cP__6350.f.b, cP__6350.e.b));
         } else {
            var14 = Math.toRadians((double)Mth.lerp(var1, var2.yRotO, var2.getYRot()));
            var16 = Math.toRadians((double)Mth.lerp(var1, var2.xRotO, var2.getXRot()));
         }

         double var18 = -Math.sin(var14) * Math.cos(var16) * var12;
         double var20 = -Math.sin(var16) * var12;
         double var22 = Math.cos(var14) * Math.cos(var16) * var12;
         double var24 = Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
         var18 /= var24;
         var20 /= var24;
         var22 /= var24;
         if (var5 instanceof ProjectileWeaponItem) {
            float var26 = (float)(72000 - var2.getUseItemRemainingTicks()) / 20.0F;
            var26 = (var26 * var26 + var26 * 2.0F) / 3.0F;
            if (var26 > 1.0F || var26 <= 0.1F) {
               var26 = 1.0F;
            }

            var26 *= 3.0F;
            var18 *= (double)var26;
            var20 *= (double)var26;
            var22 *= (double)var26;
         } else {
            var18 *= 1.5;
            var20 *= 1.5;
            var22 *= 1.5;
         }

         double var44 = this.a(var5);

         for (int var28 = 0; var28 < 1000; var28++) {
            Vec3 var29 = new Vec3(var6, var8, var10);
            Vec3 var30 = new Vec3(var6 + var18, var8 + var20, var10 + var22);
            var3.add(var29);
            ClipContext var31 = new ClipContext(var29, var30, Block.COLLIDER, Fluid.NONE, b.player);
            BlockHitResult var32 = b.level.clip(var31);
            if (var32.getType() != Type.MISS) {
               return new dN__644e(var3, var32);
            }

            Arrow var33 = new Arrow(b.level, var6, var8, var10, ItemStack.EMPTY, null);
            EntityHitResult var34 = ProjectileUtil.getEntityHitResult(
               b.level, var33, var29, var30, var33.getBoundingBox().expandTowards(new Vec3(var18, var20, var22)).inflate(1.0), candidate -> ProjectilesModule.a(var2, candidate)
            );
            if (var34 != null && var34.getType() == Type.ENTITY) {
               return new dN__644e(var3, var34);
            }

            var6 += var18;
            var8 += var20;
            var10 += var22;
            var18 *= 0.99;
            var20 *= 0.99;
            var22 *= 0.99;
            var20 -= var44;
         }

         return new dN__644e(var3, null);
      } else {
         return null;
      }
   }

   private double a(Item var1) {
      if (var1 instanceof BowItem || var1 instanceof CrossbowItem) {
         return 0.05;
      } else if (var1 instanceof PotionItem) {
         return 0.4;
      } else if (var1 instanceof FishingRodItem) {
         return 0.15;
      } else {
         return var1 instanceof TridentItem ? 0.015 : 0.03;
      }
   }

   private boolean b(Item var1) {
      return var1 instanceof BowItem
         || var1 instanceof CrossbowItem
         || var1 instanceof SnowballItem
         || var1 instanceof EggItem
         || var1 instanceof EnderpearlItem
         || var1 instanceof SplashPotionItem
         || var1 instanceof LingeringPotionItem
         || var1 instanceof FishingRodItem
         || var1 instanceof TridentItem;
   }

   private void a(PoseStack var1, Entity var2, dt__6474 var3, Color var4) {
      if (var2 != null) {
         LocalPlayer var5 = b.player;
         ClientLevel var6 = b.level;
         Color var7 = var4 != null ? var4 : var3.a((Object)var2);
         if (var7 == null) {
            var7 = new Color(255, 255, 255);
         }

         ArrayList var8 = new ArrayList();
         double var9 = var2.getX();
         double var11 = var2.getY();
         double var13 = var2.getZ();
         double var15 = var2.getDeltaMovement().x;
         double var17 = var2.getDeltaMovement().y;
         double var19 = var2.getDeltaMovement().z;
         var8.add(new Vec3(var9, var11, var13));

         while (true) {
            float var21 = var3.a();
            float var22 = var3.b();
            AABB var23 = new AABB(var9 - (double)var21, var11, var13 - (double)var21, var9 + (double)var21, var11 + (double)var22, var13 + (double)var21);
            Vec3 var24 = new Vec3(var9, var11, var13);
            Vec3 var25 = new Vec3(var9 + var15, var11 + var17, var13 + var19);
            HitResult var26 = dA__6441.a(var24, var25, false, var2 instanceof Arrow, false, var2);
            if (!var26.getType().equals(Type.MISS)) {
               var25 = new Vec3(var26.getLocation().x(), var26.getLocation().y(), var26.getLocation().z());
            }

            List var27 = var6.getEntities(var5, var23.contract(var15, var17, var19).expandTowards(1.0, 1.0, 1.0));
            double var28 = 0.0;

            for (Entity var31 : (Iterable<Entity>)var27) {
               if (var31 instanceof LivingEntity && !(var31 instanceof EnderMan) && var31.isPickable() && !var31.equals(var5)) {
                  AABB var32 = var31.getBoundingBox().expandTowards(0.3, 0.3, 0.3);
                  EntityHitResult var33 = dA__6441.a(var32, var24, var25);
                  if (var33 != null) {
                     double var34 = var24.distanceTo(var33.getLocation());
                     if (var34 < var28 || var28 == 0.0) {
                        var28 = var34;
                        var26 = var33;
                     }
                  }
               }
            }

            var9 += var15;
            var11 += var17;
            var13 += var19;
            if (!var26.getType().equals(Type.MISS)) {
               var9 = var26.getLocation().x();
               var11 = var26.getLocation().y();
               var13 = var26.getLocation().z();
               var8.add(new Vec3(var9, var11, var13));
               break;
            }

            if (var11 < -128.0) {
               break;
            }

            var15 *= var2.isInWater() ? 0.8 : 0.99;
            double var44 = var17 * (var2.isInWater() ? 0.8 : 0.99);
            var19 *= var2.isInWater() ? 0.8 : 0.99;
            var17 = var44 - (double)var3.c();
            var8.add(new Vec3(var9 + var15, var11 + var17, var13 + var19));
         }

         Entity var39 = b.getCameraEntity();
         if (var39 == null) {
            var39 = var2;
         }

         float var40 = b.getDeltaTracker().getGameTimeDeltaPartialTick(false);
         double var41 = var39.xOld + (var39.getX() - var39.xOld) * (double)var40;
         double var42 = var39.yOld + (var39.getY() - var39.yOld) * (double)var40;
         double var43 = var39.zOld + (var39.getZ() - var39.zOld) * (double)var40;
         F__46.a(
            var1,
            var8,
            new Vec3(var41, var42 + 1.5, var43),
            (float)var7.getRed() / 255.0F,
            (float)var7.getGreen() / 255.0F,
            (float)var7.getBlue() / 255.0F,
            1.0F,
            2.0
         );
      }
   }

   private dt__6474 a(Entity var1) {
      if (var1.onGround()) {
         return null;
      } else if (var1.getX() == var1.xOld && var1.getZ() == var1.zOld) {
         return null;
      } else {
         for (dt__6474 var3 : this.c()) {
            if (var3.a(var1)) {
               return var3;
            }
         }

         return null;
      }
   }

   private List<dt__6474> c() {
      ArrayList var1 = new ArrayList();
      if (this.s.l()) {
         var1.add(this.m);
      }

      if (this.u.l()) {
         var1.add(this.o);
      }

      if (this.t.l()) {
         var1.add(this.p);
      }

      if (this.v.l()) {
         var1.add(this.q);
      }

      if (this.w.l()) {
         var1.add(this.r);
      }

      return var1;
   }

   private static boolean a(Player var0, Entity var1) {
      return var1 != var0 && var1 instanceof LivingEntity;
   }
}


