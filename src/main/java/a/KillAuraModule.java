package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.AbstractGolem;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector4f;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "KillAura",
   description = "Automatically attacks entities.(Another Kill Aura)",
   category = ModuleCategory.COMBAT
)
public class KillAuraModule extends Module {
   public static KillAuraModule m;
   public static Entity o;
   public static Entity p;
   public static List<Entity> q = new ArrayList<>();
   public static Entity r;
   public static Entity s;
   public static List<Entity> t = new ArrayList<>();
   public static ClientVector2 screenPosition;
   public final BooleanValue v = ValueBuilder.create(this, "Attack Player").defaultValue(true).build().asBoolean();
   public final BooleanValue w = ValueBuilder.create(this, "Attack Invisible").defaultValue(false).build().asBoolean();
   public final BooleanValue x = ValueBuilder.create(this, "Attack Animals").defaultValue(false).build().asBoolean();
   public final BooleanValue y = ValueBuilder.create(this, "Attack Mobs").defaultValue(false).build().asBoolean();
   public final BooleanValue z = ValueBuilder.create(this, "Multi Attack").defaultValue(false).build().asBoolean();
   public final BooleanValue settingInfSwitch = ValueBuilder.create(this, "Inf Switch").defaultValue(false).build().asBoolean();
   public final BooleanValue settingPreferBaby = ValueBuilder.create(this, "Prefer Baby").defaultValue(false).build().asBoolean();
   public final BooleanValue settingTargetHUD = ValueBuilder.create(this, "Target HUD").defaultValue(false).build().asBoolean();
   public final BooleanValue settingSprintSync = ValueBuilder.create(this, "Sprint Sync").defaultValue(false).build().asBoolean();
   public final BooleanValue settingTargetESP = ValueBuilder.create(this, "Target ESP").defaultValue(false).build().asBoolean();
   public final BooleanValue settingNoUseItem = ValueBuilder.create(this, "No Use Item").defaultValue(false).build().asBoolean();
   public final BooleanValue settingAboveTarget = ValueBuilder.create(this, "Above Target").defaultValue(false).build().asBoolean();
   public final FloatValue settingAimRange = ValueBuilder.create(this, "Aim Range").defaultValue(6.0F).increment(0.1F).minimum(1.0F).maximum(6.0F).build().asFloat();
   public final FloatValue settingAPS = ValueBuilder.create(this, "APS").defaultValue(10.0F).increment(3.0F).minimum(3.0F).maximum(20.0F).build().asFloat();
   public final FloatValue settingSwitchAttackTimes = ValueBuilder.create(this, "Switch Attack Times").defaultValue(10.0F).increment(1.0F).minimum(1.0F).maximum(20.0F).build().asFloat();
   public final FloatValue settingSwitchSize = ValueBuilder.create(this, "Switch Size").defaultValue(1.0F).increment(1.0F).minimum(1.0F).maximum(5.0F).visibleWhen(() -> !this.settingInfSwitch.getValue()).build().asFloat();
   public final FloatValue settingSwitchDelay = ValueBuilder.create(this, "Switch Delay").defaultValue(1.0F).increment(1.0F).minimum(1.0F).maximum(10.0F).build().asFloat();
   public final FloatValue settingFOV = ValueBuilder.create(this, "FOV").defaultValue(360.0F).increment(1.0F).minimum(10.0F).maximum(360.0F).build().asFloat();
   public final FloatValue settingHurtTime = ValueBuilder.create(this, "Hurt Time").defaultValue(10.0F).increment(1.0F).minimum(0.0F).maximum(10.0F).build().asFloat();
   public final ModeValue settingRotations = ValueBuilder.create(this, "Rotations").modes("Smooth", "Snap", "Smart", "Bite+").defaultValue(0).build().asMode();
   public final ModeValue settingSort = ValueBuilder.create(this, "Sort").modes("Distance", "FOV", "Health", "None").defaultValue(0).build().asMode();
   public final ModeValue settingAttackMode = ValueBuilder.create(this, "Attack Mode").modes("Single", "Switch", "Multi", "None").defaultValue(0).build().asMode();
   public final BooleanValue settingBiteMax = ValueBuilder.create(this, "Bite Max").defaultValue(false).build().asBoolean();
   public final BooleanValue settingBiteBoost = ValueBuilder.create(this, "Bite Boost").defaultValue(false).build().asBoolean();
   public final BooleanValue settingHvHBiteBoost = ValueBuilder.create(this, "HvHBite Boost").defaultValue(true).build().asBoolean();
   public final FloatValue settingBiteBoostMultiplier = ValueBuilder.create(this, "Bite Boost Multiplier").defaultValue(1.21F).increment(0.01F).minimum(1.21F).maximum(1.5F).build().asFloat();
   public final BooleanValue settingTurnMatrix = ValueBuilder.create(this, "Turn Matrix").defaultValue(true).build().asBoolean();
   public final BooleanValue settingFullTurn = ValueBuilder.create(this, "Full Turn").defaultValue(true).build().asBoolean();
   public final BooleanValue settingAnglePriority = ValueBuilder.create(this, "Angle Priority").defaultValue(true).build().asBoolean();
   public final BooleanValue settingPredictionStack = ValueBuilder.create(this, "Prediction Stack").defaultValue(true).build().asBoolean();
   public final BooleanValue settingMicroSnap = ValueBuilder.create(this, "Micro Snap").defaultValue(true).build().asBoolean();
   public final BooleanValue settingAxisSync = ValueBuilder.create(this, "Axis Sync").defaultValue(true).build().asBoolean();
   public final FloatValue settingTurnMatrixPower = ValueBuilder.create(this, "Turn Matrix Power").defaultValue(180.0F).increment(0.01F).minimum(180.0F).maximum(2000000.0F).build().asFloat();
   public final BooleanValue settingFullTurn42x = ValueBuilder.create(this, "Full Turn 42x").defaultValue(false).visibleWhen(() -> this.settingTurnMatrix.getValue()).build().asBoolean();
   public final BooleanValue setting1TickTurn = ValueBuilder.create(this, "1 Tick Turn").defaultValue(false).build().asBoolean();
   public final BooleanValue settingAbsoluteTurn = ValueBuilder.create(this, "Absolute Turn").defaultValue(false).build().asBoolean();
   public final BooleanValue settingRotationSpeed = ValueBuilder.create(this, "Rotation Speed").defaultValue(false).visibleWhen(() -> this.settingTurnMatrix.getValue()).build().asBoolean();
   public final BooleanValue settingFastRotate = ValueBuilder.create(this, "Fast Rotate").defaultValue(true).build().asBoolean();
   public final FloatValue settingRotationPrediction = ValueBuilder.create(this, "Rotation Prediction").defaultValue(30.0F).increment(0.1F).minimum(0.0F).maximum(30.0F).build().asFloat();
   public final FloatValue settingFaceLockRange = ValueBuilder.create(this, "Face Lock Range").defaultValue(6.0F).increment(0.1F).minimum(0.0F).maximum(6.0F).build().asFloat();
   private float aj;
   private int ak;
   private int al;
   private int am;
   private YawPitch rotation;
   private Vector4f ao;
   private double ap;
   public BooleanValue ksKeep;

