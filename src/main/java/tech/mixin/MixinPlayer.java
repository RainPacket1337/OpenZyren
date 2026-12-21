package tech.mixin;

import a.NavenClient;
import a.AttackMotionEvent;
import a.GroundSurfaceEvent;
import a.PlayerMovementYawEvent;
import a.Event;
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
   protected MixinPlayer(EntityType<? extends LivingEntity> paramEntityType, Level paramLevel) {
      super(paramEntityType, paramLevel);
   }

   @Redirect(
      method = {"attack"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;getYRot()F"
      )
   )
   private float hookFixRotation(Player paramPlayer) {
      PlayerMovementYawEvent localPlayerMovementYawEvent = new PlayerMovementYawEvent(paramPlayer.getYRot());
      NavenClient.getInstance().getEventBus().post((Event)localPlayerMovementYawEvent);
      return localPlayerMovementYawEvent.getYaw();
   }

   @Redirect(
      method = {"attack"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V"
      )
   )
   private void hookSetDeltaMovement(Player paramPlayer, Vec3 paramVec3) {
      AttackMotionEvent localAttackMotionEvent = new AttackMotionEvent();
      NavenClient.getInstance().getEventBus().post((Event)localAttackMotionEvent);
      if (!localAttackMotionEvent.isCancelled()) {
         paramPlayer.setDeltaMovement(paramVec3);
      }
   }

   @Redirect(
      method = {"attack"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;setSprinting(Z)V"
      )
   )
   private void hookSetSprinting(Player paramPlayer, boolean paramBoolean) {
      AttackMotionEvent localAttackMotionEvent = new AttackMotionEvent();
      NavenClient.getInstance().getEventBus().post((Event)localAttackMotionEvent);
      if (!localAttackMotionEvent.isCancelled()) {
         paramPlayer.setSprinting(paramBoolean);
      }
   }

   @Inject(
      method = {"isStayingOnGroundSurface"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void isStayingOnGroundSurface(CallbackInfoReturnable<Boolean> paramCallbackInfoReturnable) {
      GroundSurfaceEvent localGroundSurfaceEvent = new GroundSurfaceEvent((Boolean)paramCallbackInfoReturnable.getReturnValue());
      NavenClient.getInstance().getEventBus().post((Event)localGroundSurfaceEvent);
      paramCallbackInfoReturnable.setReturnValue(localGroundSurfaceEvent.isStayOnGround());
   }
}
