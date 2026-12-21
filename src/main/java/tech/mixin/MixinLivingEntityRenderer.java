package tech.mixin;

import a.NavenClient;
import a.Event;
import a.LivingEntityRenderRotationEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LivingEntityRenderer.class})
public class MixinLivingEntityRenderer {
   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"},
      at = {@At("HEAD")}
   )
   private void renderHead(LivingEntity paramLivingEntity, LivingEntityRenderState paramLivingEntityRenderState, float paramFloat, CallbackInfo paramCallbackInfo) {
      LivingEntityRenderRotationEvent.renderedEntity = paramLivingEntity;
   }

   @Redirect(
      method = {"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;rotLerp(FFF)F",
         ordinal = 0
      )
   )
   private float rotAnimationYaw(float paramFloat, float paramFloat2, float paramFloat3) {
      if (LivingEntityRenderRotationEvent.renderedEntity != Minecraft.getInstance().player) {
         return Mth.rotLerp(paramFloat, paramFloat2, paramFloat3);
      } else {
         LivingEntityRenderRotationEvent localLivingEntityRenderRotationEvent = new LivingEntityRenderRotationEvent(paramFloat3, paramFloat2, 0.0F, 0.0F);
         NavenClient.getInstance().getEventBus().post((Event)localLivingEntityRenderRotationEvent);
         return Mth.rotLerp(paramFloat, localLivingEntityRenderRotationEvent.getPreviousYaw(), localLivingEntityRenderRotationEvent.getYaw());
      }
   }

   @Redirect(
      method = {"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getXRot(F)F",
         ordinal = 0
      )
   )
   private float rotAnimationPitch(LivingEntity paramLivingEntity, float paramFloat) {
      float localFloat = paramLivingEntity.getXRot(paramFloat);
      if (LivingEntityRenderRotationEvent.renderedEntity != Minecraft.getInstance().player) {
         return localFloat;
      } else {
         LivingEntityRenderRotationEvent localLivingEntityRenderRotationEvent = new LivingEntityRenderRotationEvent(0.0F, 0.0F, localFloat, localFloat);
         NavenClient.getInstance().getEventBus().post((Event)localLivingEntityRenderRotationEvent);
         return Mth.lerp(paramFloat, localLivingEntityRenderRotationEvent.getPreviousPitch(), localLivingEntityRenderRotationEvent.getPitch());
      }
   }
}
