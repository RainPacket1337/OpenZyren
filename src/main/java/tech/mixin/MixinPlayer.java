package tech.mixin;

import a.NavenClient;
import a.U__55;
import a.b8;
import a.bL__624c;
import a.c2;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Player.class})
public abstract class MixinPlayer extends LivingEntity {
   protected MixinPlayer(EntityType<? extends LivingEntity> var1, Level var2) {
      super(var1, var2);
   }

   @Redirect(
      method = {"attack"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;getYRot()F"
      )
   )
   private float hookFixRotation(Player var1) {
      bL__624c var2 = new bL__624c(var1.getYRot());
      NavenClient.b().c().a((c2)var2);
      return var2.a();
   }

   @Redirect(
      method = {"attack"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V"
      )
   )
   private void hookSetDeltaMovement(Player var1, Vec3 var2) {
      U__55 var3 = new U__55();
      NavenClient.b().c().a((c2)var3);
      if (!var3.b()) {
         var1.setDeltaMovement(var2);
      }
   }

   @Redirect(
      method = {"attack"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;setSprinting(Z)V"
      )
   )
   private void hookSetSprinting(Player var1, boolean var2) {
      U__55 var3 = new U__55();
      NavenClient.b().c().a((c2)var3);
      if (!var3.b()) {
         var1.setSprinting(var2);
      }
   }

   @Inject(
      method = {"isStayingOnGroundSurface"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void isStayingOnGroundSurface(CallbackInfoReturnable<Boolean> var1) {
      b8 var2 = new b8((Boolean)var1.getReturnValue());
      NavenClient.b().c().a((c2)var2);
      var1.setReturnValue(var2.a());
   }
}
