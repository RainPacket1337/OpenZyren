package tech.mixin;

import a.AntiNauseaModule;
import a.FullBrightModule;
import a.NavenClient;
import a.bA__6241;
import a.bm__626d;
import a.c2;
import a.cV__6356;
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
   public MixinLivingEntity(EntityType<?> var1, Level var2) {
      super(var1, var2);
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
   private float modifyJumpYaw(LivingEntity var1) {
      bA__6241 var2 = new bA__6241(var1.getYRot());
      NavenClient.b().c().a((c2)var2);
      return var2.a();
   }

   @Redirect(
      method = {"updateFallFlyingMovement"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getXRot()F"
      )
   )
   private float hookModifyFallFlyingPitch(LivingEntity var1) {
      bm__626d var2 = new bm__626d(var1.getXRot());
      NavenClient.b().c().a((c2)var2);
      return var2.a();
   }

   @Inject(
      method = {"hasEffect"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hasEffect(Holder<MobEffect> var1, CallbackInfoReturnable<Boolean> var2) {
      LivingEntity var3 = (LivingEntity)(Object)this;
      if (var3 == Minecraft.getInstance().player) {
         FullBrightModule var4 = (FullBrightModule)NavenClient.b().h().a(FullBrightModule.class);
         if (var1.value() == MobEffects.NIGHT_VISION.value() && var4.m()) {
            var2.setReturnValue(true);
            var2.cancel();
         }

         AntiNauseaModule var5 = (AntiNauseaModule)NavenClient.b().h().a(AntiNauseaModule.class);
         if (var1.value() == MobEffects.NAUSEA.value() && var5.m()) {
            var2.setReturnValue(false);
            var2.cancel();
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
   private float modifyHeadYaw(LivingEntity var1) {
      if (var1 == Minecraft.getInstance().player) {
         cV__6356 var2 = new cV__6356(var1.getYRot(), 0.0F, 0.0F, 0.0F);
         NavenClient.b().c().a((c2)var2);
         return var2.a();
      } else {
         return var1.getYRot();
      }
   }
}

