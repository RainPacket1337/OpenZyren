package tech.mixin;

import a.NavenClient;
import a.c2;
import a.cV__6356;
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
   private void renderHead(LivingEntity var1, LivingEntityRenderState var2, float var3, CallbackInfo var4) {
      cV__6356.a = var1;
   }

   @Redirect(
      method = {"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;rotLerp(FFF)F",
         ordinal = 0
      )
   )
   private float rotAnimationYaw(float var1, float var2, float var3) {
      if (cV__6356.a != Minecraft.getInstance().player) {
         return Mth.rotLerp(var1, var2, var3);
      } else {
         cV__6356 var4 = new cV__6356(var3, var2, 0.0F, 0.0F);
         NavenClient.b().c().a((c2)var4);
         return Mth.rotLerp(var1, var4.b(), var4.a());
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
   private float rotAnimationPitch(LivingEntity var1, float var2) {
      float var3 = var1.getXRot(var2);
      if (cV__6356.a != Minecraft.getInstance().player) {
         return var3;
      } else {
         cV__6356 var4 = new cV__6356(0.0F, 0.0F, var3, var3);
         NavenClient.b().c().a((c2)var4);
         return Mth.lerp(var2, var4.d(), var4.c());
      }
   }
}
