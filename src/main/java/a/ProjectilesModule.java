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
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "Projectiles",
   description = "Renders projectiles",
   category = ModuleCategory.RENDER
)
public class ProjectilesModule extends Module {
   private final ArrowTrajectoryProfile m = new ArrowTrajectoryProfile();
   private final PotionTrajectoryProfile o = new PotionTrajectoryProfile();
   private final BaseProjectileProfile p = new BaseProjectileProfile(Collections.singleton(ThrownEnderpearl.class), new Color(173, 12, 255));
   private final BaseProjectileProfile q = new BaseProjectileProfile(Collections.singleton(ThrownEgg.class), new Color(255, 238, 154));
   private final BaseProjectileProfile r = new BaseProjectileProfile(Collections.singleton(Snowball.class), new Color(255, 255, 255));
   public BooleanValue settingShowArrows = ValueBuilder.create(this, "Show Arrows").defaultValue(true).build().asBoolean();
   public BooleanValue settingShowPearls = ValueBuilder.create(this, "Show Pearls").defaultValue(true).build().asBoolean();
   public BooleanValue settingShowPotions = ValueBuilder.create(this, "Show Potions").defaultValue(false).build().asBoolean();
   public BooleanValue settingShowEggs = ValueBuilder.create(this, "Show Eggs").defaultValue(false).build().asBoolean();
   public BooleanValue settingShowSnowballs = ValueBuilder.create(this, "Show Snowballs").defaultValue(false).build().asBoolean();

   @Subscribe
   public void onRenderExistingProjectiles(RenderWorldEvent paramRenderWorldEvent) {
      for (Entity localEntity : minecraft.level.entitiesForRendering()) {
         if (localEntity instanceof Projectile) {
            ProjectileProfile localProjectileProfile = this.a(localEntity);
            if (localProjectileProfile != null) {
               PoseStack localPoseStack = paramRenderWorldEvent.getPoseStack();
               localPoseStack.pushPose();
               Color localColor = localProjectileProfile.a((Object)localEntity);
               this.a(localPoseStack, localEntity, localProjectileProfile, localColor);
               localPoseStack.popPose();
            }
         }
      }
   }

   @Subscribe
   private void onRenderPredictedPath(RenderWorldEvent paramRenderWorldEvent) {
      ProjectilePath localProjectilePath = this.a(paramRenderWorldEvent.getPartialTick());
      if (localProjectilePath != null) {
         List localList = localProjectilePath.a();
         if (localList.size() >= 2) {
            PoseStack localPoseStack = paramRenderWorldEvent.getPoseStack();
            localPoseStack.pushPose();
            Vec3 localVec3 = (Vec3)localList.get(0);
            this.a(localPoseStack, localList, localVec3);
            Vec3 localVec32 = (Vec3)localList.get(localList.size() - 1);
            this.a(localPoseStack, localVec32, localVec3, localProjectilePath.b, paramRenderWorldEvent.getPartialTick());
            localPoseStack.popPose();
         }
      }
   }

   private void a(PoseStack paramPoseStack, List<Vec3> paramList, Vec3 paramVec3) {
      WorldShapeRenderer.a(paramPoseStack, paramList, paramVec3, 1.0F, 1.0F, 1.0F, 1.0F, 2.0);
   }

