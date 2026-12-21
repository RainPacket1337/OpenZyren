package tech.mixin;

import a.AntiNauseaModule;
import a.FullBrightModule;
import a.NavenClient;
import a.JumpYawEvent;
import a.FallFlyingPitchEvent;
import a.Event;
import a.LivingEntityRenderRotationEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public abstract class MixinLivingEntity extends Entity {
   public MixinLivingEntity(EntityType<?> paramEntityType, Level paramLevel) {
      super(paramEntityType, paramLevel);
   }

   @Redirect(
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getYRot()F",
         opcode = 182,
         ordinal = 0
      ),
      method = {"jumpFromGround"}
   )
   private float modifyJumpYaw(LivingEntity paramLivingEntity) {
      JumpYawEvent localJumpYawEvent = new JumpYawEvent(paramLivingEntity.getYRot());
      NavenClient.getInstance().getEventBus().post((Event)localJumpYawEvent);
      return localJumpYawEvent.getYaw();
   }

   @Redirect(
      method = {"updateFallFlyingMovement"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getXRot()F"
      )
   )
   private float hookModifyFallFlyingPitch(LivingEntity paramLivingEntity) {
      FallFlyingPitchEvent localFallFlyingPitchEvent = new FallFlyingPitchEvent(paramLivingEntity.getXRot());
      NavenClient.getInstance().getEventBus().post((Event)localFallFlyingPitchEvent);
      return localFallFlyingPitchEvent.getPitch();
   }

   @Inject(
      method = {"hasEffect"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hasEffect(Holder<MobEffect> paramHolder, CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
      LivingEntity localLivingEntity = (LivingEntity)(Object)this;
      if (localLivingEntity == Minecraft.getInstance().player) {
         FullBrightModule localFullBrightModule = (FullBrightModule)NavenClient.getInstance().getModuleManager().getModule(FullBrightModule.class);
         if (paramHolder.value() == MobEffects.NIGHT_VISION.value() && localFullBrightModule.isEnabled()) {
            paramCallbackInfoReturnable.setReturnValue(true);
            paramCallbackInfoReturnable.cancel();
         }

         AntiNauseaModule localAntiNauseaModule = (AntiNauseaModule)NavenClient.getInstance().getModuleManager().getModule(AntiNauseaModule.class);
         if (paramHolder.value() == MobEffects.NAUSEA.value() && localAntiNauseaModule.isEnabled()) {
            paramCallbackInfoReturnable.setReturnValue(false);
            paramCallbackInfoReturnable.cancel();
         }
      }
   }

   @Redirect(
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getYRot()F"
      ),
      method = {"tickHeadTurn"}
   )
   private float modifyHeadYaw(LivingEntity paramLivingEntity) {
      if (paramLivingEntity == Minecraft.getInstance().player) {
         LivingEntityRenderRotationEvent localLivingEntityRenderRotationEvent = new LivingEntityRenderRotationEvent(paramLivingEntity.getYRot(), 0.0F, 0.0F, 0.0F);
         NavenClient.getInstance().getEventBus().post((Event)localLivingEntityRenderRotationEvent);
         return localLivingEntityRenderRotationEvent.getYaw();
      } else {
         return paramLivingEntity.getYRot();
      }
   }
}

