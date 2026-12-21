package tech.mixin;

import a.NavenClient;
import a.StuckInBlockEvent;
import a.EntityMovementYawEvent;
import a.Event;
import a.EntityRotationEvent;
import a.FakeRemotePlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Entity.class})
public abstract class MixinEntity {
   @Shadow
   protected Vec3 stuckSpeedMultiplier;

   @Shadow
   public abstract float getViewXRot(float paramFloat);

   @Shadow
   public abstract float getViewYRot(float paramFloat);

   @Shadow
   protected abstract Vec3 calculateViewVector(float paramFloat, float paramFloat2);

   @Inject(
      method = {"getViewVector"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void hookViewVector(float paramFloat, CallbackInfoReturnable<Vec3> paramCallbackInfoReturnable) {
      float localFloat = this.getViewXRot(paramFloat);
      float localFloat2 = this.getViewYRot(paramFloat);
      Entity localEntity = (Entity)(Object)this;
      if (localEntity == Minecraft.getInstance().player) {
         EntityRotationEvent localEntityRotationEvent = new EntityRotationEvent(localEntity, localFloat2, localFloat);
         NavenClient.getInstance().getEventBus().post((Event)localEntityRotationEvent);
         localFloat2 = localEntityRotationEvent.yaw;
         localFloat = localEntityRotationEvent.pitch;
         paramCallbackInfoReturnable.setReturnValue(this.calculateViewVector(localFloat, localFloat2));
      }
   }

   @ModifyArg(
      method = {"moveRelative"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;getInputVector(Lnet/minecraft/world/phys/Vec3;FF)Lnet/minecraft/world/phys/Vec3;",
         ordinal = 0
      ),
      index = 2
   )
   private float modifyYaw(float paramFloat) {
      EntityMovementYawEvent localEntityMovementYawEvent = new EntityMovementYawEvent(paramFloat);
      NavenClient.getInstance().getEventBus().post((Event)localEntityMovementYawEvent);
      return localEntityMovementYawEvent.getYaw();
   }

   @Inject(
      method = {"makeStuckInBlock"},
      at = {@At("RETURN")}
   )
   private void makeStuckInBlock(BlockState paramBlockState, Vec3 paramVec3, CallbackInfo paramCallbackInfo) {
      Entity localEntity = (Entity)(Object)this;
      if (Minecraft.getInstance().player == localEntity) {
         StuckInBlockEvent localStuckInBlockEvent = new StuckInBlockEvent(paramBlockState, paramVec3);
         NavenClient.getInstance().getEventBus().post((Event)localStuckInBlockEvent);
         if (localStuckInBlockEvent.isCancelled()) {
            this.stuckSpeedMultiplier = Vec3.ZERO;
            return;
         }

         this.stuckSpeedMultiplier = localStuckInBlockEvent.getMotion();
      }
   }

   @Inject(
      method = {"push(Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void push(Entity paramEntity, CallbackInfo paramCallbackInfo) {
      if (paramEntity instanceof FakeRemotePlayer) {
         paramCallbackInfo.cancel();
      }
   }
}