   private void a(PoseStack paramPoseStack, Vec3 paramVec3, Vec3 paramVec32, HitResult paramHitResult, float paramFloat) {
      AABB localAABB = new AABB(0.15, 0.15, 0.15, 0.35, 0.35, 0.35);
      float[] localFloatArray = new float[]{1.0F, 1.0F, 1.0F};
      if (paramHitResult != null) {
         if (paramHitResult.getType() == Type.BLOCK) {
            BlockHitResult localBlockHitResult = (BlockHitResult)paramHitResult;
            Direction localDirection = localBlockHitResult.getDirection();
            if (localDirection == Direction.SOUTH) {
               localAABB = new AABB(0.0, 0.0, 0.0, 0.5, 0.5, 0.1);
            } else if (localDirection == Direction.NORTH) {
               localAABB = new AABB(0.0, 0.0, 0.4, 0.5, 0.5, 0.5);
            } else if (localDirection == Direction.EAST) {
               localAABB = new AABB(0.0, 0.0, 0.0, 0.1, 0.5, 0.5);
            } else if (localDirection == Direction.WEST) {
               localAABB = new AABB(0.4, 0.0, 0.0, 0.5, 0.5, 0.5);
            } else if (localDirection == Direction.UP) {
               localFloatArray = new float[]{0.0F, 1.0F, 0.0F};
               localAABB = new AABB(0.0, 0.0, 0.0, 0.5, 0.1, 0.5);
            } else if (localDirection == Direction.DOWN) {
               localAABB = new AABB(0.0, 0.4, 0.0, 0.5, 0.5, 0.5);
            }
         } else if (paramHitResult.getType() == Type.ENTITY) {
            EntityHitResult localEntityHitResult = (EntityHitResult)paramHitResult;
            localFloatArray = new float[]{1.0F, 0.0F, 0.0F};
            Entity localEntity = localEntityHitResult.getEntity();
            double localDouble = localEntity.getX() - localEntity.xo;
            double localDouble2 = localEntity.getY() - localEntity.yo;
            double localDouble3 = localEntity.getZ() - localEntity.zo;
            Vec3 localVec3 = RenderUtils.b();
            AABB localAABB2 = localEntity.getBoundingBox()
               .move(-localVec3.x, -localVec3.y, -localVec3.z)
               .move(-localDouble, -localDouble2, -localDouble3)
               .move((double)paramFloat * localDouble, (double)paramFloat * localDouble2, (double)paramFloat * localDouble3)
               .inflate(0.1);
            WorldShapeRenderer.a(paramPoseStack, localAABB2, localFloatArray[0], localFloatArray[1], localFloatArray[2], 0.5F);
         }
      }

      double localDouble4 = paramVec3.x - paramVec32.x;
      double localDouble5 = paramVec3.y - paramVec32.y;
      double localDouble6 = paramVec3.z - paramVec32.z;
      paramPoseStack.pushPose();
      paramPoseStack.translate(localDouble4 - 0.25, localDouble5 - 0.25, localDouble6 - 0.25);
      WorldShapeRenderer.a(paramPoseStack, localAABB, localFloatArray[0], localFloatArray[1], localFloatArray[2], 0.25F);
      WorldShapeRenderer.b(paramPoseStack, localAABB, localFloatArray[0], localFloatArray[1], localFloatArray[2], 0.75F);
      paramPoseStack.popPose();
   }

   private ProjectilePath a(float paramFloat) {
      LocalPlayer localLocalPlayer = minecraft.player;
      ArrayList localArrayList = new ArrayList();
      ItemStack localItemStack = localLocalPlayer.getMainHandItem();
      Item localItem = localItemStack.getItem();
      if (!localItemStack.isEmpty() && this.b(localItem)) {
         double localDouble = localLocalPlayer.xOld + (localLocalPlayer.getX() - localLocalPlayer.xOld) * (double)paramFloat;
         double localDouble2 = localLocalPlayer.yOld + (localLocalPlayer.getY() - localLocalPlayer.yOld) * (double)paramFloat + (double)localLocalPlayer.getEyeHeight() - 0.1;
         double localDouble3 = localLocalPlayer.zOld + (localLocalPlayer.getZ() - localLocalPlayer.zOld) * (double)paramFloat;
         double localDouble4 = localItem instanceof ProjectileWeaponItem ? 1.0 : 0.4;
         double localDouble5;
         double localDouble6;
         if (RotationManager.g) {
            if (RotationManager.f == null || RotationManager.e == null) {
               return new ProjectilePath(localArrayList, null);
            }

            localDouble5 = Math.toRadians((double)Mth.lerp(paramFloat, RotationManager.f.x, RotationManager.e.x));
            localDouble6 = Math.toRadians((double)Mth.lerp(paramFloat, RotationManager.f.y, RotationManager.e.y));
         } else {
            localDouble5 = Math.toRadians((double)Mth.lerp(paramFloat, localLocalPlayer.yRotO, localLocalPlayer.getYRot()));
            localDouble6 = Math.toRadians((double)Mth.lerp(paramFloat, localLocalPlayer.xRotO, localLocalPlayer.getXRot()));
         }

         double localDouble7 = -Math.sin(localDouble5) * Math.cos(localDouble6) * localDouble4;
         double localDouble8 = -Math.sin(localDouble6) * localDouble4;
         double localDouble9 = Math.cos(localDouble5) * Math.cos(localDouble6) * localDouble4;
         double localDouble10 = Math.sqrt(localDouble7 * localDouble7 + localDouble8 * localDouble8 + localDouble9 * localDouble9);
         localDouble7 /= localDouble10;
         localDouble8 /= localDouble10;
         localDouble9 /= localDouble10;
         if (localItem instanceof ProjectileWeaponItem) {
            float localFloat = (float)(72000 - localLocalPlayer.getUseItemRemainingTicks()) / 20.0F;
            localFloat = (localFloat * localFloat + localFloat * 2.0F) / 3.0F;
            if (localFloat > 1.0F || localFloat <= 0.1F) {
               localFloat = 1.0F;
            }

            localFloat *= 3.0F;
            localDouble7 *= (double)localFloat;
            localDouble8 *= (double)localFloat;
            localDouble9 *= (double)localFloat;
         } else {
            localDouble7 *= 1.5;
            localDouble8 *= 1.5;
            localDouble9 *= 1.5;
         }

         double localDouble11 = this.a(localItem);

         for (int index = 0; index < 1000; index++) {
            Vec3 localVec3 = new Vec3(localDouble, localDouble2, localDouble3);
            Vec3 localVec32 = new Vec3(localDouble + localDouble7, localDouble2 + localDouble8, localDouble3 + localDouble9);
            localArrayList.add(localVec3);
            ClipContext localClipContext = new ClipContext(localVec3, localVec32, Block.COLLIDER, Fluid.NONE, minecraft.player);
            BlockHitResult localBlockHitResult = minecraft.level.clip(localClipContext);
            if (localBlockHitResult.getType() != Type.MISS) {
               return new ProjectilePath(localArrayList, localBlockHitResult);
            }

            Arrow localArrow = new Arrow(minecraft.level, localDouble, localDouble2, localDouble3, ItemStack.EMPTY, null);
            EntityHitResult localEntityHitResult = ProjectileUtil.getEntityHitResult(
               minecraft.level, localArrow, localVec3, localVec32, localArrow.getBoundingBox().expandTowards(new Vec3(localDouble7, localDouble8, localDouble9)).inflate(1.0), candidate -> ProjectilesModule.a(localLocalPlayer, candidate)
            );
            if (localEntityHitResult != null && localEntityHitResult.getType() == Type.ENTITY) {
               return new ProjectilePath(localArrayList, localEntityHitResult);
            }

            localDouble += localDouble7;
            localDouble2 += localDouble8;
            localDouble3 += localDouble9;
            localDouble7 *= 0.99;
            localDouble8 *= 0.99;
            localDouble9 *= 0.99;
            localDouble8 -= localDouble11;
         }

         return new ProjectilePath(localArrayList, null);
      } else {
         return null;
      }
   }