   public KillAuraModule() {
      m = this;
      this.ksKeep = ValueBuilder.create(this, "Keep Sprint").defaultValue(false).build().asBoolean();
   }

   @Override
   public void onEnable() {
      this.w();
   }

   @Override
   public void onDisable() {
      this.w();
   }

   @Subscribe
   public void onWorldChange(WorldChangeEvent paramWorldChangeEvent) {
      this.w();
      this.setEnabled(false);
   }

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (paramClientTickEvent.getPhase() == EventPhase.PRE) {
         this.aj = Math.max(0.0F, this.aj);
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.player == null || localMinecraft.level == null) {
            this.v();
         } else if (localMinecraft.screen != null) {
            this.v();
         } else if (localMinecraft.screen instanceof AbstractContainerScreen || b(StuckModule.class) || InventoryItemUtils.a()) {
            this.v();
         } else if (!this.x() && !b(ScaffoldModule.class)) {
            this.r();
            if (q.isEmpty()) {
               this.v();
            } else {
               this.ak = Math.max(0, Math.min(this.ak, q.size() - 1));
               boolean localBoolean = this.aj >= this.settingSwitchAttackTimes.getValue();
               boolean localBoolean2 = this.ap > 3.0;
               boolean localBoolean3 = this.settingSwitchSize.getValue() > 1.0F;
               if (q.size() > 1 && (localBoolean || localBoolean2)) {
                  this.aj = 0.0F;

                  for (int index = 0; index < q.size(); index++) {
                     this.ak++;
                     if (this.ak >= q.size()) {
                        this.ak = 0;
                     }

                     Entity localEntity = q.get(this.ak);
                     if (this.g(localEntity) < 3.0) {
                        break;
                     }
                  }
               }

               if (this.ak >= q.size() || !localBoolean3) {
                  this.ak = 0;
               }

               o = q.get(this.ak);
               p = this.q();
               r = o;
               s = p;
               t.clear();
               t.addAll(q);
               this.t();
               this.aj = this.aj + this.settingAPS.getValue() / 20.0F;
            }
         } else {
            this.v();
         }
      }
   }

   @Subscribe
   public void onPlayerTick(PlayerTickEvent paramPlayerTickEvent) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (localMinecraft.player != null && localMinecraft.level != null && localMinecraft.screen == null) {
         if (NavenClient.scheduledTasks.isEmpty() && !PacketMonitor.a() && !InteractionDelayQuery.b() && !b(BlinkModule.class)) {
            if (!this.x() && !b(ScaffoldModule.class)) {
               if (localMinecraft.player.getUseItem().isEmpty()) {
                  if (this.settingTargetESP.getValue() || NavenClient.scheduledTasks.isEmpty()) {
                     while (this.aj >= 1.0F) {
                        this.c();
                        this.aj--;
                     }
                  }
               }
            }
         }
      }
   }

   @Subscribe
   public void onAttackMotion(AttackMotionEvent paramAttackMotionEvent) {
      if (!this.ksKeep.getValue() || !ZyKsKeep.attack(this, paramAttackMotionEvent)) {
         if (this.settingSprintSync.getValue()) {
            this.al++;
            if (this.al % 2 == 0) {
               Minecraft localMinecraft = Minecraft.getInstance();
               if (localMinecraft.player != null) {
                  localMinecraft.player.setSprinting(false);
               }
            }
         }
      }
   }

   @Subscribe
   public void onRenderHud(RenderHudEvent paramRenderHudEvent) {
      this.ao = null;
      Minecraft localMinecraft = Minecraft.getInstance();
      if (this.settingTargetHUD.getValue() && localMinecraft.player != null && o instanceof LivingEntity localLivingEntity) {
         GuiGraphics localGuiGraphics = paramRenderHudEvent.getGuiGraphics();
         float localFloat = (float)localMinecraft.getWindow().getGuiScaledWidth() / 2.0F + 10.0F;
         float localFloat2 = (float)localMinecraft.getWindow().getGuiScaledHeight() / 2.0F + 10.0F;
         String localString = o.getName().getString() + (localLivingEntity.isBaby() ? " (Baby)" : "");
         float localFloat3 = Math.max(FontRegistry.c.a(localString, 0.4) + 10.0F, 60.0F);
         this.ao = new Vector4f(localFloat, localFloat2, localFloat3, 30.0F);
         RenderUtils.b(localGuiGraphics, localFloat, localFloat2, localFloat3, 30.0F, 5.0F, -1876679644);
         float localFloat4 = localLivingEntity.getMaxHealth() > 0.0F ? Mth.clamp(localLivingEntity.getHealth() / localLivingEntity.getMaxHealth(), 0.0F, 1.0F) : 0.0F;
         RenderUtils.b(localGuiGraphics, localFloat + 3.0F, localFloat2 + 24.0F, (localFloat3 - 6.0F) * localFloat4, 3.0F, 1.5F, -15634482);
         float localFloat5 = localLivingEntity.getAbsorptionAmount();
         FontRegistry.c.a(localGuiGraphics, localString, (double)(localFloat + 5.0F), (double)(localFloat2 + 6.0F), Color.WHITE, true, 0.35);
         FontRegistry.c
            .a(
               localGuiGraphics,
               "HP: " + Math.round(localLivingEntity.getHealth()) + (localFloat5 > 0.0F ? "+" + Math.round(localFloat5) : ""),
               (double)(localFloat + 5.0F),
               (double)(localFloat2 + 17.0F),
               Color.WHITE,
               true,
               0.35
            );
      }
   }

   @Subscribe
   public void onPostProcessMask(PostProcessMaskEvent paramPostProcessMaskEvent) {
      if (this.ao != null && this.settingTargetHUD.getValue()) {
         EventPhase localEventPhase = paramPostProcessMaskEvent.getPhase();
         if (localEventPhase == EventPhase.BLUR || localEventPhase == EventPhase.BLUR_TARGETHUD || localEventPhase == EventPhase.SHADOW || localEventPhase == EventPhase.GLOW) {
            Vector4f localVector4f = this.ao;
            RenderUtils.b(paramPostProcessMaskEvent.getPoseStack(), localVector4f.x(), localVector4f.y(), localVector4f.z(), localVector4f.w(), 3.0F, 1073741824);
         }
      }
   }

   @Subscribe
   public void onRenderWorld(RenderWorldEvent paramRenderWorldEvent) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (this.settingTargetESP.getValue() && localMinecraft.player != null && localMinecraft.level != null && !t.isEmpty()) {
         PoseStack localPoseStack = paramRenderWorldEvent.getPoseStack();
         float localFloat = paramRenderWorldEvent.getPartialTick();
         Vec3 localVec3 = RenderUtils.b();
         localPoseStack.pushPose();

         for (Entity localEntity : t) {
            if (localEntity instanceof LivingEntity) {
               double localDouble = localEntity.getX() - localEntity.xo;
               double localDouble2 = localEntity.getY() - localEntity.yo;
               double localDouble3 = localEntity.getZ() - localEntity.zo;
               AABB localAABB = localEntity.getBoundingBox()
                  .move(-localDouble, -localDouble2, -localDouble3)
                  .move((double)localFloat * localDouble, (double)localFloat * localDouble2, (double)localFloat * localDouble3)
                  .move(-localVec3.x, -localVec3.y, -localVec3.z);
               if (localEntity == o) {
                  WorldShapeRenderer.a(localPoseStack, localAABB, 0.78431374F, 0.0F, 0.0F, 0.235F);
                  WorldShapeRenderer.b(localPoseStack, localAABB, 0.78431374F, 0.0F, 0.0F, 0.85F);
               } else {
                  WorldShapeRenderer.a(localPoseStack, localAABB, 0.0F, 0.78431374F, 0.0F, 0.235F);
                  WorldShapeRenderer.b(localPoseStack, localAABB, 0.0F, 0.78431374F, 0.0F, 0.85F);
               }
            }
         }

         localPoseStack.popPose();
      }
   }

   public void c() {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (localMinecraft.player != null && localMinecraft.gameMode != null && !q.isEmpty()) {
         HitResult localHitResult = localMinecraft.hitResult;
         if (localHitResult instanceof EntityHitResult localEntityHitResult && (!this.c(localEntityHitResult.getEntity()) || !this.h(localEntityHitResult.getEntity()))) {
            return;
         }

         if (this.z.getValue()) {
            int localInt = 0;

            for (Entity localEntity : q) {
               if (this.c(localEntity) && this.h(localEntity)) {
                  this.d(localEntity);
                  if (++localInt >= 2) {
                     break;
                  }
               }
            }
         } else {
            if (localHitResult instanceof EntityHitResult localEntityHitResult2) {
               Entity localEntity2 = localEntityHitResult2.getEntity();
               if (this.c(localEntity2) && this.h(localEntity2)) {
                  this.d(localEntity2);
               }

               return;
            }

            if (o != null && this.c(o) && this.h(o)) {
               this.d(o);
            }
         }
      }
   }

   public Entity q() {
      Entity localEntity = o;
      if (localEntity == null && !q.isEmpty()) {
         localEntity = q.get(0);
      }

      return localEntity != null && i(localEntity) ? null : localEntity;
   }

   public void r() {
      q = this.s();
   }

   public boolean b(Entity paramEntity) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (localMinecraft.player == null || localMinecraft.level == null || paramEntity == localMinecraft.player) {
         return false;
      } else if (paramEntity instanceof LivingEntity localLivingEntity) {
         if (i(paramEntity)) {
            return false;
         } else if (localLivingEntity.isDeadOrDying() || localLivingEntity.getHealth() <= 0.0F) {
            return false;
         } else if (paramEntity instanceof ArmorStand) {
            return false;
         } else if (paramEntity.isInvisible() && !this.w.getValue()) {
            return false;
         } else {
            if (paramEntity instanceof Player localPlayer) {
               if (this.settingAboveTarget.getValue() && localPlayer.getY() >= localMinecraft.player.getY() + 0.05F) {
                  return true;
               }

               if (TeamsModule.a(paramEntity)) {
                  return false;
               }
            }

            if (FriendList.a(paramEntity)) {
               return false;
            } else if (paramEntity instanceof Player && !this.v.getValue()) {
               return false;
            } else if (!(paramEntity instanceof Player) || !(paramEntity.getBbWidth() < 0.5F) && !localLivingEntity.isSleeping()) {
               if ((paramEntity instanceof Mob || paramEntity instanceof Slime || paramEntity instanceof Bat || paramEntity instanceof AbstractGolem) && !this.y.getValue()) {
                  return false;
               } else if ((paramEntity instanceof Animal || paramEntity instanceof Squid) && !this.x.getValue()) {
                  return false;
               } else {
                  return paramEntity instanceof Villager && !this.x.getValue() ? false : !(paramEntity instanceof Player) || !paramEntity.isSpectator();
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean c(Entity paramEntity) {
      if (!ZyWall.visible(paramEntity)) {
         return false;
      } else {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.player != null && this.b(paramEntity)) {
            if (paramEntity instanceof LivingEntity localLivingEntity && localLivingEntity.hurtTime > (int)this.settingHurtTime.getValue()) {
               return false;
            }

            if (this.g(paramEntity) > (double)Math.max(this.settingAimRange.getValue(), this.settingFaceLockRange.getValue())) {
               return false;
            } else {
               YawPitch localYawPitch = this.f(paramEntity);
               if (localYawPitch == null) {
                  return false;
               } else {
                  float localFloat = Math.abs(RotationTargetUtils.b(localMinecraft.player.getYRot(), localYawPitch.b));
                  float localFloat2 = RotationTurnCalculator.b(this.settingFOV.getValue() / 2.0F, this.settingHvHBiteBoost.getValue() || this.settingBiteBoost.getValue() || this.settingBiteMax.getValue());
                  localFloat2 = ReachRangeUtils.b(localFloat2, this.settingTurnMatrix.getValue(), this.settingFullTurn.getValue() || this.settingFullTurn42x.getValue(), this.u(), this.settingAbsoluteTurn.getValue());
                  return localFloat <= localFloat2;
               }
            }
         } else {
            return false;
         }
      }
   }

   public void d(Entity paramEntity) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (paramEntity != null && localMinecraft.player != null && localMinecraft.gameMode != null) {
         YawPitch localYawPitch = this.e(paramEntity);
         if (localYawPitch == null) {
            localYawPitch = this.rotation;
         }

         float localFloat = localMinecraft.player.getYRot();
         float localFloat2 = localMinecraft.player.getXRot();
         if (localYawPitch != null) {
            localMinecraft.player.setYRot(localYawPitch.b);
            localMinecraft.player.setXRot(localYawPitch.c);
         }

         localMinecraft.gameMode.attack(localMinecraft.player, paramEntity);
         localMinecraft.player.swing(InteractionHand.MAIN_HAND);
         localMinecraft.player.setYRot(localFloat);
         localMinecraft.player.setXRot(localFloat2);
      }
   }

   private List<Entity> s() {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (localMinecraft.player != null && localMinecraft.level != null) {
         ArrayList<Entity> localArrayList = new ArrayList<>();

         for (Entity localEntity : localMinecraft.level.entitiesForRendering()) {
            if (this.c(localEntity)) {
               localArrayList.add(localEntity);
            }
         }

         if (this.settingSort.isMode("Distance")) {
            localArrayList.sort(Comparator.comparingDouble(KillAuraModule::j));
         } else if (this.settingSort.isMode("FOV")) {
            localArrayList.sort(Comparator.comparingDouble(KillAuraModule::k));
         } else if (this.settingSort.isMode("Health")) {
            localArrayList.sort(Comparator.comparingDouble(KillAuraModule::l));
         }

         if (this.settingPreferBaby.getValue() && localArrayList.stream().anyMatch(KillAuraModule::m)) {
            localArrayList.removeIf(KillAuraModule::n);
         }

         if (this.settingTurnMatrix.getValue() && this.settingAnglePriority.getValue() && !localArrayList.isEmpty()) {
            Minecraft localMinecraft2 = Minecraft.getInstance();
            ClientVector2 localClientVector2 = localMinecraft2.player == null ? null : new ClientVector2(localMinecraft2.player.getYRot(), localMinecraft2.player.getXRot());
            Entity localEntity2 = ReachRangeUtils.b(localArrayList, localClientVector2, this.settingTurnMatrixPower.getValue());
            if (localEntity2 != null) {
               localArrayList.remove(localEntity2);
               localArrayList.add(0, localEntity2);
            }
         }

         localArrayList.sort(Comparator.comparingInt(paramEntity -> paramEntity instanceof EndCrystal ? 0 : 1));
         if (this.settingInfSwitch.getValue()) {
            return localArrayList;
         } else {
            int localInt = Math.min(localArrayList.size(), Math.max(1, (int)this.settingSwitchSize.getValue()));
            return new ArrayList<>(localArrayList.subList(0, localInt));
         }
      } else {
         return new ArrayList<>();
      }
   }

   private void t() {
      YawPitch localYawPitch = o == null ? null : this.e(o);
      if (localYawPitch != null && !this.settingAbsoluteTurn.getValue() && !this.setting1TickTurn.getValue() && !this.settingFastRotate.getValue()) {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.options != null) {
            localYawPitch.b(((Double)localMinecraft.options.sensitivity().get()).floatValue());
         }
      }

      this.rotation = this.b(localYawPitch);
      RotationTargetUtils.setRotation(this.rotation);
      screenPosition = this.rotation == null ? null : this.rotation.f();
      this.ap = this.rotation == null ? 0.0 : this.g(o);
   }

   private YawPitch e(Entity paramEntity) {
      if (paramEntity == null) {
         return null;
      } else {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.player == null) {
            return null;
         } else {
            TargetRotationResult localTargetRotationResult = TargetPointUtils.b(localMinecraft.player, paramEntity, y());
            return localTargetRotationResult != null && (localTargetRotationResult.e || RotationTargetUtils.b(localTargetRotationResult.b, localTargetRotationResult.c, (double)this.settingAimRange.getValue(), paramEntity)) ? this.f(paramEntity) : null;
         }
      }
   }

   private YawPitch f(Entity paramEntity) {
      if (this.settingRotations.isMode("Smart")) {
         return TargetRotationCalculator.a(this, paramEntity);
      } else if (this.settingRotations.isMode("Bite+")) {
         return TargetRotationCalculator.b(this, paramEntity);
      } else if (paramEntity == null) {
         return null;
      } else {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.player == null) {
            return null;
         } else {
            TargetRotationResult localTargetRotationResult = TargetPointUtils.b(localMinecraft.player, paramEntity, y());
            if (localTargetRotationResult == null) {
               return null;
            } else {
               double localDouble = (double)this.settingRotationPrediction.getValue();
               if (this.settingTurnMatrix.getValue() && this.settingPredictionStack.getValue()) {
                  localDouble = ReachRangeUtils.b(localDouble, true, true, this.settingTurnMatrixPower.getValue());
               }

               if (this.settingAbsoluteTurn.getValue()) {
                  localDouble = 1.0E150;
               }

               if (this.settingHvHBiteBoost.getValue()) {
                  localDouble *= (double)this.settingBiteBoostMultiplier.getValue();
               }

               if (Double.isFinite(localDouble) && !(localDouble <= 0.0)) {
                  localDouble = Math.min(localDouble, 30.0);
                  AABB localAABB = paramEntity.getBoundingBox();
                  Vec3 localVec3 = localAABB.getCenter();
                  double localDouble2 = (paramEntity.getX() - paramEntity.xo) * 0.65 + (paramEntity.xo - paramEntity.xOld) * 0.35;
                  double localDouble3 = (paramEntity.getY() - paramEntity.yo) * 0.65 + (paramEntity.yo - paramEntity.yOld) * 0.35;
                  double localDouble4 = (paramEntity.getZ() - paramEntity.zo) * 0.65 + (paramEntity.zo - paramEntity.zOld) * 0.35;
                  double localDouble5 = localVec3.x + localDouble2 * localDouble;
                  double localDouble6 = localVec3.y + localDouble3 * localDouble;
                  double localDouble7 = localVec3.z + localDouble4 * localDouble;
                  if (!this.settingHvHBiteBoost.getValue() && !this.settingBiteBoost.getValue() && !this.settingBiteMax.getValue()) {
                     localDouble5 = Mth.clamp(localDouble5, localAABB.minX + 0.001, localAABB.maxX - 0.001);
                     localDouble6 = Mth.clamp(localDouble6, localAABB.minY + 0.001, localAABB.maxY - 0.001);
                     localDouble7 = Mth.clamp(localDouble7, localAABB.minZ + 0.001, localAABB.maxZ - 0.001);
                  } else {
                     localDouble5 = RotationTurnCalculator.c(localDouble5, localAABB.minX + 0.001, localAABB.maxX - 0.001, this.settingBiteBoost.getValue(), this.settingHvHBiteBoost.getValue(), (double)this.settingBiteBoostMultiplier.getValue());
                     localDouble6 = RotationTurnCalculator.c(localDouble6, localAABB.minY + 0.001, localAABB.maxY - 0.001, this.settingBiteBoost.getValue(), this.settingHvHBiteBoost.getValue(), (double)this.settingBiteBoostMultiplier.getValue());
                     localDouble7 = RotationTurnCalculator.c(localDouble7, localAABB.minZ + 0.001, localAABB.maxZ - 0.001, this.settingBiteBoost.getValue(), this.settingHvHBiteBoost.getValue(), (double)this.settingBiteBoostMultiplier.getValue());
                  }

                  return b(localMinecraft.player.getEyePosition(), new Vec3(localDouble5, localDouble6, localDouble7));
               } else {
                  return new YawPitch(localTargetRotationResult.b, localTargetRotationResult.c);
               }
            }
         }
      }
   }

   private YawPitch b(YawPitch paramYawPitch) {
      if (paramYawPitch == null) {
         return null;
      } else if (!this.settingAbsoluteTurn.getValue() && !this.setting1TickTurn.getValue() && !this.settingFastRotate.getValue()) {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.player == null) {
            return paramYawPitch;
         } else {
            float localFloat = this.settingRotationSpeed.getValue() ? 2000000.0F : 180.0F;
            ClientVector2 localClientVector2 = RotationManager.d == null ? new ClientVector2(localMinecraft.player.getYRot(), localMinecraft.player.getXRot()) : RotationManager.d;
            ClientVector2 localClientVector22 = paramYawPitch.f();
            if (!this.settingTurnMatrix.getValue()) {
               float localFloat2 = localClientVector2.x + Mth.clamp(ReachRangeUtils.b(localClientVector2.x, localClientVector22.x), -localFloat, localFloat);
               float localFloat3 = localClientVector2.y + Mth.clamp(localClientVector22.y - localClientVector2.y, -localFloat, localFloat);
               return new YawPitch(Mth.wrapDegrees(localFloat2), Mth.clamp(localFloat3, -89.5F, 89.5F));
            } else {
               ClientVector2 localClientVector23 = ReachRangeUtils.b(
                  localClientVector2, localClientVector22, localFloat, true, this.settingFullTurn.getValue() || this.settingFullTurn42x.getValue(), this.settingMicroSnap.getValue(), this.settingAxisSync.getValue(), this.settingTurnMatrixPower.getValue(), this.u(), this.settingTurnMatrixPower.getValue(), this.settingTurnMatrixPower.getValue()
               );
               return new YawPitch(Mth.wrapDegrees(localClientVector23.x), Mth.clamp(localClientVector23.y, -89.5F, 89.5F));
            }
         }
      } else {
         return paramYawPitch;
      }
   }

   private float u() {
      if (this.settingAbsoluteTurn.getValue()) {
         return 2000000.0F;
      } else {
         return this.settingFullTurn42x.getValue() ? this.settingTurnMatrixPower.getValue() * 42.0F : this.settingTurnMatrixPower.getValue();
      }
   }

   private static YawPitch b(Vec3 paramVec3, Vec3 paramVec32) {
      double localDouble = paramVec32.x - paramVec3.x;
      double localDouble2 = paramVec32.y - paramVec3.y;
      double localDouble3 = paramVec32.z - paramVec3.z;
      double localDouble4 = Math.sqrt(localDouble * localDouble + localDouble3 * localDouble3);
      float localFloat = (float)(Math.toDegrees(Math.atan2(localDouble3, localDouble)) - 90.0);
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(localDouble2, localDouble4)));
      return new YawPitch(Mth.wrapDegrees(localFloat), Mth.clamp(Mth.wrapDegrees(localFloat2), -89.5F, 89.5F));
   }

   private void v() {
      o = null;
      p = null;
      r = null;
      s = null;
      screenPosition = null;
      this.rotation = null;
      this.ap = Double.MAX_VALUE;
      q.clear();
      t.clear();
      RotationTargetUtils.setRotation(null);
   }

   private void w() {
      this.aj = 0.0F;
      this.ak = 0;
      this.al = 0;
      this.am = 0;
      this.v();
   }

   private double g(Entity paramEntity) {
      if (paramEntity == null) {
         return Double.MAX_VALUE;
      } else {
         Minecraft localMinecraft = Minecraft.getInstance();
         if (localMinecraft.player == null) {
            return Double.MAX_VALUE;
         } else {
            Vec3 localVec3 = localMinecraft.player.getEyePosition();
            return RotationTargetUtils.b(localVec3, paramEntity.getBoundingBox()).distanceTo(localVec3);
         }
      }
   }

   private boolean h(Entity paramEntity) {
      return paramEntity != null && this.g(paramEntity) <= 3.0;
   }

   private static boolean i(Entity paramEntity) {
      Module localModule = c(AntiBotsModule.class);
      return localModule != null && localModule.isEnabled() && (AntiBotsModule.a(paramEntity) || AntiBotsModule.b(paramEntity));
   }

   private boolean x() {
      Minecraft localMinecraft = Minecraft.getInstance();
      return localMinecraft.player != null && (localMinecraft.player.getMainHandItem().is(Items.END_CRYSTAL) || localMinecraft.player.getOffhandItem().is(Items.END_CRYSTAL));
   }

   private static boolean b(Class<? extends Module> paramClass) {
      Module localModule = c(paramClass);
      return localModule != null && localModule.isEnabled();
   }

   private static Module c(Class<? extends Module> paramClass) {
      try {
         return NavenClient.getInstance() == null ? null : NavenClient.getInstance().getModuleManager().getModule(paramClass);
      } catch (Throwable caughtThrowable) {
         return null;
      }
   }

   private static float y() {
      return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
   }

   private static double j(Entity paramEntity) {
      Minecraft localMinecraft = Minecraft.getInstance();
      return localMinecraft.player == null ? Double.MAX_VALUE : (double)paramEntity.distanceTo(localMinecraft.player);
   }

   private static double k(Entity paramEntity) {
      Minecraft localMinecraft = Minecraft.getInstance();
      if (localMinecraft.player == null) {
         return Double.MAX_VALUE;
      } else {
         TargetRotationResult localTargetRotationResult = TargetPointUtils.b(localMinecraft.player, paramEntity, y());
         return localTargetRotationResult == null ? Double.MAX_VALUE : (double)Math.abs(RotationTargetUtils.b(localMinecraft.player.getYRot(), localTargetRotationResult.b));
      }
   }

   private static double l(Entity paramEntity) {
      return paramEntity instanceof LivingEntity localLivingEntity ? (double)localLivingEntity.getHealth() : 0.0;
   }

   private static boolean m(Entity paramEntity) {
      if (paramEntity instanceof LivingEntity localLivingEntity && localLivingEntity.isBaby()) {
         return true;
      }

      return false;
   }

   private static boolean n(Entity paramEntity) {
      if (paramEntity instanceof LivingEntity localLivingEntity && localLivingEntity.isBaby()) {
         return false;
      }

      return true;
   }

   public YawPitch getRotation() {
      return this.rotation;
   }

   public boolean A() {
      return o != null && this.rotation != null;
   }

   public boolean o(Entity paramEntity) {
      return paramEntity != null && this.rotation != null ? RotationTargetUtils.b(this.rotation.b, this.rotation.c, (double)this.settingAimRange.getValue(), paramEntity) : false;
   }
}

