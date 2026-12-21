package tech.mixin;

import a.AntiBlindnessModule;
import a.NavenClient;
import net.minecraft.client.renderer.fog.environment.BlindnessFogEnvironment;
import net.minecraft.client.renderer.fog.environment.MobEffectFogEnvironment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({MobEffectFogEnvironment.class})
public class MixinFogRenderer {
   @Inject(
      method = {"isApplicable"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void naven$isApplicable(FogType paramFogType, Entity paramEntity, CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
      if ((Object)this instanceof BlindnessFogEnvironment && NavenClient.getInstance().getModuleManager().getModule(AntiBlindnessModule.class).isEnabled()) {
         paramCallbackInfoReturnable.setReturnValue(false);
      }
   }
}