   private double a(Item paramItem) {
      if (paramItem instanceof BowItem || paramItem instanceof CrossbowItem) {
         return 0.05;
      } else if (paramItem instanceof PotionItem) {
         return 0.4;
      } else if (paramItem instanceof FishingRodItem) {
         return 0.15;
      } else {
         return paramItem instanceof TridentItem ? 0.015 : 0.03;
      }
   }

   private boolean b(Item paramItem) {
      return paramItem instanceof BowItem
         || paramItem instanceof CrossbowItem
         || paramItem instanceof SnowballItem
         || paramItem instanceof EggItem
         || paramItem instanceof EnderpearlItem
         || paramItem instanceof SplashPotionItem
         || paramItem instanceof LingeringPotionItem
         || paramItem instanceof FishingRodItem
         || paramItem instanceof TridentItem;
   }

   private void a(PoseStack paramPoseStack, Entity paramEntity, ProjectileProfile paramProjectileProfile, Color paramColor) {
      if (paramEntity != null) {
         LocalPlayer localLocalPlayer = minecraft.player;
         ClientLevel localClientLevel = minecraft.level;
         Color localColor = paramColor != null ? paramColor : paramProjectileProfile.a((Object)paramEntity);
         if (localColor == null) {
            localColor = new Color(255, 255, 255);
         }

         ArrayList localArrayList = new ArrayList();
         double localDouble = paramEntity.getX();
         double localDouble2 = paramEntity.getY();
         double localDouble3 = paramEntity.getZ();
         double localDouble4 = paramEntity.getDeltaMovement().x;
         double localDouble5 = paramEntity.getDeltaMovement().y;
         double localDouble6 = paramEntity.getDeltaMovement().z;
         localArrayList.add(new Vec3(localDouble, localDouble2, localDouble3));

         while (true) {
            float localFloat = paramProjectileProfile.a();
            float localFloat2 = paramProjectileProfile.b();
            AABB localAABB = new AABB(localDouble - (double)localFloat, localDouble2, localDouble3 - (double)localFloat, localDouble + (double)localFloat, localDouble2 + (double)localFloat2, localDouble3 + (double)localFloat);
            Vec3 localVec3 = new Vec3(localDouble, localDouble2, localDouble3);
            Vec3 localVec32 = new Vec3(localDouble + localDouble4, localDouble2 + localDouble5, localDouble3 + localDouble6);
            HitResult localHitResult = ProjectileRaycastUtils.a(localVec3, localVec32, false, paramEntity instanceof Arrow, false, paramEntity);
            if (!localHitResult.getType().equals(Type.MISS)) {
               localVec32 = new Vec3(localHitResult.getLocation().x(), localHitResult.getLocation().y(), localHitResult.getLocation().z());
            }

            List localList = localClientLevel.getEntities(localLocalPlayer, localAABB.contract(localDouble4, localDouble5, localDouble6).expandTowards(1.0, 1.0, 1.0));
            double localDouble7 = 0.0;

            for (Entity localEntity : (Iterable<Entity>)localList) {
               if (localEntity instanceof LivingEntity && !(localEntity instanceof EnderMan) && localEntity.isPickable() && !localEntity.equals(localLocalPlayer)) {
                  AABB localAABB2 = localEntity.getBoundingBox().expandTowards(0.3, 0.3, 0.3);
                  EntityHitResult localEntityHitResult = ProjectileRaycastUtils.a(localAABB2, localVec3, localVec32);
                  if (localEntityHitResult != null) {
                     double localDouble8 = localVec3.distanceTo(localEntityHitResult.getLocation());
                     if (localDouble8 < localDouble7 || localDouble7 == 0.0) {
                        localDouble7 = localDouble8;
                        localHitResult = localEntityHitResult;
                     }
                  }
               }
            }

            localDouble += localDouble4;
            localDouble2 += localDouble5;
            localDouble3 += localDouble6;
            if (!localHitResult.getType().equals(Type.MISS)) {
               localDouble = localHitResult.getLocation().x();
               localDouble2 = localHitResult.getLocation().y();
               localDouble3 = localHitResult.getLocation().z();
               localArrayList.add(new Vec3(localDouble, localDouble2, localDouble3));
               break;
            }

            if (localDouble2 < -128.0) {
               break;
            }

            localDouble4 *= paramEntity.isInWater() ? 0.8 : 0.99;
            double localDouble9 = localDouble5 * (paramEntity.isInWater() ? 0.8 : 0.99);
            localDouble6 *= paramEntity.isInWater() ? 0.8 : 0.99;
            localDouble5 = localDouble9 - (double)paramProjectileProfile.c();
            localArrayList.add(new Vec3(localDouble + localDouble4, localDouble2 + localDouble5, localDouble3 + localDouble6));
         }

         Entity localEntity2 = minecraft.getCameraEntity();
         if (localEntity2 == null) {
            localEntity2 = paramEntity;
         }

         float localFloat3 = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
         double localDouble10 = localEntity2.xOld + (localEntity2.getX() - localEntity2.xOld) * (double)localFloat3;
         double localDouble11 = localEntity2.yOld + (localEntity2.getY() - localEntity2.yOld) * (double)localFloat3;
         double localDouble12 = localEntity2.zOld + (localEntity2.getZ() - localEntity2.zOld) * (double)localFloat3;
         WorldShapeRenderer.a(
            paramPoseStack,
            localArrayList,
            new Vec3(localDouble10, localDouble11 + 1.5, localDouble12),
            (float)localColor.getRed() / 255.0F,
            (float)localColor.getGreen() / 255.0F,
            (float)localColor.getBlue() / 255.0F,
            1.0F,
            2.0
         );
      }
   }

   private ProjectileProfile a(Entity paramEntity) {
      if (paramEntity.onGround()) {
         return null;
      } else if (paramEntity.getX() == paramEntity.xOld && paramEntity.getZ() == paramEntity.zOld) {
         return null;
      } else {
         for (ProjectileProfile localProjectileProfile : this.c()) {
            if (localProjectileProfile.a(paramEntity)) {
               return localProjectileProfile;
            }
         }

         return null;
      }
   }

   private List<ProjectileProfile> c() {
      ArrayList localArrayList = new ArrayList();
      if (this.settingShowArrows.getValue()) {
         localArrayList.add(this.m);
      }

      if (this.settingShowPotions.getValue()) {
         localArrayList.add(this.o);
      }

      if (this.settingShowPearls.getValue()) {
         localArrayList.add(this.p);
      }

      if (this.settingShowEggs.getValue()) {
         localArrayList.add(this.q);
      }

      if (this.settingShowSnowballs.getValue()) {
         localArrayList.add(this.r);
      }

      return localArrayList;
   }

   private static boolean a(Player paramPlayer, Entity paramEntity) {
      return paramEntity != paramPlayer && paramEntity instanceof LivingEntity;
   }
}


