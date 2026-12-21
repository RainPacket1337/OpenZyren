package a;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import tech.naven.c.a.Subscribe;
import tech.naven.d.ModuleInfo;

@ModuleInfo(
   name = "AutoRod",
   description = "Automatically casts a fishing rod at targets",
   category = ModuleCategory.COMBAT
)
public class AutoRodModule extends Module {
   public FloatValue settingRange = ValueBuilder.create(this, "Range").defaultValue(5.0F).increment(0.25F).minimum(2.0F).maximum(15.0F).build().asFloat();
   public FloatValue settingFOV = ValueBuilder.create(this, "FOV").defaultValue(360.0F).increment(1.0F).minimum(0.0F).maximum(360.0F).build().asFloat();
   public FloatValue settingTurnSpeed = ValueBuilder.create(this, "TurnSpeed").defaultValue(90.0F).increment(5.0F).minimum(5.0F).maximum(180.0F).build().asFloat();
   public FloatValue settingPullbackTicks = ValueBuilder.create(this, "PullbackTicks").defaultValue(12.0F).increment(1.0F).minimum(3.0F).maximum(40.0F).build().asFloat();
   public FloatValue settingCooldown = ValueBuilder.create(this, "Cooldown").defaultValue(10.0F).increment(1.0F).minimum(0.0F).maximum(40.0F).build().asFloat();
   public FloatValue settingSwitchDelay = ValueBuilder.create(this, "SwitchDelay").defaultValue(1.0F).increment(1.0F).minimum(0.0F).maximum(20.0F).build().asFloat();
   public BooleanValue settingSilentRotation = ValueBuilder.create(this, "SilentRotation").defaultValue(true).build().asBoolean();
   private boolean u;
   private int v;
   private int w = -1;
   private long x;
   private boolean y;
   private int z = -1;

   @Subscribe
   public void onClientTick(ClientTickEvent paramClientTickEvent) {
      if (Module.minecraft == null || Module.minecraft.player == null || !Module.minecraft.player.isUsingItem()) {
         if (paramClientTickEvent.getPhase() == EventPhase.PRE && minecraft.player != null && minecraft.level != null) {
            long localLong = System.currentTimeMillis();
            if (this.u) {
               if (++this.v >= Math.round(this.settingPullbackTicks.getValue())) {
                  if (this.w >= 0 && this.w != minecraft.player.getInventory().getSelectedSlot()) {
                     InteractionUtils.b(minecraft.player.getInventory(), this.w);
                  }

                  this.w = -1;
                  this.u = false;
                  this.x = localLong;
               }
            } else if (this.y) {
               if (localLong - this.x >= (long)(this.settingSwitchDelay.getValue() * 50.0F)) {
                  this.y = false;
                  this.c();
               }
            } else if (localLong - this.x >= (long)(this.settingCooldown.getValue() * 50.0F)) {
               Entity localEntity = this.r();
               if (localEntity != null) {
                  int localInt = this.q();
                  if (localInt >= 0) {
                     int localInt2 = minecraft.player.getInventory().getSelectedSlot();
                     if (localInt2 != localInt) {
                        this.w = localInt2;
                        this.z = localInt;
                        InteractionUtils.b(minecraft.player.getInventory(), localInt);
                        this.y = true;
                        this.x = localLong;
                        this.b(localEntity);
                     } else {
                        this.w = -1;
                        this.b(localEntity);
                        this.c();
                     }
                  }
               }
            }
         }
      }
   }

   private void c() {
      Entity localEntity = this.r();
      if (localEntity != null) {
         this.b(localEntity);
         InteractionUtils.b(minecraft.gameMode, minecraft.player, InteractionHand.MAIN_HAND);
         minecraft.player.swing(InteractionHand.MAIN_HAND);
         this.u = true;
         this.v = 0;
         this.x = System.currentTimeMillis();
      }
   }

   private int q() {
      for (int index = 0; index < 9; index++) {
         ItemStack localItemStack = minecraft.player.getInventory().getItem(index);
         if (localItemStack.is(Items.FISHING_ROD)) {
            return index;
         }
      }

      return -1;
   }

   private Entity r() {
      double localDouble = (double)(this.settingRange.getValue() * this.settingRange.getValue());
      Player localPlayer = null;

      for (Player localPlayer2 : minecraft.level.players()) {
         if (localPlayer2 != minecraft.player && localPlayer2.isAlive() && !localPlayer2.isSpectator() && this.a(localPlayer2)) {
            double localDouble2 = minecraft.player.distanceToSqr(localPlayer2);
            if (localDouble2 <= localDouble) {
               localPlayer = localPlayer2;
               localDouble = localDouble2;
            }
         }
      }

      return localPlayer;
   }

   private boolean a(Entity paramEntity) {
      if (this.settingFOV.getValue() >= 360.0F) {
         return true;
      } else {
         Vec3 localVec3 = minecraft.player.getEyePosition();
         Vec3 localVec32 = paramEntity.getBoundingBox().getCenter().subtract(localVec3);
         double localDouble = localVec32.length();
         if (localDouble <= 1.0E-4) {
            return true;
         } else {
            double localDouble2 = Math.max(-1.0, Math.min(1.0, minecraft.player.getViewVector(1.0F).dot(localVec32.scale(1.0 / localDouble))));
            return Math.toDegrees(Math.acos(localDouble2)) <= (double)(this.settingFOV.getValue() * 0.5F);
         }
      }
   }

   private void b(Entity paramEntity) {
      Vec3 localVec3 = minecraft.player.getEyePosition();
      Vec3 localVec32 = new Vec3(paramEntity.getX(), paramEntity.getY() + (double)paramEntity.getBbHeight() * 0.5, paramEntity.getZ());
      Vec3 localVec33 = localVec32.subtract(localVec3);
      double localDouble = Math.sqrt(localVec33.x * localVec33.x + localVec33.z * localVec33.z);
      float localFloat = (float)(Math.toDegrees(Math.atan2(localVec33.z, localVec33.x)) - 90.0);
      float localFloat2 = (float)(-Math.toDegrees(Math.atan2(localVec33.y, localDouble)));
      if (this.settingSilentRotation.getValue()) {
         minecraft.player.setYRot(localFloat);
         minecraft.player.setXRot(localFloat2);
      } else {
         minecraft.player.setYRot(localFloat);
         minecraft.player.setXRot(localFloat2);
      }
   }

   @Override
   public void onDisable() {
      this.u = false;
      this.v = 0;
      this.y = false;
      if (this.w >= 0 && minecraft.player != null) {
         InteractionUtils.b(minecraft.player.getInventory(), this.w);
      }

      this.w = -1;
   }
}
